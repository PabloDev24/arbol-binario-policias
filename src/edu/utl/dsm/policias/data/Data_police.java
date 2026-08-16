/*
 * Esta clase pertenece al paquete 'edu.utl.dsm.policias.data' y está diseñada 
 * para gestionar la lectura de datos de un archivo CSV que contiene información
 * sobre policías, y luego convertir esos datos en objetos de tipo 'Police'.
 */
package edu.utl.dsm.policias.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import edu.utl.dsm.policias.modelo.Police;

/**
 * Clase encargada de gestionar la obtención de datos de policías desde un archivo CSV.
 * Contiene métodos para leer, procesar y almacenar los datos en objetos de tipo 'Police'.
 * 
 * @author Carmen
 */
public class Data_police {
    /**
     * Método que obtiene todos los datos de policías desde un archivo CSV.
     * @return Un arreglo de objetos 'Police' que representa los datos del archivo.
     * @throws IOException Si ocurre un error al leer el archivo.
     */
    public Police[] getAll() throws IOException {
        // Variables auxiliares
        String strng; // Almacena temporalmente cada línea leída del archivo.
        int i = 0; // Contador para indexar los objetos Police en el arreglo.
        String[] info = new String[10]; // Arreglo temporal para almacenar los datos de cada línea.

        // Arreglo para almacenar todos los objetos Police (tamaño estimado en 463).
        Police[] policias = new Police[463];

        // Crea una referencia al archivo CSV que contiene los datos de policías.
        File doc = new File("police_killings.csv");

        // Se usa BufferedReader para leer el archivo línea por línea.
        BufferedReader obj = new BufferedReader(new FileReader(doc));
        
        // Se omite la primera línea, ya que usualmente contiene encabezados del CSV.
        obj.readLine();

        // Se lee cada línea del archivo hasta que no haya más datos.
        while ((strng = obj.readLine()) != null) {
            // Divide la línea leída en un arreglo de cadenas, separando por comas.
            info = strng.split(",");

            // Se crea un nuevo objeto Police con los datos procesados.
            Police poli = new Police(
                info[0], // Nombre o identificación del policía.
                Integer.parseInt(info[1]), // Edad, convertida de String a int.
                info[2], // Género.
                info[3], // Raza.
                info[4], // Ciudad o ubicación.
                Integer.parseInt(info[5]), // Año del incidente.
                Integer.parseInt(info[6]), // Mes del incidente.
                info[7], // Día del incidente.
                info[8], // Estado o condición.
                info[9]  // Otra información adicional.
            );

            // Se almacena el objeto Police en el arreglo.
            policias[i] = poli;
            i++; // Incrementa el índice para el siguiente objeto.
        }

        // Devuelve el arreglo completo de objetos Police.
        return policias;
    }
}
