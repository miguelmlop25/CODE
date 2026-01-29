import tkinter as tk
from tkinter import messagebox
import random

# Variables globales simuladas para almacenar datos del usuario
usuario_creado = ""
contraseña_creada = ""
telefono_usuario = ""
codigo_sms = ""  # Código enviado por "SMS" (simulado)

# Función que genera un código aleatorio de 6 dígitos como segundo factor de autenticación
def generar_codigo_sms():
    return str(random.randint(100000, 999999))

# Función para registrar al usuario (nombre, contraseña, teléfono)
def crear_registro():
    def registrar():
        # Usamos variables globales para almacenar los datos ingresados por el usuario
        global usuario_creado, contraseña_creada, telefono_usuario

        # Obtenemos los valores escritos en los campos de entrada
        usuario = usuario_entry.get().strip()
        contraseña = pass_entry.get()
        telefono = telefono_entry.get().strip()

        # Validamos que los campos no estén vacíos
        if not usuario or not contraseña or not telefono:
            messagebox.showerror("Error", "Todos los campos son obligatorios.")
        else:
            # Guardamos los datos del usuario
            usuario_creado = usuario
            contraseña_creada = contraseña
            telefono_usuario = telefono
            messagebox.showinfo("Registro", "¡Usuario registrado exitosamente!")
            ventana.destroy()  # Cerramos la ventana de registro
            iniciar_sesion()   # Iniciamos el flujo de inicio de sesión

    # Interfaz gráfica para el registro
    ventana = tk.Tk()
    ventana.title("Registro de Usuario")
    ventana.geometry("400x200")

    # Campos de entrada para usuario, contraseña y teléfono
    tk.Label(ventana, text="Nombre de usuario:").pack()
    usuario_entry = tk.Entry(ventana)
    usuario_entry.pack()

    tk.Label(ventana, text="Contraseña:").pack()
    pass_entry = tk.Entry(ventana, show='*')
    pass_entry.pack()

    tk.Label(ventana, text="Teléfono (ficticio):").pack()
    telefono_entry = tk.Entry(ventana)
    telefono_entry.pack()

    # Botón para registrar los datos
    tk.Button(ventana, text="Registrar", command=registrar).pack(pady=10)

    ventana.mainloop()

# Función para que el usuario inicie sesión con su nombre y contraseña
def iniciar_sesion():
    def verificar():
        # Obtenemos lo que el usuario escribió
        usuario = usuario_entry.get().strip()
        contraseña = pass_entry.get()

        # Verificamos si coincide con los datos registrados
        if usuario != usuario_creado or contraseña != contraseña_creada:
            messagebox.showerror("Error", "Usuario o contraseña incorrectos.")
        else:
            # Si los datos son correctos, generamos el código SMS simulado
            global codigo_sms
            codigo_sms = generar_codigo_sms()
            print(f"🔐 Código enviado por SMS (simulado): {codigo_sms}")  # Mostramos el código en consola
            messagebox.showinfo("Código SMS", f"Tu código ha sido enviado (simulado). Revisa la consola.")
            ventana.destroy()
            verificar_codigo_sms()  # Llamamos a la función para verificar el código

    # Interfaz de inicio de sesión
    ventana = tk.Tk()
    ventana.title("Inicio de Sesión")
    ventana.geometry("350x150")

    # Campos de entrada para el nombre de usuario y contraseña
    tk.Label(ventana, text="Usuario:").pack()
    usuario_entry = tk.Entry(ventana)
    usuario_entry.pack()

    tk.Label(ventana, text="Contraseña:").pack()
    pass_entry = tk.Entry(ventana, show='*')
    pass_entry.pack()

    # Botón para verificar las credenciales
    tk.Button(ventana, text="Ingresar", command=verificar).pack(pady=10)

    ventana.mainloop()

# Función para verificar el código enviado por "SMS"
def verificar_codigo_sms():
    def verificar():
        # Compara el código ingresado con el generado
        codigo_ingresado = codigo_entry.get().strip()
        if codigo_ingresado == codigo_sms:
            messagebox.showinfo("Éxito", "¡Autenticación completada! Acceso concedido.")
            ventana.destroy()  # Cerramos la ventana si el código es correcto
        else:
            messagebox.showerror("Error", "Código incorrecto. Intenta nuevamente.")

    # Interfaz para ingresar el código SMS
    ventana = tk.Tk()
    ventana.title("Verificación por SMS")
    ventana.geometry("300x120")

    tk.Label(ventana, text="Ingresa el código SMS:").pack()
    codigo_entry = tk.Entry(ventana)
    codigo_entry.pack()

    tk.Button(ventana, text="Verificar", command=verificar).pack(pady=10)

    ventana.mainloop()

# Iniciamos el programa con la función de registro
crear_registro()
