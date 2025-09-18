package com.example.agendacontactos

class agenda
{
   private val contactos = mutableListOf<contacto>();

    fun agregarContacto(nombre: String,telefono: String)
    {
        val nuevo = contacto(nombre, telefono);
        contactos.add(nuevo);
        println("Contacto agregado: ${nombre} - ${telefono}");
    }
    fun mostrarTodosLosContactos()
    {
        if(contactos.isEmpty())
        {
            println("No hay contactos en la agenda.");
        }
        else
        {
            println("Contactos")
            for(i in contactos.indices)
            {
                val contacto = contactos [i];
                println("${ i + 1}. Nombre: ${contacto.nombre} - Teléfono: ${contacto.numero}");
            }
        }

    }
    fun buscarContacto(nombre: String ): contacto?
    {
        for (contacto in contactos) {
            if (contacto.nombre.equals(nombre, ignoreCase = true)) {
                return contacto;
            }
        }
            return null;

        }
    }
