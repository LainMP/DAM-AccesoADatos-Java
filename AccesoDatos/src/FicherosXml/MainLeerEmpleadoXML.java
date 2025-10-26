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

public class MainLeerEmpleadoXML {



    public static void main(String[] args)  {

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
                System.out.println("Fichero xml Procesado ok");
                //Para obtener todos los nodes hijos
                //necesito usar el metodo getChildNodes() que devuelve un NodeList con todos los hijos directos a el
                NodeList nList = rootElement.getChildNodes();
                System.out.println("Nodos: - " + nList.getLength() + "-");
                //Obtenemos el primer nodo hijo despues del elemento raiz
                //System.out.println(rootElement.getFirstChild().getNodeName());

                for(int i = 0; i < nList.getLength(); i++) {
                    Node nNode = nList.item(i);
                    //comprobar si el nodo existe o es un salto de linea
                    if(nNode.getNodeType() == Node.ELEMENT_NODE) {
                        //Si lo que obtenemos es un nodo elemento lo convertimos a un objeto element
                        Element eElement = (Element) nNode;
                        System.out.println(eElement.getNodeName());
                        for(int j = 0; j < eElement.getChildNodes().getLength(); j++) {
                            Node nChild = eElement.getChildNodes().item(j);
                            if(nChild.getNodeType() == Node.ELEMENT_NODE) {
                                Element eChild = (Element) nChild;
                                System.out.println(eChild.getNodeName() + ": " + eChild.getTextContent());
                            }
                        }
                        //Forma de mostrar con getElementsByTagName().
                        String telefonoMovil = eElement.getElementsByTagName("telefono").item(1).getTextContent();
                        System.out.println(telefonoMovil);
                        //Vamos a buscar solo un empleado.


                    }
                }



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
}