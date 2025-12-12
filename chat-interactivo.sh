#!/bin/bash

echo "========================================="
echo "🤖 GEORGIE CHAT - MODO INTERACTIVO"
echo "========================================="
echo "Escribe 'salir' para terminar"
echo ""

# Mensaje inicial
echo "🤖 Georgie: Iniciando conversación..."
respuesta=$(curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=hola')
echo "$respuesta"
echo ""

while true; do
    echo -n "👤 Tú: "
    read pregunta
    
    if [ "$pregunta" = "salir" ]; then
        echo "👋 ¡Hasta luego!"
        break
    fi
    
    if [ -z "$pregunta" ]; then
        continue
    fi
    
    echo ""
    echo "🤖 Georgie:"
    respuesta=$(curl -s "http://localhost:8080/api/chat/respuesta?pregunta=$pregunta")
    echo "$respuesta"
    echo ""
done
