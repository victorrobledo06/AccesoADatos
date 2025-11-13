package FicherosXML;


import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class Ejercicio35 {
    public static void main(String[] args) {
        try {
            // Crear el objeto DocumentBuilder
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Crear un documento DOM vacío
            Document doc = builder.newDocument();

            // Crear el nodo raíz <profesores>
            Element raiz = doc.createElement("profesores");
            doc.appendChild(raiz);

            // Crear el nodo <profesor> con el atributo grupo="2DAM"
            Element profesor = doc.createElement("profesor");
            profesor.setAttribute("grupo", "2DAM");

            // Crear el nodo texto "Juan Pérez" y añadirlo a <profesor>
            profesor.appendChild(doc.createTextNode("Juan Pérez"));

            // Añadir <profesor> dentro de <profesores>
            raiz.appendChild(profesor);

            // Transformar el DOM a texto XML y mostrarlo por consola
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes"); // Sangría
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

            // Escribir el XML por consola
            transformer.transform(new DOMSource(doc), new StreamResult(System.out));

        } catch (ParserConfigurationException | TransformerException e) {
            e.printStackTrace();
        }
    }
}
