package SerializablePersona;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class MainLeerFichPersona {

    public static Scanner sc = new Scanner(System.in);

    public static  void main(String[] args)  {

        File fichero = new File("C:\\Users\\lainm\\Desktop\\DAM\\personas.dat");

        try(FileInputStream fin = new FileInputStream(fichero)){
            ObjectInputStream ois = new ObjectInputStream(fin);

            while(true){
                Persona p = (Persona)ois.readObject();
                System.out.println(p.toString());
            }

        } catch (EOFException e) {
            System.out.println("No se han encontrado mas registros. - " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }


    }
}