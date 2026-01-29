import serial, threading, collections, csv, os
from datetime import datetime
import tkinter as tk
from tkinter import ttk, filedialog
import tkintermapview
from matplotlib.backends.backend_tkagg import FigureCanvasTkAgg
from matplotlib.figure import Figure
from PIL import ImageTk, Image

# Configuración de constantes
PUERTO = 'COM12'  # Puerto serial para la comunicación
BAUDIOS = 115200   # Velocidad de comunicación en baudios
MAX_PUNTOS = 50  # Número máximo de puntos a mostrar en las gráficas

class WidgetTermometro(tk.Canvas):
    def __init__(self, padre, ancho=80, alto=200, temp_min=0, temp_max=50, **kwargs):
        super().__init__(padre, width=ancho, height=alto, **kwargs)
        self.ancho = ancho
        self.alto = alto
        self.temp_min = temp_min
        self.temp_max = temp_max
        self.valor_temp = temp_min
        self.texto_temp = tk.StringVar(value=f"{self.valor_temp}°C")
        self._dibujar_termometro()
        self.create_text(ancho//2, alto-15, 
                       text=self.texto_temp.get(),
                       font=("Segoe UI", 14, "bold"),
                       fill="white",
                       tags="texto_temp")

    def _dibujar_termometro(self):
        self.delete("all")
        radio_bulbo = self.ancho // 3
        ancho_tallo = self.ancho // 5
        
        self.create_rectangle(
            self.ancho//2 - ancho_tallo//2,
            20,
            self.ancho//2 + ancho_tallo//2,
            self.alto - radio_bulbo - 30,
            outline="gray80", width=2, fill="#444444")
        
        self.create_oval(
            self.ancho//2 - radio_bulbo,
            self.alto - radio_bulbo*2 - 30,
            self.ancho//2 + radio_bulbo,
            self.alto - 30,
            outline="gray80", width=2, fill="#444444")
        
        altura_marca = self.alto - radio_bulbo*2 - 30
        for i in range(11):
            pos_y = 20 + (altura_marca - 20) * i / 10
            self.create_line(
                self.ancho//2 + ancho_tallo//2, pos_y,
                self.ancho//2 + ancho_tallo//2 + 5, pos_y,
                fill="white")
            temp = self.temp_max - i * (self.temp_max - self.temp_min) / 10
            if i % 2 == 0:
                self.create_text(
                    self.ancho//2 + ancho_tallo//2 + 15, pos_y,
                    text=f"{int(temp)}°", fill="white", font=("Segoe UI", 8))
        
        self._actualizar_mercurio()
        self.create_text(self.ancho//2, self.alto-15, 
                       text=self.texto_temp.get(),
                       font=("Segoe UI", 14, "bold"),
                       fill="white",
                       tags="texto_temp")

    def _actualizar_mercurio(self):
        temp = max(min(self.valor_temp, self.temp_max), self.temp_min)
        radio_bulbo = self.ancho // 3
        ancho_tallo = self.ancho // 5
        altura_marca = self.alto - radio_bulbo*2 - 30
        altura_mercurio = 20 + (altura_marca - 20) * (1 - (temp - self.temp_min) / (self.temp_max - self.temp_min))
        
        if temp < 20:
            color = "#1e90ff"
        elif temp < 30:
            color = "#32cd32"
        else:
            color = "#ff4500"
            
        self.create_rectangle(
            self.ancho//2 - ancho_tallo//2 + 2,
            altura_mercurio,
            self.ancho//2 + ancho_tallo//2 - 2,
            self.alto - radio_bulbo - 30,
            outline="", fill=color, tags="mercurio")
            
        self.create_oval(
            self.ancho//2 - radio_bulbo + 2,
            self.alto - radio_bulbo*2 - 30 + 2,
            self.ancho//2 + radio_bulbo - 2,
            self.alto - 32,
            outline="", fill=color, tags="mercurio")

    def actualizar_temperatura(self, temp):
        self.valor_temp = temp
        self.texto_temp.set(f"{temp:.1f}°C")
        self._dibujar_termometro()

class Seccion(ttk.LabelFrame):
    def __init__(self, padre, titulo, color_fondo, etiquetas, especificaciones_grafica):
        super().__init__(padre, text=titulo, padding=10)
        padre.master.estilo.configure(f"{titulo}.TLabelframe",
                                      background=color_fondo,
                                      borderwidth=2, relief="ridge")
        padre.master.estilo.configure(f"{titulo}.TFrame",
                                      background=color_fondo)
        
        if titulo == "BME280":
            font_size = 12
        else:
            font_size = 10
            
        padre.master.estilo.configure(f"{titulo}.TLabel",
                                      background=color_fondo,
                                      foreground="white",
                                      font=("Segoe UI", font_size, "bold"))

        self.etiquetas_datos = {}

        if titulo == "BME280":
            marco_superior = ttk.Frame(self)
            marco_superior.pack(fill="x", padx=5, pady=5)

            marco_etqs = ttk.Frame(marco_superior, style=f"{titulo}.TFrame")
            marco_etqs.pack(side=tk.LEFT, anchor="n")

            for etq in etiquetas:
                l = ttk.Label(marco_etqs, text=f"{etq}: --", style=f"{titulo}.TLabel")
                l.pack(anchor="w", padx=5, pady=2)
                self.etiquetas_datos[etq] = l

            self.termometro = WidgetTermometro(
                marco_superior, ancho=60, alto=160,
                temp_min=0, temp_max=50,
                bg=color_fondo, highlightthickness=0
            )
            self.termometro.pack(side=tk.LEFT, padx=15)

            self.figura = Figure(figsize=(4, 6), dpi=100)
            gs = self.figura.add_gridspec(3, 1)
            self.figura.subplots_adjust(hspace=0.5)

        elif titulo == "MQ135":
            marco_superior = ttk.Frame(self)
            marco_superior.pack(fill="x", padx=5, pady=5)

            marco_etqs = ttk.Frame(marco_superior, style=f"{titulo}.TFrame")
            marco_etqs.pack(side=tk.LEFT, anchor="n", fill="y")

            for etq in etiquetas:
                l = ttk.Label(marco_etqs, text=f"{etq}: --", style=f"{titulo}.TLabel")
                l.pack(anchor="w", padx=5, pady=2)
                self.etiquetas_datos[etq] = l

            marco_imagen = ttk.Frame(marco_superior)
            marco_imagen.pack(side=tk.RIGHT, padx=10)
            
            try:
                img = Image.open("LOGOS.png")
                img = img.resize((300, 150), Image.Resampling.LANCZOS)
                self.img_tk = ImageTk.PhotoImage(img)
                lbl_imagen = ttk.Label(marco_imagen, image=self.img_tk)
                lbl_imagen.pack()
            except Exception as e:
                lbl_error = ttk.Label(marco_imagen, text="Imagen no encontrada", style=f"{titulo}.TLabel")
                lbl_error.pack()

            self.figura = Figure(figsize=(4, 6), dpi=100)
            gs = self.figura.add_gridspec(5, 1)
            self.figura.subplots_adjust(hspace=0.7)
            self.termometro = None

        else:  # Sección GPS
            marco_superior = ttk.Frame(self)
            marco_superior.pack(fill="x", padx=5, pady=5)

            marco_etqs = ttk.Frame(marco_superior, style=f"{titulo}.TFrame")
            marco_etqs.pack(side=tk.LEFT, anchor="n", fill="y")

            for etq in etiquetas:
                l = ttk.Label(marco_etqs, text=f"{etq}: --", style=f"{titulo}.TLabel")
                l.pack(anchor="w", padx=5, pady=2)
                self.etiquetas_datos[etq] = l

            # Marco para la referencia de altitud
            marco_referencia = ttk.Frame(marco_superior, style=f"{titulo}.TFrame")
            marco_referencia.pack(side=tk.RIGHT, padx=10, pady=5)

            lbl_ref = ttk.Label(marco_referencia, text="Referencia Altitud", style=f"{titulo}.TLabel")
            lbl_ref.pack(pady=5)

            self.lbl_valor_ref = ttk.Label(marco_referencia, text="2000 m", style=f"{titulo}.TLabel")
            self.lbl_valor_ref.pack()

            self.canvas_flecha = tk.Canvas(marco_referencia, width=30, height=30, bg=color_fondo, highlightthickness=0)
            self.canvas_flecha.pack(pady=5)

            self.lbl_diferencia = ttk.Label(marco_referencia, text="+0.0 m", style=f"{titulo}.TLabel")
            self.lbl_diferencia.pack()

            self.termometro = None
            self.figura = Figure(figsize=(4, 2.5), dpi=100)
            gs = self.figura.add_gridspec(1, len(especificaciones_grafica))

        self.ejes = []
        self.cola_datos = []
        
        colors = ['#1f77b4', '#ff7f0e', '#2ca02c', '#d62728', '#9467bd',
                '#8c564b', '#e377c2', '#7f7f7f', '#bcbd22', '#17becf']
        
        for i, esp in enumerate(especificaciones_grafica):
            if titulo == "BME280":
                eje = self.figura.add_subplot(gs[i, 0])
            elif titulo == "MQ135":
                eje = self.figura.add_subplot(gs[i, 0])
            else:
                eje = self.figura.add_subplot(gs[0, i])
            
            eje.set_title(esp["label"], fontsize=9)
            eje.set_ylabel(esp.get("ylabel", ""))
            eje.grid(True, linestyle="--", alpha=0.5)
            
            color = colors[i % len(colors)]
            linea, = eje.plot([], [], lw=2, color=color)
            
            self.ejes.append((eje, linea))
            self.cola_datos.append(collections.deque(maxlen=MAX_PUNTOS))

        self.lienzo = FigureCanvasTkAgg(self.figura, master=self)
        self.lienzo.get_tk_widget().pack(fill="both", expand=True, pady=5)

    def actualizar_valores(self, valores_crudos):
        for clave, val in valores_crudos.items():
            if clave in self.etiquetas_datos:
                self.etiquetas_datos[clave].config(text=f"{clave}: {val}")
        if self.termometro and "Temperatura (°C)" in valores_crudos:
            self.termometro.actualizar_temperatura(valores_crudos["Temperatura (°C)"])

    def agregar_y_redibujar(self, nuevos_valores):
        for i, v in enumerate(nuevos_valores):
            dq = self.cola_datos[i]
            dq.append(v)
            xs = list(range(len(dq)))
            ys = list(dq)
            eje, linea = self.ejes[i]
            linea.set_data(xs, ys)
            eje.set_xlim(0, MAX_PUNTOS)
            if ys:
                eje.set_ylim(min(ys)*0.9, max(ys)*1.1)
        self.lienzo.draw()

    def actualizar_referencia_altitud(self, altitud_actual):
        referencia = 2000
        diferencia = altitud_actual - referencia
        color = "green" if diferencia >= 0 else "red"
        flecha = "↑" if diferencia >= 0 else "↓"
        texto = f"+{diferencia:.1f} m" if diferencia >= 0 else f"{diferencia:.1f} m"
        
        self.lbl_diferencia.config(text=texto, foreground=color)
        self.canvas_flecha.delete("all")
        
        if flecha == "↑":
            self.canvas_flecha.create_line(15, 25, 15, 5, arrow=tk.LAST, fill=color, width=2)
        else:
            self.canvas_flecha.create_line(15, 5, 15, 25, arrow=tk.LAST, fill=color, width=2)

class AplicacionLora(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Dashboard LoRa")
        self.geometry("1000x750")
        self.configure(bg="#333333")
        self.estilo = ttk.Style(self)
        
        self.esta_guardando = False
        self.archivo_csv = None
        self.escritor_csv = None

        cabecera = ttk.Label(self, text="📡 CANSAT MHM-1",
                         font=("Segoe UI",18,"bold"),
                         background="#333333", foreground="white")
        cabecera.pack(pady=10)

        self.marco_control = ttk.Frame(self, padding=8)
        self.marco_control.pack(fill="x", padx=8, pady=8)
        
        self.estilo.configure("Grabar.TButton", 
                           background="#28a165", 
                           foreground="red",
                           font=("Segoe UI", 9, "bold"))
        self.estilo.map("Grabar.TButton",
                     background=[("active", "#218838"), ("!disabled", "#28a745")],
                     foreground=[("!disabled", "black")])

        self.estilo.configure("Detener.TButton", 
                           background="#dc3545", 
                           foreground="black",
                           font=("Segoe UI", 9, "bold"))
        self.estilo.map("Detener.TButton",
                     background=[("active", "#c82333"), ("!disabled", "#dc3545")],
                     foreground=[("!disabled", "black")])
        
        self.var_estado = tk.StringVar(value="Estado: Esperando")
        self.etiqueta_estado = ttk.Label(self.marco_control, 
                                    textvariable=self.var_estado,
                                    font=("Segoe UI", 10),
                                    background="#333333",
                                    foreground="white")
        self.etiqueta_estado.pack(side=tk.LEFT, padx=10)
        
        self.boton_inicio = ttk.Button(self.marco_control, 
                                  text="▶️ Iniciar Grabación", 
                                  command=self.iniciar_grabacion,
                                  style="Grabar.TButton")
        self.boton_inicio.pack(side=tk.LEFT, padx=10)
        
        self.boton_detener = ttk.Button(self.marco_control, 
                                 text="⏹️ Detener Grabación", 
                                 command=self.detener_grabacion,
                                 style="Detener.TButton",
                                 state=tk.DISABLED)
        self.boton_detener.pack(side=tk.LEFT, padx=10)

        contenedor = ttk.Frame(self, style="TFrame", padding=5)
        contenedor.pack(fill="both", expand=True)
        contenedor.columnconfigure((0,1,2), weight=1, uniform="col")

        self.sec_bme = Seccion(contenedor, "BME280", "#4e73df",
            etiquetas=["Temperatura (°C)", "Presión (hPa)", "Humedad (%)"],
            especificaciones_grafica=[
                {"label":"Temp","ylabel":"°C","desc":"Temperatura del aire"},
                {"label":"Pres","ylabel":"hPa","desc":"Presión atmosférica"},
                {"label":"Hum","ylabel":"%","desc":"Humedad relativa"}
            ]
        )
        self.sec_bme.grid(row=0, column=0, sticky="nsew", padx=5, pady=5)

        self.sec_gps = Seccion(contenedor, "GPS", "#1cc88a",
            etiquetas=["Latitud", "Longitud", "Altitud (m)", "Satélites", "Fecha", "Hora"],
            especificaciones_grafica=[
                {"label":"Alt","ylabel":"m","desc":"Altitud GPS"}
            ]
        )
        self.sec_gps.grid(row=0, column=1, sticky="nsew", padx=5, pady=5)

        self.widget_mapa = tkintermapview.TkinterMapView(
            self.sec_gps, width=400, height=300, corner_radius=0
        )
        self.widget_mapa.set_tile_server("https://a.tile.openstreetmap.org/{z}/{x}/{y}.png")
        self.widget_mapa.set_zoom(12)
        self.marcador_gps = self.widget_mapa.set_marker(0, 0, text="📍", marker_color_circle="red")
        self.widget_mapa.pack(pady=5, fill="both", expand=True)

        self.sec_mq = Seccion(contenedor, "MQ135", "#e74a3b",
            etiquetas=["NH3 (ppm)",
                    "Alcohol (ppm)", "Benceno (ppm)", "CO2 (ppm)", "VOC (ppm)", "Calidad"],
            especificaciones_grafica=[
                {"label":"NH3","ylabel":"ppm","desc":"Amoníaco"},
                {"label":"Alc","ylabel":"ppm","desc":"Alcohol"},
                {"label":"Ben","ylabel":"ppm","desc":"Benceno"},
                {"label":"CO2","ylabel":"ppm","desc":"Dióxido de Carbono"},
                {"label":"VOC","ylabel":"ppm","desc":"Compuestos Orgánicos Volátiles"}
            ]
        )
        self.sec_mq.grid(row=0, column=2, sticky="nsew", padx=5, pady=5)

        self.ser = serial.Serial(PUERTO, BAUDIOS, timeout=1)
        self.en_ejecucion = True
        self.ultimos_datos = None
        
        threading.Thread(target=self._leer_serial, daemon=True).start()
        
        self.protocol("WM_DELETE_WINDOW", self.al_cerrar)

    def iniciar_grabacion(self):
        try:
            marca_tiempo = datetime.now().strftime("%Y%m%d_%H%M%S")
            nombre_archivo = filedialog.asksaveasfilename(
                initialdir=os.getcwd(),
                title="Guardar archivo CSV",
                initialfile=f"lora_data_{marca_tiempo}.csv",
                defaultextension=".csv",
                filetypes=[("Archivos CSV", "*.csv"), ("Todos los archivos", "*.*")]
            )
            
            if not nombre_archivo:
                return
                
            self.archivo_csv = open(nombre_archivo, 'w', newline='')
            
            encabezados = [
                "Timestamp", 
                "Temperatura (°C)", "Presión (hPa)", "Humedad (%)", "Altitud_BME (m)",
                "Latitud", "Longitud", "Altitud_GPS (m)", "Satélites", 
                "Fecha_GPS", "Hora_GPS",
                "ADC", "Voltaje (V)", "Rs/R0", "NH3 (ppm)", "Alcohol (ppm)", 
                "Benceno (ppm)", "CO2 (ppm)", "VOC (ppm)", "Calidad"
            ]
            
            self.escritor_csv = csv.DictWriter(self.archivo_csv, fieldnames=encabezados)
            self.escritor_csv.writeheader()
            
            self.esta_guardando = True
            self.var_estado.set(f"Estado: Grabando en {os.path.basename(nombre_archivo)}")
            self.boton_inicio.config(state=tk.DISABLED)
            self.boton_detener.config(state=tk.NORMAL)
            
        except Exception as e:
            self.var_estado.set(f"Error: {str(e)}")
    
    def detener_grabacion(self):
        if self.esta_guardando and self.archivo_csv:
            self.esta_guardando = False
            self.archivo_csv.close()
            self.archivo_csv = None
            self.escritor_csv = None
            
            self.var_estado.set("Estado: Grabación detenida")
            self.boton_inicio.config(state=tk.NORMAL)
            self.boton_detener.config(state=tk.DISABLED)
    
    def _guardar_fila_datos(self, valores_bme, valores_gps, valores_mq):
        if not self.esta_guardando or not self.escritor_csv:
            return
            
        try:
            datos_fila = {
                "Timestamp": datetime.now().strftime("%Y-%m-%d %H:%M:%S.%f")[:-3],
                "Temperatura (°C)": valores_bme["Temperatura (°C)"],
                "Presión (hPa)": valores_bme["Presión (hPa)"],
                "Humedad (%)": valores_bme["Humedad (%)"],
                "Altitud_BME (m)": valores_bme["Altitud (m)"],
                "Latitud": valores_gps["Latitud"],
                "Longitud": valores_gps["Longitud"],
                "Altitud_GPS (m)": valores_gps["Altitud (m)"],
                "Satélites": valores_gps["Satélites"],
                "Fecha_GPS": valores_gps["Fecha"],
                "Hora_GPS": valores_gps["Hora"],
                "ADC": valores_mq["ADC"],
                "Voltaje (V)": valores_mq["Voltaje (V)"],
                "Rs/R0": valores_mq["Rs/R0"],
                "NH3 (ppm)": valores_mq["NH3 (ppm)"],
                "Alcohol (ppm)": valores_mq["Alcohol (ppm)"],
                "Benceno (ppm)": valores_mq["Benceno (ppm)"],
                "CO2 (ppm)": valores_mq["CO2 (ppm)"],
                "VOC (ppm)": valores_mq["VOC (ppm)"],
                "Calidad": valores_mq["Calidad"]
            }
            
            self.escritor_csv.writerow(datos_fila)
            self.archivo_csv.flush()
            
        except Exception as e:
            print(f"Error al guardar datos: {e}")

    def _leer_serial(self):
        while self.en_ejecucion:
            linea = self.ser.readline().decode('utf-8', errors='ignore').strip()
            if not linea or linea.count(',') < 24:
                continue
            campos = linea.split(',')
            try:
                valores_bme = {
                  "Temperatura (°C)": float(campos[0]),
                  "Presión (hPa)": float(campos[1]),
                  "Humedad (%)": float(campos[2]),
                  "Altitud (m)": float(campos[3])
                }
                self.sec_bme.actualizar_valores(valores_bme)
                self.sec_bme.agregar_y_redibujar([
                    valores_bme["Temperatura (°C)"],
                    valores_bme["Presión (hPa)"],
                    valores_bme["Humedad (%)"]
                ])

                valores_gps = {
                  "Latitud":      float(campos[4]),
                  "Longitud":     float(campos[5]),
                  "Altitud (m)":  float(campos[6]),
                  "Satélites":    int(campos[9]),
                  "Fecha":        f"{int(campos[10]):04d}-{int(campos[11]):02d}-{int(campos[12]):02d}",
                  "Hora":         f"{int(campos[13]):02d}:{int(campos[14]):02d}:{int(campos[15]):02d}"
                }
                self.sec_gps.actualizar_valores(valores_gps)
                self.sec_gps.actualizar_referencia_altitud(valores_gps["Altitud (m)"])
                self.sec_gps.agregar_y_redibujar([valores_gps["Altitud (m)"]])
                lat, lon = valores_gps["Latitud"], valores_gps["Longitud"]
                self.widget_mapa.set_position(lat, lon)
                self.marcador_gps.set_position(lat, lon)

                valores_mq = {
                  "ADC":           int(campos[16]),
                  "Voltaje (V)":   float(campos[17]),
                  "Rs/R0":         float(campos[18]),
                  "NH3 (ppm)":     float(campos[19]),
                  "Alcohol (ppm)": float(campos[20]),
                  "Benceno (ppm)": float(campos[21]),
                  "CO2 (ppm)":     float(campos[22]),
                  "VOC (ppm)":     float(campos[23]),
                  "Calidad":       campos[24]
                }
                self.sec_mq.actualizar_valores(valores_mq)
                self.sec_mq.agregar_y_redibujar([
                  valores_mq["NH3 (ppm)"], valores_mq["Alcohol (ppm)"],
                  valores_mq["Benceno (ppm)"], valores_mq["CO2 (ppm)"],
                  valores_mq["VOC (ppm)"]
                ])
                
                if self.esta_guardando:
                    self._guardar_fila_datos(valores_bme, valores_gps, valores_mq)

            except Exception as e:
                print("Error al procesar datos:", e)

    def al_cerrar(self):
        if self.esta_guardando:
            self.detener_grabacion()
            
        self.en_ejecucion = False
        self.ser.close()
        self.destroy()

if __name__ == "__main__":
    app = AplicacionLora()
    app.mainloop()