package examen;

import java.io.*;
import java.util.Properties;
import javax.xml.parsers.*;
import org.w3c.dom.*;

public class LectorDatos {

    public static void main(String[] args) {
        System.out.println("--- INICIO DEL EXAMEN DE LECTURA ---");

        // 1. LEER CONFIGURACIÓN (ejercicio2.properties)
        leerConfiguracion();

        // 2. LEER FICHERO DE TEXTO CON SEPARADORES (alumnos.txt)
        leerAlumnosTxt();

        // 3. LEER XML (cursos.xml)
        leerCursosXML();
    }

    // --- PARTE 1: LEER PROPERTIES ---
    private static void leerConfiguracion() {
        System.out.println("\n>>> Leyendo Properties...");
        Properties config = new Properties();

        try (FileInputStream fis = new FileInputStream("ejercicio2.properties")) {
            config.load(fis);

            // Obtener valores por su clave
            String usuario = config.getProperty("usuario");
            String puerto = config.getProperty("puerto");

            System.out.println("Usuario: " + usuario);
            System.out.println("Puerto: " + puerto);

        } catch (IOException e) {
            System.out.println("Error leyendo properties: " + e.getMessage());
        }
    }

    // --- PARTE 2: LEER TXT CON SEPARADORES (|) ---
    // TRUCO EXAMEN: El símbolo | es especial, hay que usar "\\|"
    private static void leerAlumnosTxt() {
        System.out.println("\n>>> Leyendo Alumnos.txt...");

        File archivo = new File("alumnos.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Formato: Juan Perez|DAM1|6.0|8.5
                // Usamos split para trocear la línea
                String[] partes = linea.split("\\|");

                if (partes.length >= 4) { // Aseguramos que la línea está bien
                    String nombre = partes[0];
                    String curso = partes[1];
                    double nota1 = Double.parseDouble(partes[2]);
                    double nota2 = Double.parseDouble(partes[3]);

                    // Ejemplo de procesamiento: Calcular media
                    double media = (nota1 + nota2) / 2;

                    System.out.println("Alumno: " + nombre + " (" + curso + ") - Media: " + media);
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo texto: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Una nota no es un número válido.");
        }
    }

    // --- PARTE 3: LEER XML (DOM) ---
    private static void leerCursosXML() {
        System.out.println("\n>>> Leyendo Cursos.xml...");

        try {
            // 1. Cargar el fichero XML en memoria
            File archivoXml = new File("cursos.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(archivoXml);

            // Normalizar (opcional, pero recomendado)
            doc.getDocumentElement().normalize();

            // 2. Obtener lista de nodos con la etiqueta <curso>
            NodeList listaCursos = doc.getElementsByTagName("curso");

            // 3. Recorrer la lista
            for (int i = 0; i < listaCursos.getLength(); i++) {
                Node nodo = listaCursos.item(i);

                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) nodo;

                    // LEER ATRIBUTO (id="1")
                    String id = elemento.getAttribute("id");

                    // LEER ETIQUETAS HIJAS (<nombre>, <centro>)
                    String nombre = elemento.getElementsByTagName("nombre").item(0).getTextContent();
                    String centro = elemento.getElementsByTagName("centro").item(0).getTextContent();
                    String horas = elemento.getElementsByTagName("horasTotales").item(0).getTextContent();

                    System.out.println("Curso ID " + id + ": " + nombre + " en " + centro + " (" + horas + "h)");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}