/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.com.mycompany.estructura_de_datos;

/**
 *
 * @author alumnog
 */
public class ESTRUCTURA_DE_DATOS_2025 {

    public static void main(String[] args) {
        
        //Datos primitivos
        
        //ENTEROS
        byte diaMes = 25;
        short anio = 2025;
        //int edad = 10;
        long granosArena = 100000000000000L;
        
        //NUMEROS DECIMALES
        float precio = 250.50f; // hasta 7 decimales
        double pi = 3.14161592; // hasta 15 decimales
        
        char grupo = 'c'; // Tamabien se puede poner numeros o simbolos entre ' '
        boolean activo = true; // valos true o false
        
        //Cadena de caracteres entre comillas dobles " "
        //String nombre = "Arturo Saiza"; 
        
        // Si escribes sout se escribe = System.out.println("");
        //char inicial = nombre.charAt(0);
        //System.out.println("La inicial es: " + inicial);
        
        //Control + espacio para que me ayude la cocmputadora
        
        int edad = 18;
        //String nombre = "Daniel";
        char inicial = 'D';
        long estrellas = 100000000000000000L;
        /*
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("La inicial del nombre del alumno es: " + inicial);
        System.out.println("El año actual es: " + anio);
        System.out.println("El día de hoy es: " + diaMes);
        System.out.println("La cantidad de estrellas es muy superior a: " + estrellas);
        System.out.println("el precio de uns inscripción de Netflix es: " + precio);
        System.out.println("El valor de pi es: " + pi);
        System.out.println("El siguiente dato es true " + activo);
        */
        
        
        // Longitud de el valor de la variable
        String nombre = "Arturo Garcia Saiza";
        System.out.println(nombre.length());
        System.out.println(nombre.charAt(0));
        System.out.println(nombre.charAt(nombre.length()-1));
        
        String contrasena = "Camaron25";
        
        if(contrasena.equals("Camaron25")){
            System.out.println("Bienvenido al Sistema");
        }else{
            System.out.println("Contraseña incorrecta");
        }
        
        
        String usuario = "Abelito";
        
        if(usuario.equalsIgnoreCase("AbElItO")){
            System.out.println("Usuario Correcto");
        }else{
            System.out.println("El usuario no existe!");
        }
        
        
        //Transformación
        //Convertir a Mayúscula
        System.out.println(nombre.toUpperCase());
        //Convertir a Minuscula
        System.out.println(nombre.toLowerCase());
        //Eliminar Espacio al principio y al final
        System.out.println(nombre.trim());
        
        String correo = "ddimb6002@gmail.com";
        
        //es gmail //temine en .com //que tenga @
        if(
                correo.contains("gmai") //TRUE si la variable contiene el parametro
                && correo.endsWith(".com") //TRUE si la terminación es correcta
                    ){
            System.out.println("Correo valido"); 
        }else {
            System.out.println("Correo invalido! XXXXX");
        }
        
        //regresa el indice, si no lo encuentra regresa -1
        System.out.println(correo.indexOf("@"));
        System.out.println(correo.startsWith("Kinberly"));
        
        //Extracción
        String clase = "EstructuraDeDatos";
        String palabra1 = clase.substring(0, 10);
        String palabra2 = clase.substring(10);
        
        System.out.println("Palabra original: " + clase);
        System.out.println("Primera parte: " + palabra1);
        System.out.println("Ultima parte: " + palabra2);
        
        //REMPLAZAR CARACTERES
        
        String itson = "INSTITUTO TECNOLOGICO DE SONORA";
        
        String itson2 = itson.replace(" ", "_");
        System.out.println(itson2);
        itson2 = itson.replace("T", "L");
        itson2 = itson2.replace("A", "E");
        System.out.println(itson2);
        
        //Remplazar muchos por uno
        System.out.println(itson.replaceAll("[AEIOUaeiou]", "*"));
        
        String palabra3 = "Hola Mundo";
        
        System.out.println(palabra3.replace("Mundo", "Casa de los famosos"));
        
        String nombres = "Lupita-Maria-Juana-Josefina-Daniel";
        
        String [] listaNombre = nombres.split("-");
        
        System.out.println("n1: " + listaNombre[0]);
        System.out.println("n2: " + listaNombre[1]);
        System.out.println("n3: " + listaNombre[2]);
        System.out.println("n4: " + listaNombre[3]);
        System.out.println("n4: " + listaNombre[4]);
        
        
    }
}
