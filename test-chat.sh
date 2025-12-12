#!/bin/bash

echo "========================================="
echo "🤖 GEORGIE CHAT - FLUJO COMPLETO"
echo "========================================="
echo ""

echo "📝 1. SALUDO INICIAL"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=hola'
echo -e "\n"

echo "📝 2. OPCIÓN 1 - LUBRICANTES"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=1'
echo -e "\n"

echo "📝 3. OPCIÓN 2 - FILTROS"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=2'
echo -e "\n"

echo "📝 4. OPCIÓN 3 - BANDAS"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=3'
echo -e "\n"

echo "📝 5. OPCIÓN 4 - ANTICONGELANTES"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=4'
echo -e "\n"

echo "📝 6. SUBOPCIÓN A - USO AUTOMOTRIZ LIGERO"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=a'
echo -e "\n"

echo "📝 7. SUBOPCIÓN B - USO AUTOMOTRIZ PESADO"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=b'
echo -e "\n"

echo "📝 8. SUBOPCIÓN C - QUÍMICOS"
echo "-----------------------------------"
curl -s 'http://localhost:8080/api/chat/respuesta?pregunta=c'
echo -e "\n"

echo "========================================="
echo "✅ FLUJO COMPLETO TERMINADO"
echo "========================================="
