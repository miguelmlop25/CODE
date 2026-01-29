import tkinter as tk # Para la interfaz gráfica
from tkinter import ttk, messagebox #comoponentes modernos y cuadros de mensaje
from Crypto.Cipher import PKCS1_OAEP # Para el cifrado RSA con relleno OAEP
from Crypto.PublicKey import RSA # para generar claves RSA 
import base64 # Para codificar/decodificar datos en base64
import os # Para operaciones del sistema de archivos

class CryptoApp:
    def __init__(self, root):
        """Inicializa la aplicación con la ventana principal"""
        self.root = root
        self.root.title("Cifrado/Descifrado - RSA") # Título de la ventana
        self.root.geometry("600x500") # Tamaño inicial de la ventana

        # Variables de control para la interfaz
        self.algorithm = tk.StringVar(value="RSA") # Algoritmo seleccionado (actualmente solo RSA)
        self.mode = tk.StringVar(value="Cifrar") # Modo de operación (Cifrar/Descifrar)
        self.input_text = tk.StringVar() # Texto de entrada (no se usa directamente)
        self.output_text = tk.StringVar() # Texto de salida (no se usa directamente)

        # Crear directorio para almacenar claves si no existe
        if not os.path.exists("rsa_key_storage"):
            os.makedirs("rsa_key_storage") # Crea el directorio
            self.generate_rsa_keys() # Genera las claves RSA iniciales

        # Construye la interfaz gráfica
        self.create_widgets()

    def generate_rsa_keys(self):
        """"Genera un nuevo par de claves RSA (privada y pública)"""
        try:
            # Genera clave RSA de 2048 bits (tamaño recomendado para seguridad actual)
            key = RSA.generate(2048)
            # Exporta las claves en formato PEM
            private_key = key.export_key() # Clave privada
            public_key = key.publickey().export_key() # Clave pública derivada
            # Guarda las claves en archivos 
            with open("rsa_key_storage/private.pem", "wb") as f:
                f.write(private_key) # Escribe clave privada

            with open("rsa_key_storage/public.pem", "wb") as f:
                f.write(public_key) # Escribe clave pública
        except Exception as e:
            # Muestra error si hay problemas generando las claves
            messagebox.showerror("Error", f"Error generando claves RSA: {str(e)}")

    def create_widgets(self):
        """Construye todos los componentes de la interfaz gráfica"""
        # Frame principal que contiene todos los elementos
        main_frame = ttk.Frame(self.root, padding="10")
        main_frame.pack(fill=tk.BOTH, expand=True)

        # Selección de algoritmo
        algo_frame = ttk.LabelFrame(main_frame, text="Algoritmo", padding="10")
        algo_frame.pack(fill=tk.X, pady=5)

        # Actualmente solo hay opción RSA, pero se deja preparado para futuras expansiones
        ttk.Radiobutton(algo_frame, text="RSA", variable=self.algorithm, value="RSA").pack(side=tk.LEFT, padx=5)

        # Selección de modo (Cifrar/Descifrar)
        mode_frame = ttk.LabelFrame(main_frame, text="Modo", padding="10")
        mode_frame.pack(fill=tk.X, pady=5)
        
        ttk.Radiobutton(mode_frame, text="Cifrar", variable=self.mode, value="Cifrar").pack(side=tk.LEFT, padx=5)
        ttk.Radiobutton(mode_frame, text="Descifrar", variable=self.mode, value="Descifrar").pack(side=tk.LEFT, padx=5)

        # Entrada de texto
        input_frame = ttk.LabelFrame(main_frame, text="Texto", padding="10")
        input_frame.pack(fill=tk.BOTH, expand=True, pady=5)

        # Área de texto para entrada (permite múltiples líneas)
        self.input_entry = tk.Text(input_frame, height=8)
        self.input_entry.pack(fill=tk.BOTH, expand=True)

        # Seccion de botones
        button_frame = ttk.Frame(main_frame)
        button_frame.pack(fill=tk.X, pady=5)

        # Botones con sus respectivas funciones
        ttk.Button(button_frame, text="Generar Claves", command=self.generate_rsa_keys).pack(side=tk.LEFT, padx=5)
        ttk.Button(button_frame, text="Procesar", command=self.process_data).pack(side=tk.LEFT, padx=5)
        ttk.Button(button_frame, text="Limpiar", command=self.clear_fields).pack(side=tk.LEFT, padx=5)

        # Sección de salida de resultados
        output_frame = ttk.LabelFrame(main_frame, text="Resultado", padding="10")
        output_frame.pack(fill=tk.BOTH, expand=True, pady=5)

        # Área de texto para mostrar resultados 
        self.output_entry = tk.Text(output_frame, height=8)
        self.output_entry.pack(fill=tk.BOTH, expand=True)

    def process_data(self):
        """Procesa el texto según el algoritmo y modo seleccionados"""
        # Obtiene las selecciones del usuario
        algo = self.algorithm.get() # Actualmente siempre "RSA"
        mode = self.mode.get() # Cifrar o Descifrar
        input_text = self.input_entry.get("1.0", tk.END).strip() # Texto desde el widget text

        # Validación de entrada vacía
        if not input_text:
            messagebox.showwarning("Advertencia", "Por favor ingrese un texto para procesar")
            return

        try:
            # Selección del algoritmo (RSA)
            if algo == "RSA":
                result = self.process_rsa(input_text, mode)

            # Muestra el resultado en el área de salida
            self.output_entry.delete("1.0", tk.END) # Limpia el área
            self.output_entry.insert("1.0", result) # Inserta el resultado

        except Exception as e:
            messagebox.showerror("Error", f"Error al procesar: {str(e)}")

    def process_rsa(self, text, mode):
        """Realiza el cifrado/Descifrado RSA según el modo seleccionado"""
        if mode == "Cifrar":
            # Cifrar con clave pública
            try:
                # Carga la clave pública desde el archivo
                with open("rsa_key_storage/public.pem", "rb") as f:
                    public_key = RSA.import_key(f.read())

                # Crea el cifrador con esquema OAEP (óptimo para la seguridad)
                cipher = PKCS1_OAEP.new(public_key)

                # Cifra el texto (debe ser en bytes, por eso enconde())
                ciphertext = cipher.encrypt(text.encode('utf-8'))

                # Devuelve el texto cifrado codificado en base64 para mejor visualización
                return base64.b64encode(ciphertext).decode('utf-8')
            except Exception as e:
                raise ValueError(f"Error al cifrar con RSA: {str(e)}")
        else:
            # Descifrado con clave privada
            try:
                # Carga la clave privada desde el archivo
                with open("rsa_key_storage/private.pem", "rb") as f:
                    private_key = RSA.import_key(f.read())

                # Crea el cifrador con esquema OAEP    
                cipher = PKCS1_OAEP.new(private_key)

                # Decodifica el base64 y luego descifra
                ciphertext = base64.b64decode(text)
                decrypted = cipher.decrypt(ciphertext)

                # Devuelve el textp descifrado como string
                return decrypted.decode('utf-8')
            except Exception as e:
                raise ValueError(f"Error al descifrar con RSA: {str(e)}")

    def clear_fields(self):
        """Limpia los campos de entrada y salida"""
        self.input_entry.delete("1.0", tk.END)
        self.output_entry.delete("1.0", tk.END)

# Punto de entrada de la aplicación 
if __name__ == "__main__":
    root = tk.Tk() # Crea la ventana principal
    app = CryptoApp(root) # Instancia nuestra aplicación 
    root.mainloop() # Inicia el bucle princpal de la interfaz