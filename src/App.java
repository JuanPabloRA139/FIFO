import java.util.LinkedList;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<String> impresora = new LinkedList<>();

        impresora.add("Worksheet1.pdf");
        impresora.add("Presentacion.png");
        impresora.add("Instrucciones.docx");

        System.out.println("Documentos en espera: "+impresora);

        String archivoSiguiente = impresora.poll();
        System.out.println("Se imprimio el archivo: "+archivoSiguiente);

        System.out.println("Documentos en espera: "+impresora);

        impresora.add("Contaduria.xls");
        System.out.println("Se agrego un documento a la cola: "+impresora);

        System.out.println("Documentos en espera: "+impresora);
        archivoSiguiente = impresora.poll();
        System.out.println("Se imprimio el archivo: "+archivoSiguiente);
        System.out.println("Documentos en espera: "+impresora);
        

    }
}
