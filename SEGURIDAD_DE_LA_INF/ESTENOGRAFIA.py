#!/usr/bin/env python3
"""
Script para analizar imágenes con posible contenido oculto mediante esteganografía
utilizando stegcracker de manera programática.
"""

import argparse
import os
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path


def verificar_dependencias():
    """Verifica que stegcracker esté instalado en el sistema."""
    try:
        subprocess.run(
            ["stegcracker", "--version"], 
            stdout=subprocess.PIPE, 
            stderr=subprocess.PIPE
        )
        print("[+] stegcracker está instalado correctamente")
        return True
    except FileNotFoundError:
        print("[!] ERROR: stegcracker no está instalado")
        print("[i] Instálalo con: pip install stegcracker")
        return False


def analizar_imagen(imagen_path, wordlist_path=None, output_dir=None, timeout=None):
    """
    Analiza una imagen utilizando stegcracker para buscar información oculta.
    
    Args:
        imagen_path: Ruta a la imagen a analizar
        wordlist_path: Ruta al diccionario de contraseñas (opcional)
        output_dir: Directorio de salida para los archivos extraídos
        timeout: Tiempo máximo en segundos para el análisis
    """
    if not os.path.exists(imagen_path):
        print(f"[!] ERROR: La imagen {imagen_path} no existe")
        return False
    
    # Preparar directorio de salida
    if output_dir:
        os.makedirs(output_dir, exist_ok=True)
        output_file = os.path.join(output_dir, os.path.basename(imagen_path) + ".out")
    else:
        output_file = imagen_path + ".out"
    
    # Construir el comando
    cmd = ["stegcracker", imagen_path]
    
    if wordlist_path:
        if not os.path.exists(wordlist_path):
            print(f"[!] ERROR: El diccionario {wordlist_path} no existe")
            return False
        cmd.append(wordlist_path)
    
    cmd.append(output_file)
    
    print(f"[+] Analizando {imagen_path}...")
    print(f"[i] Comando: {' '.join(cmd)}")
    
    try:
        process = subprocess.Popen(
            cmd,
            stdout=subprocess.PIPE,
            stderr=subprocess.PIPE,
            universal_newlines=True,
            bufsize=1
        )
        
        # Mostrar salida en tiempo real
        for line in process.stdout:
            print(line.strip())
        
        # Esperar a que termine con un timeout opcional
        try:
            if timeout:
                process.wait(timeout=timeout)
            else:
                process.wait()
        except subprocess.TimeoutExpired:
            process.kill()
            print(f"[!] Análisis cancelado: superó el tiempo límite de {timeout} segundos")
            return False
        
        # Verificar si se extrajo algún contenido
        if os.path.exists(output_file) and os.path.getsize(output_file) > 0:
            print(f"[+] ¡Éxito! Contenido extraído guardado en {output_file}")
            return True
        else:
            print("[-] No se encontró contenido oculto o la contraseña no está en el diccionario")
            return False
            
    except Exception as e:
        print(f"[!] ERROR durante el análisis: {str(e)}")
        return False


def analizar_directorio(dir_path, wordlist_path=None, output_dir=None, threads=2, timeout=None):
    """
    Analiza todas las imágenes en un directorio utilizando múltiples hilos.
    
    Args:
        dir_path: Ruta al directorio con imágenes
        wordlist_path: Ruta al diccionario de contraseñas
        output_dir: Directorio de salida para archivos extraídos
        threads: Número de hilos a utilizar
        timeout: Tiempo máximo por imagen en segundos
    """
    # Extensiones comunes de imágenes que podrían contener esteganografía
    extensiones = ['.jpg', '.jpeg', '.png', '.bmp', '.gif']
    
    # Buscar todas las imágenes en el directorio
    imagenes = []
    for ext in extensiones:
        imagenes.extend(list(Path(dir_path).glob(f"*{ext}")))
        imagenes.extend(list(Path(dir_path).glob(f"*{ext.upper()}")))
    
    if not imagenes:
        print(f"[!] No se encontraron imágenes en {dir_path}")
        return
    
    print(f"[+] Se encontraron {len(imagenes)} imágenes para analizar")
    
    # Crear directorio de salida si es necesario
    if output_dir:
        os.makedirs(output_dir, exist_ok=True)
    
    # Función para procesar una imagen en el ThreadPoolExecutor
    def procesar_imagen(img_path):
        return analizar_imagen(
            str(img_path), 
            wordlist_path=wordlist_path,
            output_dir=output_dir,
            timeout=timeout
        )
    
    # Procesar imágenes en paralelo
    with ThreadPoolExecutor(max_workers=threads) as executor:
        results = list(executor.map(procesar_imagen, imagenes))
    
    # Mostrar resultados
    exitos = results.count(True)
    print(f"\n[+] Análisis completado: {exitos} de {len(imagenes)} imágenes contenían información oculta")


def main():
    """Función principal"""
    # Ruta a la imagen comp.jpg en el mismo directorio que el script
    imagen_path = os.path.join(os.path.dirname(os.path.abspath(__file__)), "comp.jpg")
    
    # Verificar que stegcracker esté instalado
    if not verificar_dependencias():
        sys.exit(1)
    
    # Verificar si la imagen existe
    if not os.path.exists(imagen_path):
        print(f"[!] ERROR: La imagen {imagen_path} no existe en el directorio del script")
        sys.exit(1)
    
    print(f"[+] Imagen encontrada: {imagen_path}")
    
    # Puedes especificar un diccionario predeterminado si lo deseas
    # wordlist_path = "ruta/a/tu/diccionario.txt"  # Descomenta y modifica si necesitas un diccionario específico
    wordlist_path = None  # Usar diccionario predeterminado de stegcracker
    
    # Ejecutar el análisis de la imagen
    analizar_imagen(
        imagen_path, 
        wordlist_path=wordlist_path,
        output_dir=None,  # Guardar en el mismo directorio
        timeout=None  # Sin límite de tiempo
    )


if __name__ == "__main__":
    main()