package herramientas;

import java.io.*;

public class HerramientasFicheros {

    // 1. LEER FICHERO DE TEXTO (Línea a línea)
    // Úsalo si te piden: "Muestra por consola el contenido de un fichero"
    public static void leerTexto(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo texto: " + e.getMessage());
        }
    }

    // 2. ESCRIBIR BINARIO (DataOutputStream)
    // Úsalo si te piden: "Guarda tipos primitivos (int, double) en un .dat o .bin"
    public static void escribirBinario(String ruta) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(ruta))) {
            dos.writeInt(100);
            dos.writeDouble(99.50);
            dos.writeUTF("Cadena en binario");
            System.out.println("Binario escrito.");
        } catch (IOException e) {
            System.out.println("Error escribiendo binario: " + e.getMessage());
        }
    }

    // 3. LEER BINARIO (DataInputStream)
    // IMPORTANTE: Leer en el MISMO ORDEN que se escribió
    public static void leerBinario(String ruta) {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(ruta))) {
            // Si no sabes cuantos datos hay, usa un bucle infinito controlado por EOFException
            while(dis.available() > 0) {
                int n = dis.readInt();
                double d = dis.readDouble();
                String s = dis.readUTF();
                System.out.println("Leído: " + n + " - " + d + " - " + s);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo binario: " + e.getMessage());
        }
    }

    // 4. GESTIÓN DE FICHERO (Clase File)
    // Úsalo si te piden: "Comprueba si existe antes de crear"
    public static void comprobarYBorrar(String ruta) {
        File f = new File(ruta);
        if (f.exists()) {
            System.out.println("El fichero existe. Borrando...");
            f.delete();
        } else {
            System.out.println("El fichero no existe.");
        }
    }
}