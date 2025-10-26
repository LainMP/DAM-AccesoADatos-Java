package FicherosXml;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class MainElegirEmpleado {



    public static void main(String[] args) {

        File ficheroXml = new File("C:\\Users\\lainm\\Documents\\CFGS DAM\\ACCESO A DATOS\\Empleados.xml");
        if (ficheroXml.exists()) {
            System.out.println("La Fichero XML existe");
            //Crear el DocumentBuilderFactory -- Crea instancia de la fabrica
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            //Crear el constructor a partir de la Fabrica
            try {
                DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
                //El constructor lee el fichero y crea el arbol DOM
                //Se necesita parsear el contenido del fichero xml
                Document doc = dBuilder.parse(ficheroXml);
                //Ahora quiero  obtener el elemento raiz del doc
                Element rootElement = doc.getDocumentElement();
                //Obtener el nombre de la etiqueta raiz
                System.out.println(rootElement.getNodeName());

                NodeList listaEmpleados = rootElement.getElementsByTagName("empleado");
                System.out.println("Hay " +  listaEmpleados.getLength() + " elementos");

                Element empleado = (Element) listaEmpleados.item(1);

                String idEmpleado = getNodo("id", empleado);
                String nombreEmpleado = getNodo("nombre", empleado);
                String apellidoEmpleado = getNodo("apellido", empleado);
                System.out.println(idEmpleado);
                System.out.println(nombreEmpleado);
                System.out.println(apellidoEmpleado);

                NodeList listaTelefonos = rootElement.getElementsByTagName("telefono");
                System.out.println("Hay " +  listaTelefonos.getLength() + " telefonos");


                if(listaTelefonos.getLength()>0){
                    Element telefono = (Element) listaTelefonos.item(0);
                    System.out.println(listaTelefonos.item(0).getTextContent());
                }
                if(listaTelefonos.getLength()>1){
                    Element telefono = (Element) listaTelefonos.item(1);
                    System.out.println(listaTelefonos.item(1).getTextContent());
                }




                System.out.println("Fichero xml Procesado ok");
            }catch (ParserConfigurationException e){
                System.out.println("No se encontro el Documento XML");
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (SAXException e) {
                throw new RuntimeException(e);
            }
        }else{
            System.out.println("El archivo no existe");
        }

    }
    public static String getNodo(String etiqueta, Element element){
        NodeList lista = element.getElementsByTagName(etiqueta).item(0).getChildNodes();
        Node node = lista.item(0);
        return node.getNodeValue();
    }

}