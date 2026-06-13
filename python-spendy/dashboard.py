import requests
import pandas as pd
import plotly.express as px
import plotly.graph_objects as go
from plotly.subplots import make_subplots

# ─────────────────────────────────────────
# 1. CONSUMIR LA API REAL DE SPRING BOOT
# ─────────────────────────────────────────

URL_GASTOS   = "http://localhost:8080/spendyapi/v1/gastos"
URL_USUARIOS = "http://localhost:8080/spendyapi/v1/usuarios"

def obtener_datos(url):
    try:
        respuesta = requests.get(url)
        respuesta.raise_for_status()
        return respuesta.json()
    except requests.exceptions.ConnectionError:
        print(f"❌ No se pudo conectar a {url}")
        print("   Asegúrate de que el backend Spring Boot esté corriendo en el puerto 8080")
        return []
    except Exception as e:
        print(f"❌ Error: {e}")
        return []

print("📡 Conectando a la API de Spendy...")
gastos_json   = obtener_datos(URL_GASTOS)
usuarios_json = obtener_datos(URL_USUARIOS)

if not gastos_json:
    print("⚠️  No hay gastos en la base de datos. Agrega algunos gastos primero.")
    exit()

print(f"✅ Se obtuvieron {len(gastos_json)} gastos y {len(usuarios_json)} usuarios")

# ─────────────────────────────────────────
# 2. PROCESAR DATOS CON PANDAS
# ─────────────────────────────────────────

df = pd.DataFrame(gastos_json)

# Convertir fecha a tipo fecha real
df["fecha"] = pd.to_datetime(df["fecha"])
df["mes"]   = df["fecha"].dt.strftime("%Y-%m")
df["mes_nombre"] = df["fecha"].dt.strftime("%B %Y")

# Asegurar que valor sea numérico
df["valor"] = pd.to_numeric(df["valor"], errors="coerce").fillna(0)

# Estadísticas generales
total_gastado    = df["valor"].sum()
promedio_gasto   = df["valor"].mean()
gasto_maximo     = df["valor"].max()
gasto_minimo     = df["valor"].min()
total_gastos     = len(df)
gastos_necesarios   = len(df[df["esNecesario"] == True])  if "esNecesario" in df.columns else 0
gastos_innecesarios = len(df[df["esNecesario"] == False]) if "esNecesario" in df.columns else 0

print(f"\n📊 Estadísticas:")
print(f"   Total gastado:  ${total_gastado:,.0f}")
print(f"   Promedio:       ${promedio_gasto:,.0f}")
print(f"   Gasto máximo:   ${gasto_maximo:,.0f}")
print(f"   Número gastos:  {total_gastos}")

# ─────────────────────────────────────────
# 3. GENERAR GRÁFICAS CON PLOTLY
# ─────────────────────────────────────────

COLOR_PRINCIPAL = "#2d5a3d"
COLOR_SECUNDARIO = "#4a8f5f"
COLORES = ["#2d5a3d", "#4a8f5f", "#7ab893", "#a8c5b0", "#d4e8da", "#1e3f2a", "#85b89a"]

# Gráfica 1 — Gastos por mes (barras)
gastos_por_mes = df.groupby("mes")["valor"].sum().reset_index()
gastos_por_mes.columns = ["Mes", "Total"]

fig_barras = px.bar(
    gastos_por_mes,
    x="Mes",
    y="Total",
    title="💰 Total de Gastos por Mes",
    color_discrete_sequence=[COLOR_PRINCIPAL],
    text="Total"
)
fig_barras.update_traces(texttemplate="$%{text:,.0f}", textposition="outside")
fig_barras.update_layout(
    plot_bgcolor="white",
    paper_bgcolor="white",
    font=dict(family="Segoe UI", size=13),
    title_font=dict(size=16, color="#1a1a1a"),
    xaxis_title="Mes",
    yaxis_title="Total ($)",
)

# Gráfica 2 — Gastos necesarios vs innecesarios (dona)
if "esNecesario" in df.columns:
    necesario_counts = df["esNecesario"].value_counts().reset_index()
    necesario_counts.columns = ["Tipo", "Cantidad"]
    necesario_counts["Tipo"] = necesario_counts["Tipo"].map({True: "Necesario", False: "Innecesario"})

    fig_dona = px.pie(
        necesario_counts,
        values="Cantidad",
        names="Tipo",
        title="✅ Gastos Necesarios vs Innecesarios",
        hole=0.45,
        color_discrete_sequence=[COLOR_PRINCIPAL, "#dc3545"]
    )
    fig_dona.update_layout(
        font=dict(family="Segoe UI", size=13),
        title_font=dict(size=16, color="#1a1a1a"),
    )
else:
    fig_dona = go.Figure()
    fig_dona.add_annotation(text="Sin datos de necesidad", showarrow=False)

# Gráfica 3 — Tendencia de gastos en el tiempo (línea)
fig_linea = px.line(
    gastos_por_mes,
    x="Mes",
    y="Total",
    title="📈 Tendencia de Gastos",
    markers=True,
    color_discrete_sequence=[COLOR_PRINCIPAL]
)
fig_linea.update_traces(line=dict(width=3), marker=dict(size=8))
fig_linea.update_layout(
    plot_bgcolor="white",
    paper_bgcolor="white",
    font=dict(family="Segoe UI", size=13),
    title_font=dict(size=16, color="#1a1a1a"),
    xaxis_title="Mes",
    yaxis_title="Total ($)",
)

# Gráfica 4 — Top 5 gastos más altos
top5 = df.nlargest(5, "valor")[["descripcion", "valor", "fecha"]]
fig_top5 = px.bar(
    top5,
    x="valor",
    y="descripcion",
    orientation="h",
    title="🏆 Top 5 Gastos más Altos",
    color_discrete_sequence=[COLOR_SECUNDARIO],
    text="valor"
)
fig_top5.update_traces(texttemplate="$%{text:,.0f}", textposition="outside")
fig_top5.update_layout(
    plot_bgcolor="white",
    paper_bgcolor="white",
    font=dict(family="Segoe UI", size=13),
    title_font=dict(size=16, color="#1a1a1a"),
    xaxis_title="Valor ($)",
    yaxis_title="Descripción",
)

# ─────────────────────────────────────────
# 4. GENERAR REPORTE HTML
# ─────────────────────────────────────────

html_barras  = fig_barras.to_html(full_html=False, include_plotlyjs=False)
html_dona    = fig_dona.to_html(full_html=False, include_plotlyjs=False)
html_linea   = fig_linea.to_html(full_html=False, include_plotlyjs=False)
html_top5    = fig_top5.to_html(full_html=False, include_plotlyjs=False)

reporte_html = f"""
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reporte Spendy — Análisis de Gastos</title>
    <script src="https://cdn.plot.ly/plotly-latest.min.js"></script>
    <style>
        * {{ margin: 0; padding: 0; box-sizing: border-box; }}
        body {{ font-family: 'Segoe UI', sans-serif; background: #f0f4f1; color: #1a1a1a; }}

        .header {{
            background: #2d5a3d;
            color: white;
            padding: 32px 40px;
        }}
        .header h1 {{ font-size: 26px; font-weight: 600; margin-bottom: 4px; }}
        .header p  {{ color: #a8c5b0; font-size: 14px; }}

        .contenido {{ max-width: 1100px; margin: 0 auto; padding: 32px 20px; }}

        .tarjetas {{
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 16px;
            margin-bottom: 32px;
        }}
        .tarjeta {{
            background: white;
            border-radius: 12px;
            padding: 20px;
            border-left: 4px solid #2d5a3d;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
        }}
        .tarjeta:nth-child(2) {{ border-left-color: #007bff; }}
        .tarjeta:nth-child(3) {{ border-left-color: #28a745; }}
        .tarjeta:nth-child(4) {{ border-left-color: #dc3545; }}
        .tarjeta-label  {{ font-size: 12px; color: #777; margin-bottom: 8px; }}
        .tarjeta-valor  {{ font-size: 22px; font-weight: 700; color: #1a1a1a; }}

        .graficas-grid {{
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
            margin-bottom: 20px;
        }}
        .grafica-card {{
            background: white;
            border-radius: 14px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.06);
        }}
        .grafica-card.full {{ grid-column: 1 / -1; }}

        .footer {{
            text-align: center;
            padding: 24px;
            color: #999;
            font-size: 13px;
        }}
    </style>
</head>
<body>

<div class="header">
    <h1>💸 Spendy — Reporte de Análisis de Gastos</h1>
    <p>Generado automáticamente consumiendo la API real · {pd.Timestamp.now().strftime("%d/%m/%Y %H:%M")}</p>
</div>

<div class="contenido">

    <div class="tarjetas">
        <div class="tarjeta">
            <div class="tarjeta-label">Total Gastado</div>
            <div class="tarjeta-valor">${total_gastado:,.0f}</div>
        </div>
        <div class="tarjeta">
            <div class="tarjeta-label">Promedio por Gasto</div>
            <div class="tarjeta-valor">${promedio_gasto:,.0f}</div>
        </div>
        <div class="tarjeta">
            <div class="tarjeta-label">Gastos Necesarios</div>
            <div class="tarjeta-valor">{gastos_necesarios}</div>
        </div>
        <div class="tarjeta">
            <div class="tarjeta-label">Gastos Innecesarios</div>
            <div class="tarjeta-valor">{gastos_innecesarios}</div>
        </div>
    </div>

    <div class="graficas-grid">
        <div class="grafica-card">{html_barras}</div>
        <div class="grafica-card">{html_dona}</div>
        <div class="grafica-card full">{html_linea}</div>
        <div class="grafica-card full">{html_top5}</div>
    </div>

</div>

<div class="footer">
    Spendy Analytics · Reporte generado con Python + Plotly · API: {URL_GASTOS}
</div>

</body>
</html>
"""

# Guardar el archivo
with open("reporte.html", "w", encoding="utf-8") as f:
    f.write(reporte_html)

print("\n✅ Reporte generado exitosamente: reporte.html")
print("   Abre el archivo reporte.html en tu navegador para verlo")