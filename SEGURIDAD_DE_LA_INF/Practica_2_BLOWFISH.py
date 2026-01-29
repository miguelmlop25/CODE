# ALGORITMO DE BLOWFISH

# Importamos librerías necesarias para GUI y cifrado
import tkinter as tk
from tkinter import filedialog, messagebox
from Crypto.Cipher import Blowfish
from Crypto.Util.Padding import pad, unpad
from Crypto.Random import get_random_bytes

# Tamaño del bloque para Blowfish (siempre 8 bytes)
TAMANIO_BLOQUE = Blowfish.block_size

# Función que obtiene y valida la clave ingresada por el usuario
def obtener_clave():
    clave_texto = entrada_clave.get().encode()  # Convertimos la clave a bytes
    if not (4 <= len(clave_texto) <= 56):       # Blowfish solo admite claves de 4 a 56 bytes
        messagebox.showerror("Error de Clave", "La clave debe tener entre 4 y 56 caracteres.")
        return None
    return clave_texto

# Función para cifrar el mensaje y guardar en un archivo
def cifrar_y_guardar():
    clave = obtener_clave()      # Obtenemos la clave validada
    if clave is None:
        return

    mensaje = entrada_mensaje.get("1.0", tk.END).strip()  # Obtenemos el texto del área de mensaje
    if not mensaje:
        messagebox.showwarning("Advertencia", "Ingresa un mensaje para cifrar.")
        return
    
    iv = get_random_bytes(TAMANIO_BLOQUE)   # Generamos un vector de inicialización aleatorio (IV)
    cipher = Blowfish.new(clave, Blowfish.MODE_CBC, iv)  # Creamos el objeto cifrador
    datos_padded = pad(mensaje.encode(), TAMANIO_BLOQUE)  # Aplicamos padding al mensaje
    datos_cifrados = cipher.encrypt(datos_padded)         # Ciframos el mensaje

    # Pedimos al usuario que seleccione dónde guardar el archivo
    archivo = filedialog.asksaveasfilename(defaultextension=".bin", filetypes=[("Archivo binario", "*.bin")])
    if archivo:
        with open(archivo, "wb") as f:
            f.write(iv + datos_cifrados)  # Guardamos IV + datos cifrados
        messagebox.showinfo("Éxito", "Mensaje cifrado y guardado correctamente.")

# Función para cargar archivo cifrado y descifrarlo
def cargar_y_descifrar():
    clave = obtener_clave()  # Obtenemos la clave del usuario
    if clave is None:
        return

    # Pedimos al usuario que seleccione el archivo a cargar
    archivo = filedialog.askopenfilename(filetypes=[("Archivo binario", "*.bin")])
    if archivo:
        try:
            with open(archivo, "rb") as f:
                contenido = f.read()                      # Leemos contenido binario
                iv = contenido[:TAMANIO_BLOQUE]          # Extraemos el IV
                datos_cifrados = contenido[TAMANIO_BLOQUE:]  # Extraemos los datos cifrados

            cipher = Blowfish.new(clave, Blowfish.MODE_CBC, iv)  # Creamos objeto descifrador
            datos_descifrados = unpad(cipher.decrypt(datos_cifrados), TAMANIO_BLOQUE)  # Desciframos y quitamos padding
            mensaje = datos_descifrados.decode()  # Decodificamos a texto

            entrada_mensaje.delete("1.0", tk.END)    # Limpiamos el área de texto
            entrada_mensaje.insert(tk.END, mensaje)  # Insertamos el mensaje descifrado
            messagebox.showinfo("Éxito", "Mensaje descifrado correctamente.")
        except Exception as e:
            # Si ocurre un error al descifrar (clave incorrecta, archivo corrupto, etc.)
            messagebox.showerror("Error", f"No se pudo descifrar el archivo:\n{e}")

# ----- INTERFAZ GRÁFICA -----
ventana = tk.Tk()
ventana.title("Cifrado Blowfish con Clave Personalizada")

# Etiqueta y campo para la clave
tk.Label(ventana, text="Clave (4 a 56 caracteres):").pack(pady=(10, 0))
entrada_clave = tk.Entry(ventana, show="*", width=40)  # Entrada oculta para clave
entrada_clave.pack(pady=5)

# Área de texto para el mensaje
tk.Label(ventana, text="Mensaje:").pack(pady=5)
entrada_mensaje = tk.Text(ventana, height=8, width=50)
entrada_mensaje.pack(padx=10, pady=5)

# Botones para cifrar/guardar y cargar/descifrar
tk.Button(ventana, text="Cifrar y Guardar", command=cifrar_y_guardar).pack(pady=5)
tk.Button(ventana, text="Cargar y Descifrar", command=cargar_y_descifrar).pack(pady=5)

# Iniciamos la ventana
ventana.mainloop()