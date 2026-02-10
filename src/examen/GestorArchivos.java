package examen;

import java.io.*;
import java.util.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;

public class GestorArchivos {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- MENÚ EXAMEN ---");
            System.out.println("1. Generar Properties (Configuración)");
            System.out.println("2. Generar Fichero Texto (Lineas)");
            System.out.println("3. Generar XML (Estructura compleja)");
            System.out.println("4. Salir");
            System.out.print("Elige opción: ");

            // TRUCO SCANNER: Leer entero y limpiar buffer
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1: escribirProperties(); break;
                    case 2: escribirTexto(); break;
                    case 3: escribirXML(); break;
                    case 4: System.out.println("Fin."); break;
                    default: System.out.println("Opción incorrecta.");
                }
            } catch (Exception e) {
                System.out.println("ERROR GLOBAL: " + e.getMessage());
                e.printStackTrace();
            }
        } while (opcion != 4);
    }

    // --- OPCIÓN 1: PROPERTIES (Clave=Valor) ---
    private static void escribirProperties() throws IOException {
        System.out.println("\n-- GUARDANDO PROPERTIES --");

        Properties prop = new Properties();

        // 1. Pedir datos
        System.out.print("Dato 1 (ej. Autor): ");
        String dato1 = sc.nextLine();
        System.out.print("Dato 2 (ej. Version): ");
        String dato2 = sc.nextLine();

        // 2. Setear propiedades
        prop.setProperty("app.autor", dato1);
        prop.setProperty("app.version", dato2);

        // 3. Guardar fichero
        try (FileOutputStream fos = new FileOutputStream("configuracion.properties")) {
            prop.store(fos, "Fichero generado en el examen");
            System.out.println("Fichero .properties creado con éxito.");
        }
    }

    // --- OPCIÓN 2: TEXTO PLANO (FileWriter) ---
    private static void escribirTexto() throws IOException {
        System.out.println("\n-- GUARDANDO TEXTO PLANO --");

        // true en el constructor si quieres añadir al final (append), false para sobrescribir
        try (FileWriter fw = new FileWriter("salida.txt", false)) {

            System.out.print("¿Cuántas líneas quieres escribir?: ");
            int num = sc.nextInt();
            sc.nextLine(); // Limpiar buffer

            for (int i = 0; i < num; i++) {
                System.out.print("Introduce texto para la línea " + (i+1) + ": ");
                String texto = sc.nextLine();

                // Escribir con salto de línea
                fw.write("Linea " + (i+1) + ": " + texto + "\n");
            }
            System.out.println("Fichero .txt creado con éxito.");
        }
    }

    // --- OPCIÓN 3: XML (DOM) ---
    private static void escribirXML() {
        System.out.println("\n-- GUARDANDO XML --");
        ArrayList<Producto> lista = new ArrayList<>();

        // 1. Llenar lista (Simulación de datos)
        System.out.print("¿Cuántos productos?: ");
        int num = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < num; i++) {
            System.out.print("Código: ");
            String cod = sc.nextLine();
            System.out.print("Nombre: ");
            String nom = sc.nextLine();
            System.out.print("Precio: ");
            double pre = sc.nextDouble();
            sc.nextLine(); // Buffer
            lista.add(new Producto(cod, nom, pre));
        }

        try {
            // 2. Boilerplate para crear documento vacío
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.newDocument();

            // 3. Elemento Raíz
            Element raiz = doc.createElement("productos");
            doc.appendChild(raiz);

            // 4. Bucle para crear nodos hijos
            for (Producto p : lista) {
                Element producto = doc.createElement("producto");
                raiz.appendChild(producto);

                // Crear etiquetas hijas (Código)
                Element codigo = doc.createElement("codigo");
                codigo.appendChild(doc.createTextNode(p.getCodigo()));
                producto.appendChild(codigo);

                // Crear etiquetas hijas (Nombre)
                Element nombre = doc.createElement("nombre");
                nombre.appendChild(doc.createTextNode(p.getNombre()));
                producto.appendChild(nombre);

                // Crear etiquetas hijas (Precio - Convertir a String)
                Element precio = doc.createElement("precio");
                precio.appendChild(doc.createTextNode(String.valueOf(p.getPrecio())));
                producto.appendChild(precio);
            }

            // 5. Transformar árbol a fichero
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            // Esto hace que el XML salga indentado (bonito)
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File("datos.xml"));

            transformer.transform(source, result);
            System.out.println("Fichero XML generado con éxito.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}