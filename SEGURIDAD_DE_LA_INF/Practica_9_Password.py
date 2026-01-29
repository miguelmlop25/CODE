# AUTENTICACIÓN POR CONTRASEÑA

import tkinter as tk
from tkinter import messagebox

# Variables globales que almacenan los datos del usuario registrado
usuario_creado = ""
contraseña_creada = ""
respuesta_seguridad = ""
intentos = 0  # Contador de intentos fallidos de inicio de sesión
intentos_maximos = 5  # Límite de intentos antes de activar la recuperación

# Función para registrar al usuario por primera vez
def crear_registro():
    def registrar():
        # Permite acceder a las entradas de texto locales dentro de esta función
        nonlocal usuario_entry, pass_entry, confirmar_entry, seguridad_entry
        global usuario_creado, contraseña_creada, respuesta_seguridad

        # Obtener valores ingresados por el usuario
        usuario = usuario_entry.get().strip()
        pass1 = pass_entry.get()
        pass2 = confirmar_entry.get()
        seguridad = seguridad_entry.get().strip()

        # Validaciones básicas
        if not usuario:
            messagebox.showerror("Error", "Debes crear un usuario.")
        elif not pass1 or not pass2:
            messagebox.showerror("Error", "La contraseña no puede estar vacía.")
        elif pass1 != pass2:
            messagebox.showerror("Error", "Las contraseñas no coinciden.")
        else:
            # Guardar datos del registro
            usuario_creado = usuario
            contraseña_creada = pass1
            respuesta_seguridad = seguridad
            messagebox.showinfo("Éxito", "¡Usuario registrado exitosamente!")
            registro.destroy()      # Cierra la ventana de registro
            iniciar_sesion()        # Llama a la ventana de inicio de sesión

    # Ventana de interfaz para el registro
    registro = tk.Tk()
    registro.title("Registro de Usuario")
    registro.geometry("400x300")

    # Campos del formulario de registro
    tk.Label(registro, text="Crea tu nombre de usuario:").pack()
    usuario_entry = tk.Entry(registro)
    usuario_entry.pack()

    tk.Label(registro, text="Crea tu contraseña:").pack()
    pass_entry = tk.Entry(registro, show='*')
    pass_entry.pack()

    tk.Label(registro, text="Confirma tu contraseña:").pack()
    confirmar_entry = tk.Entry(registro, show='*')
    confirmar_entry.pack()

    tk.Label(registro, text="Color favorito (pregunta de seguridad):").pack()
    seguridad_entry = tk.Entry(registro)
    seguridad_entry.pack()

    tk.Button(registro, text="Registrar", command=registrar).pack(pady=10)

    registro.mainloop()  # Mantiene abierta la ventana hasta que se cierre

# Función para iniciar sesión con usuario y contraseña
def iniciar_sesion():
    def verificar_credenciales():
        nonlocal usuario_entry, pass_entry
        global intentos

        # Obtener valores ingresados
        usuario = usuario_entry.get().strip()
        contraseña = pass_entry.get()

        # Verificaciones
        if usuario != usuario_creado:
            messagebox.showerror("Error", "Usuario no encontrado.")
        elif contraseña == contraseña_creada:
            messagebox.showinfo("Éxito", "¡Acceso concedido!")
            ventana.destroy()  # Cierra la ventana de inicio de sesión
        else:
            # Contraseña incorrecta
            intentos += 1
            if intentos >= intentos_maximos:
                # Si se superan los intentos, se redirige a recuperación
                messagebox.showwarning("Límite alcanzado", "Demasiados intentos. Iniciando recuperación...")
                ventana.destroy()
                recuperar_contraseña()
            else:
                restantes = intentos_maximos - intentos
                messagebox.showerror("Error", f"Contraseña incorrecta. Intentos restantes: {restantes}")

    # Crear ventana para ingresar usuario y contraseña
    ventana = tk.Tk()
    ventana.title("Inicio de Sesión")
    ventana.geometry("350x180")

    # Campos de entrada
    tk.Label(ventana, text="Usuario:").pack()
    usuario_entry = tk.Entry(ventana)
    usuario_entry.pack()

    tk.Label(ventana, text="Contraseña:").pack()
    pass_entry = tk.Entry(ventana, show='*')
    pass_entry.pack()

    tk.Button(ventana, text="Ingresar", command=verificar_credenciales).pack(pady=10)

    ventana.mainloop()

# Función que se activa si se fallan muchos intentos de acceso
def recuperar_contraseña():
    def verificar_respuesta():
        respuesta = respuesta_entry.get().strip()
        # Comprobar si la respuesta coincide con la respuesta registrada
        if respuesta.lower() == respuesta_seguridad.lower():
            frame.destroy()
            cambiar_contraseña()  # Si es correcta, permitir cambio de contraseña
        else:
            messagebox.showerror("Error", "Respuesta incorrecta. Acceso denegado.")
            frame.destroy()  # Cierra ventana si la respuesta es incorrecta

    # Ventana para pregunta de seguridad
    frame = tk.Tk()
    frame.title("Recuperación de Contraseña")
    frame.geometry("350x120")

    tk.Label(frame, text="¿Cuál es tu color favorito?").pack()
    respuesta_entry = tk.Entry(frame)
    respuesta_entry.pack()
    tk.Button(frame, text="Verificar", command=verificar_respuesta).pack(pady=10)

    frame.mainloop()

# Permite al usuario cambiar la contraseña si pasa la verificación
def cambiar_contraseña():
    def cambiar():
        nonlocal nueva_entry, confirmar_entry
        global contraseña_creada, intentos

        nueva = nueva_entry.get()
        confirmar = confirmar_entry.get()

        # Validaciones del cambio
        if not nueva or not confirmar:
            messagebox.showerror("Error", "La contraseña no puede estar vacía.")
        elif nueva != confirmar:
            messagebox.showerror("Error", "Las contraseñas no coinciden.")
        else:
            contraseña_creada = nueva
            intentos = 0  # Reiniciar intentos tras cambio
            messagebox.showinfo("Éxito", "¡Contraseña cambiada exitosamente!")
            frame.destroy()
            iniciar_sesion()  # Regresar al inicio de sesión

    # Ventana para cambio de contraseña
    frame = tk.Tk()
    frame.title("Cambiar Contraseña")
    frame.geometry("400x150")

    tk.Label(frame, text="Nueva contraseña:").pack()
    nueva_entry = tk.Entry(frame, show='*')
    nueva_entry.pack()

    tk.Label(frame, text="Confirma nueva contraseña:").pack()
    confirmar_entry = tk.Entry(frame, show='*')
    confirmar_entry.pack()

    tk.Button(frame, text="Cambiar Contraseña", command=cambiar).pack(pady=10)

    frame.mainloop()

# Punto de entrada principal del programa
crear_registro()
