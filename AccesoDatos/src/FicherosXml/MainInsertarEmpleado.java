package FicherosXml;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.io.IOException;

public class MainInsertarEmpleado {



    public static void main(String[] args) {

        try{
            File ficheroXml = new File("C:\\Users\\lainm\\Documents\\CFGS DAM\\ACCESO A DATOS\\Empleados.xml");
            if (ficheroXml.exists()){
                System.out.println("Fichero ya existe");
            }
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(ficheroXml);
            Element rootElement = doc.getDocumentElement();
            System.out.println("Adding empleado");

            Element nuevoEmpleado = (Element) doc.createElement("empleado");
            Element id = (Element) doc.createElement("id");
            Element nombre = (Element) doc.createElement("nombre");
            Element apellido = (Element) doc.createElement("apellido");
            id.appendChild(doc.createTextNode("111"));
            nombre.appendChild(doc.createTextNode("Luis"));
            apellido.appendChild(doc.createTextNode("Macho"));

            nuevoEmpleado.appendChild(id);
            nuevoEmpleado.appendChild(nombre);
            nuevoEmpleado.appendChild(apellido);

            rootElement.appendChild(nuevoEmpleado);
            System.out.println("Nuevo empleado agregado");




            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(ficheroXml);
            transformer.transform(source, result);


        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        } catch (TransformerConfigurationException e) {
            throw new RuntimeException(e);
        } catch (TransformerException e) {
            throw new RuntimeException(e);
        }

    }
}