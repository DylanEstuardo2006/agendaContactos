package com.example.agendacontactos

fun main() {
    val agenda = agenda();
    var opcion: Int;

    do {
        println("Eligre alguna opcion");
        println("1 añadir nuevo contacto");
        println("2 mostrar todos los contactos");
        println("3 buscar contacto");
        println("5 Salir del programa");

        opcion = readln().toInt();

        when (opcion) {
            1 -> {
                print("Ingrese el nombre: ")
                val nombre = readln()
                print("Ingrese el teléfono: ")
                val telefono = readln()
                agenda.agregarContacto(nombre, telefono)
            }
            2 -> agenda.mostrarTodosLosContactos()
            3 -> {
                print("Ingrese el nombre a buscar: ")
                val nombreBusqueda = readln()
                val contactoEncontrado = agenda.buscarContacto(nombreBusqueda)
                if (contactoEncontrado != null) {
                    println(" Contacto encontrado: ${contactoEncontrado.nombre} - ${contactoEncontrado.numero}")
                } else {
                    println(" No se encontró el contacto.")
                }
            }
            4 -> println("Saliendo de la agenda...")
            else -> println("Opcion no válida, intenta de nuevo.")
        }

        println() // Línea en blanco para dar espacio
    } while (opcion != 4)
}
