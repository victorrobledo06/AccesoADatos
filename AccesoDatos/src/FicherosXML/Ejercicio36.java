package FicherosXML;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import java.io.File;


public class Ejercicio36 {

    public static void main(String[] args) {
        try {
            //  Crear el objeto DocumentBuilder
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            //  Crear un documento DOM vacío
            Document doc = builder.newDocument();

            //  Crear el nodo raíz <profesores>
            Element raiz = doc.createElement("profesores");
            doc.appendChild(raiz);

            //  Crear el nodo <profesor> con el atributo grupo="2DAM"
            Element profesor = doc.createElement("profesor");
            profesor.setAttribute("grupo", "2DAM");

            //  Crear el nodo texto "Juan Pérez" y añadirlo a <profesor>
            profesor.appendChild(doc.createTextNode("Juan Pérez"));

            //  Añadir <profesor> dentro de <profesores>
            raiz.appendChild(profesor);

            //  Preparar el transformador para salida por consola y archivo
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes"); // sangría
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");

            //  Mostrar el resultado por consola
            System.out.println(" XML generado:");
            transformer.transform(new DOMSource(doc), new StreamResult(System.out));

            //  Guardar el documento DOM en un fichero XML
            File archivo = new File("profesores.xml");
            transformer.transform(new DOMSource(doc), new StreamResult(archivo));

            System.out.println("\n Archivo 'profesores.xml' guardado correctamente en: " + archivo.getAbsolutePath());

        } catch (ParserConfigurationException | TransformerException e) {
            e.printStackTrace();
        }
    }
}
