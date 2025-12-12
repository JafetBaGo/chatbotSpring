package com.example.georgiechat.service;

import com.example.georgiechat.model.ClienteSolicitud;
import com.example.georgiechat.model.ConversacionEstado;
import com.example.georgiechat.repository.ClienteSolicitudRepository;
import com.example.georgiechat.utils.CustomResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    @Autowired
    private ClienteSolicitudRepository clienteSolicitudRepository;

    @Autowired
    private CustomResponseEntity customResponseEntity;

    private final Map<String, ConversacionEstado> sesiones = new ConcurrentHashMap<>();
    private static final String SESSION_ID = "default";

    public String procesarMensaje(String mensaje) {
        ConversacionEstado estado = sesiones.computeIfAbsent(SESSION_ID, k -> new ConversacionEstado());
        String mensajeNormalizado = normalizar(mensaje);

        if (mensajeNormalizado.equals("menu") || mensajeNormalizado.equals("inicio")
                || mensajeNormalizado.equals("volver") || mensajeNormalizado.equals("cancelar")) {
            estado.reset();
            return getMensajeBienvenida();
        }

        if (mensajeNormalizado.equals("hola")) {
            estado.reset();
            return getMensajeBienvenida();
        }

        if (estado.getFlujo() == null) {
            return procesarSeleccionInicial(mensajeNormalizado, estado);
        }

        return procesarFlujo(mensaje, estado);
    }

    private String procesarSeleccionInicial(String opcion, ConversacionEstado estado) {
        switch (opcion) {
            case "1":
            case "uno":
            case "opcion 1":
            case "numero 1":
            case "busco un lubricante y grasas":
                estado.setFlujo("lubricantes");
                estado.setPaso(1);
                return "Perfecto, muchas gracias. Contamos con Lubricantes Shell, marca anglo-holandesa número 1 a nivel mundial. 🛢️\n\n" +
                        "📋 Pregunta 1 de 3:\n" +
                        "¿Cuál es el nombre de la aplicación o del lubricante que buscas o usas actualmente? (nombre y marca)";

            case "2":
            case "dos":
            case "opcion 2":
            case "numero 2":
            case "busco filtros":
                estado.setFlujo("filtros");
                estado.setPaso(1);
                return "Perfecto, muchas gracias. Contamos con la línea de filtros Sakura, marca japonesa líder en Asia, Europa y América. 🔧\n\n" +
                        "📋 Pregunta 1 de 4:\n" +
                        "¿Cuál es el número de filtro que requieres ?";

            case "3":
            case "tres":
            case "opcion 3":
            case "numero 3":
            case "busco bandas":
                estado.setFlujo("bandas");
                estado.setPaso(1);
                return "Perfecto, muchas gracias. 🔗\n\n" +
                        "📋 Pregunta 1 de 2:\n" +
                        "¿Cuál es el número impreso en tu banda o la aplicación (unidad o equipo donde será instalada)?";

            case "4":
            case "cuatro":
            case "opcion 4":
            case "numero 4":
            case "busco anticongelante y quimicos":
                return "Perfecto, contamos con la línea Prestone, líder en anticongelantes en EUA. ❄️\n\n" +
                        "Por favor selecciona el tipo de anticongelante que necesitas:\n" +
                        "a) Uso automotriz ligero\n" +
                        "b) Uso automotriz pesado\n" +
                        "c) Químicos";

            case "a":
                estado.setFlujo("anticongelante_ligero");
                estado.setPaso(1);
                return "Perfecto, anticongelante para uso automotriz ligero. 🚗\n\n" +
                        "📋 Pregunta 1 de 2:\n" +
                        "¿Para qué vehículo requieres el anticongelante?";

            case "b":
                estado.setFlujo("anticongelante_pesado");
                estado.setPaso(1);
                return "Perfecto, anticongelante para uso automotriz pesado. 🚛\n\n" +
                        "📋 Pregunta 1 de 2:\n" +
                        "¿Para qué vehículo lo solicitas?";

            case "c":
                estado.setFlujo("quimicos");
                estado.setPaso(1);
                return "Perfecto, químicos. 🧪\n\n" +
                        "📋 Pregunta 1 de 1:\n" +
                        "¿Qué químicos necesitas? (especifica el tipo y cantidad)";

            default:
                return "Disculpa, no entendí tu mensaje. Por favor selecciona una opción:\n" +
                        "1) Lubricantes y grasas\n" +
                        "2) Filtros\n" +
                        "3) Bandas\n" +
                        "4) Anticongelante y químicos\n\n" +
                        "O escribe 'hola' para empezar.";
        }
    }

    private String procesarFlujo(String respuesta, ConversacionEstado estado) {
        String flujo = estado.getFlujo();
        int paso = estado.getPaso();

        switch (flujo) {
            case "lubricantes":
                return procesarLubricantes(respuesta, estado, paso);
            case "filtros":
                return procesarFiltros(respuesta, estado, paso);
            case "bandas":
                return procesarBandas(respuesta, estado, paso);
            case "anticongelante_ligero":
                return procesarAnticongelanteLigero(respuesta, estado, paso);
            case "anticongelante_pesado":
                return procesarAnticongelantePesado(respuesta, estado, paso);
            case "quimicos":
                return procesarQuimicos(respuesta, estado, paso);
            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarLubricantes(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("lubricante", respuesta);
                estado.incrementarPaso();
                return "✅ Guardado: " + respuesta + "\n\n" +
                        "📋 Pregunta 2 de 3:\n" +
                        "¿En qué presentación lo buscas? (ej. cubeta, tambo, cartucho, totem 1000L)";

            case 2:
                estado.guardarDato("presentacion", respuesta);
                estado.incrementarPaso();
                return "✅ Guardado: " + respuesta + "\n\n" +
                        "📋 Pregunta 3 de 3:\n" +
                        "¿Qué cantidad necesitas? (en litros o presentación, ej. garrafa 3.5L, 5L, cubeta 19L, totem 1000L)";

            case 3:
                estado.guardarDato("cantidad", respuesta);
                estado.incrementarPaso();
                return "📝 Ahora necesito tus datos de contacto.\n\n" +
                        "Pregunta 1 de 4:\n" +
                        "¿Cuál es tu nombre completo?";

            case 4:
                estado.guardarDato("nombre", respuesta);
                estado.incrementarPaso();
                return "Pregunta 2 de 4:\n¿Cuál es tu correo electrónico?";

            case 5:
                estado.guardarDato("correo", respuesta);
                estado.incrementarPaso();
                return "Pregunta 3 de 4:\n¿Cuál es tu número telefónico?";

            case 6:
                estado.guardarDato("telefono", respuesta);
                estado.incrementarPaso();
                return "Pregunta 4 de 4:\n¿Cuál es tu dirección de envío?";

            case 7:
                estado.guardarDato("direccion", respuesta);

                guardarEnBD(estado); // ← AQUI SE GUARDA LA BD

                String resumen = generarResumen(estado);
                estado.reset();

                return "🎉 ¡Perfecto! Hemos recibido toda tu información.\n\n" +
                        resumen + "\n\n" +
                        "Un asesor revisará tu solicitud y te contactará pronto.\n\n" +
                        "Escribe 'menu' para volver al inicio.";

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarFiltros(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("numero_filtro", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 2 de 4:\n¿Cuál es la marca actual de uso?";

            case 2:
                estado.guardarDato("marca", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 3 de 4:\n¿Cuál es la aplicación necesaria?";

            case 3:
                estado.guardarDato("aplicacion", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 4 de 4:\n¿Cuántas unidades requieres?";

            case 4:
                estado.guardarDato("unidades", respuesta);
                estado.incrementarPaso();
                return "📝 Ahora necesito tus datos.\n\nPregunta 1 de 4:\n¿Cuál es tu nombre completo?";

            case 5:
                return procesarDatosContacto(respuesta, estado, 1);

            case 6:
                return procesarDatosContacto(respuesta, estado, 2);

            case 7:
                return procesarDatosContacto(respuesta, estado, 3);

            case 8:
                estado.guardarDato("direccion", respuesta);

                guardarEnBD(estado); // ← SE GUARDA BD

                String resumen = generarResumen(estado);
                estado.reset();
                return "🎉 ¡Perfecto! Hemos recibido toda tu información.\n\n" +
                        resumen + "\n\nUn asesor te contactará.";

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarBandas(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("numero_banda", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 2 de 2:\n¿Cuál es la marca que usas actualmente?";

            case 2:
                estado.guardarDato("marca", respuesta);
                estado.incrementarPaso();
                return "📝 Ahora necesito tus datos.\n\nPregunta 1 de 4:\n¿Cuál es tu nombre completo?";

            case 3:
                return procesarDatosContacto(respuesta, estado, 1);

            case 4:
                return procesarDatosContacto(respuesta, estado, 2);

            case 5:
                return procesarDatosContacto(respuesta, estado, 3);

            case 6:
                estado.guardarDato("direccion", respuesta);

                guardarEnBD(estado); // ← SE GUARDA BD

                String resumen = generarResumen(estado);
                estado.reset();
                return "🎉 ¡Perfecto! Información recibida.\n\n" + resumen;

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarAnticongelanteLigero(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("vehiculo", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 2 de 2:\n¿Qué formulación usas actualmente?";

            case 2:
                estado.guardarDato("formulacion", respuesta);
                estado.incrementarPaso();
                return "Pregunta 1 de 3:\n¿Cuál es tu nombre completo?";

            case 3:
                return procesarDatosContactoSimple(respuesta, estado, 1);

            case 4:
                return procesarDatosContactoSimple(respuesta, estado, 2);

            case 5:
                estado.guardarDato("telefono", respuesta);

                guardarEnBD(estado); // ← BD

                String resumen = generarResumen(estado);
                estado.reset();
                return "🎉 ¡Información completa!\n\n" + resumen;

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarAnticongelantePesado(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("vehiculo", respuesta);
                estado.incrementarPaso();
                return "📋 Pregunta 2 de 2:\n¿Qué presentación buscas?";

            case 2:
                estado.guardarDato("presentacion", respuesta);
                estado.incrementarPaso();
                return "Pregunta 1 de 3:\n¿Cuál es tu nombre completo?";

            case 3:
                return procesarDatosContactoSimple(respuesta, estado, 1);

            case 4:
                return procesarDatosContactoSimple(respuesta, estado, 2);

            case 5:
                estado.guardarDato("telefono", respuesta);

                guardarEnBD(estado); // ← BD

                String resumen = generarResumen(estado);
                estado.reset();
                return "🎉 ¡Listo! Tus datos han sido guardados.\n\n" + resumen;

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarQuimicos(String respuesta, ConversacionEstado estado, int paso) {
        switch (paso) {
            case 1:
                estado.guardarDato("quimicos", respuesta);
                estado.incrementarPaso();
                return "Pregunta 1 de 3:\n¿Cuál es tu nombre completo?";

            case 2:
                return procesarDatosContactoSimple(respuesta, estado, 1);

            case 3:
                return procesarDatosContactoSimple(respuesta, estado, 2);

            case 4:
                estado.guardarDato("telefono", respuesta);

                guardarEnBD(estado); // ← BD

                String resumen = generarResumen(estado);
                estado.reset();
                return "🎉 ¡Gracias! Tu solicitud fue registrada.\n\n" + resumen;

            default:
                estado.reset();
                return getMensajeBienvenida();
        }
    }

    private String procesarDatosContacto(String respuesta, ConversacionEstado estado, int pasoContacto) {
        switch (pasoContacto) {
            case 1:
                estado.guardarDato("nombre", respuesta);
                estado.incrementarPaso();
                return "Pregunta 2 de 4:\n¿Cuál es tu correo electrónico?";
            case 2:
                estado.guardarDato("correo", respuesta);
                estado.incrementarPaso();
                return "Pregunta 3 de 4:\n¿Cuál es tu número telefónico?";
            case 3:
                estado.guardarDato("telefono", respuesta);
                estado.incrementarPaso();
                return "Pregunta 4 de 4:\n¿Cuál es tu dirección?";
            default:
                return "";
        }
    }

    private String procesarDatosContactoSimple(String respuesta, ConversacionEstado estado, int pasoContacto) {
        switch (pasoContacto) {
            case 1:
                estado.guardarDato("nombre", respuesta);
                estado.incrementarPaso();
                return "Pregunta 2 de 3:\n¿Cuál es tu correo electrónico?";
            case 2:
                estado.guardarDato("correo", respuesta);
                estado.incrementarPaso();
                return "Pregunta 3 de 3:\n¿Cuál es tu número telefónico?";
            default:
                return "";
        }
    }

    private void guardarEnBD(ConversacionEstado estado) {
        Map<String, String> datos = estado.getDatos();

        ClienteSolicitud c = new ClienteSolicitud();

        c.setNombreCompleto(datos.get("nombre"));
        c.setCorreo(datos.get("correo"));
        c.setTelefono(datos.get("telefono"));
        c.setDireccion(datos.get("direccion"));

        c.setProductoNombre(
                datos.getOrDefault("lubricante",
                        datos.getOrDefault("numero_filtro",
                                datos.getOrDefault("numero_banda",
                                        datos.getOrDefault("vehiculo",
                                                datos.getOrDefault("quimicos", null))))))
        ;

        c.setProductoMarca(datos.getOrDefault("marca", null));
        c.setPresentacion(datos.getOrDefault("presentacion", null));
        c.setCantidad(datos.getOrDefault("cantidad", datos.getOrDefault("unidades", null)));

        clienteSolicitudRepository.save(c);
    }

    private String generarResumen(ConversacionEstado estado) {
        StringBuilder resumen = new StringBuilder("📋 Resumen de tu solicitud:\n");
        estado.getDatos().forEach((key, value) -> {
            String label = formatearLabel(key);
            resumen.append("• ").append(label).append(": ").append(value).append("\n");
        });
        return resumen.toString();
    }

    private String formatearLabel(String key) {
        switch (key) {
            case "lubricante": return "Lubricante";
            case "presentacion": return "Presentación";
            case "cantidad": return "Cantidad";
            case "numero_filtro": return "Número de filtro";
            case "marca": return "Marca";
            case "aplicacion": return "Aplicación";
            case "unidades": return "Unidades";
            case "numero_banda": return "Número de banda";
            case "vehiculo": return "Vehículo";
            case "formulacion": return "Formulación";
            case "quimicos": return "Químicos";
            case "nombre": return "Nombre";
            case "correo": return "Correo";
            case "telefono": return "Teléfono";
            case "direccion": return "Dirección";
            default: return key;
        }
    }

    private String getMensajeBienvenida() {
        return "Hola, soy tu asistente virtual Georgie. 👋\n\n" +
                "¿En qué podemos servirte? Ayúdame seleccionando una de las siguientes opciones:\n" +
                "1) Busco un Lubricante y grasas\n" +
                "2) Busco Filtros\n" +
                "3) Busco Bandas\n" +
                "4) Busco anticongelante y químicos";
    }

    private String normalizar(String input) {
        if (input == null) return "";
        return input.toLowerCase().trim()
                .replaceAll("[áàäâ]", "a")
                .replaceAll("[éèëê]", "e")
                .replaceAll("[íìïî]", "i")
                .replaceAll("[óòöô]", "o")
                .replaceAll("[úùüû]", "u")
                .replaceAll("[ñ]", "n");
    }



    //Encontrar a los usuarios
    @Transactional(readOnly = true)
    public ResponseEntity<?> findAll() {
        List<ClienteSolicitud> products = new ArrayList<>();
        String message = "";
        if(clienteSolicitudRepository.findAll().isEmpty()){
            message = "No hay clientes registrados";
        }else {
            message = "Clientes encontrados";
            for(ClienteSolicitud c : clienteSolicitudRepository.findAll()){
                products.add(c);
            }
        }
        return customResponseEntity.getOkResponse(message, "Ok", 200, products);
    }
}
