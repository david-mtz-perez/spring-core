---
description: test the changes and commits
---

# Workflow: Ejecutar Tests y Hacer Commit

## Descripción
Este workflow te ayuda a ejecutar los tests del proyecto y hacer commit de los cambios de manera segura.

## Pasos para Ejecutar

1. **Verifica los cambios pendientes:**
   ```bash
   git status
   ```

2. **Añade los archivos al staging area:**
   ```bash
   # Para añadir todos los archivos modificados
   git add .
   
   # O para añadir archivos específicos
   # git add archivo1.java archivo2.java
   ```

3. **Ejecuta los tests:**
   ```bash
   # Usando Maven
   mvn clean test
   
   # O usando el wrapper de Maven
   # ./mvnw clean test
   ```

4. **Si los tests pasan, haz commit de los cambios:**
   ```bash
   #!/bin/bash
   
   # Preguntar por el mensaje del commit
   read -p "Ingresa un mensaje descriptivo para el commit: " commit_message
   
   # Validar que se haya ingresado un mensaje
   if [ -z "$commit_message" ]; then
     echo "Error: Debes ingresar un mensaje para el commit."
     exit 1
   fi
   
   # Hacer commit con el mensaje
   git commit -m "$commit_message"
   echo "✅ Commit realizado con éxito"
   ```

5. **Guarda el script** con el nombre `commit-changes.sh` en la raíz de tu proyecto.

6. **Haz ejecutable el script:**
   ```bash
   chmod +x commit-changes.sh
   ```

7. **Ejecuta el script después de pasar los tests:**
   ```bash
   ./commit-changes.sh
   ```

## Notas
- Asegúrate de que todos los tests pasen antes de hacer commit.
- Escribe mensajes de commit claros y descriptivos.
- Si algún test falla, corrige los problemas antes de proceder con el commit.

## Requisitos
- Maven instalado o Maven Wrapper configurado en el proyecto
- Git instalado en tu sistema
