---
description: Pushes the changes
---

# Workflow: Hacer Push de Cambios

## Descripción
Este workflow te ayuda a subir tus cambios al repositorio remoto de manera segura.

## Pasos para Ejecutar

1. **Verifica el estado actual de tu repositorio:**
   ```bash
   git status
   ```

2. **Asegúrate de que todos los cambios estén confirmados (committed):**
   ```bash
   # Para ver los cambios pendientes de commit
   git diff --cached
   ```

3. **Obtén los últimos cambios del repositorio remoto:**
   ```bash
   git pull origin $(git branch --show-current)
   ```

4. **Ejecuta el script para hacer push:**
   ```bash
   #!/bin/bash
   
   # Obtener el nombre de la rama actual
   current_branch=$(git branch --show-current)
   
   echo "Vas a hacer push a la rama: $current_branch"
   read -p "¿Estás seguro de continuar? (s/n): " confirm
   
   if [ "$confirm" != "s" ] && [ "$confirm" != "S" ]; then
     echo "Operación cancelada."
     exit 1
   fi
   
   # Hacer push a la rama actual
   git push -u origin "$current_branch"
   
   echo "✅ Push completado exitosamente a $current_branch"
   ```

5. **Guarda el script** con el nombre `push-changes.sh` en la raíz de tu proyecto.

6. **Haz ejecutable el script:**
   ```bash
   chmod +x push-changes.sh
   ```

7. **Ejecuta el script:**
   ```bash
   ./push-changes.sh
   ```

## Notas
- Asegúrate de tener todos tus cambios confirmados (committed) antes de hacer push.
- Si hay conflictos al hacer pull, resuélvelos antes de continuar con el push.
- El script te pedirá confirmación antes de proceder con el push.
- La opción `-u` establece la rama remota como upstream, lo que te permitirá hacer solo `git push` en el futuro.

## Requisitos
- Git instalado en tu sistema
- Credenciales de Git configuradas correctamente
- Acceso de escritura al repositorio remoto
