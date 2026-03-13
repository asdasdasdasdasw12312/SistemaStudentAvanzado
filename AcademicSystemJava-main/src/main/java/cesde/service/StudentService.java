package cesde.service;

import cesde.domain.Student;
import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

public class StudentService {
    




    // Voy a crear una instancia unica de Student

    private List<Student> students = new ArrayList<>();
    public StudentService(List<Student> students){
        this.students = students; // Esto es una inyeccion de dependencias
    }
    static Scanner sc = new Scanner(System.in);
    public static String leerCorreo(){
        System.out.println("Ingrese el correo del estudiante");
        String a = sc.nextLine();
        if(a.contains("@") && a.contains("."))
            return a;
        else{
            System.out.println("Recuerde que un correo lleva la @ siempre");
            return leerCorreo();
        }


    }
    public static boolean leerStatus(String a){
        System.out.println("Ingrese: " + a +  " En caso de que quiera poner el status en activo de lo contrario ingrese cualquier letra");
        String entrada = sc.nextLine();
        if(entrada.equals(a))
        return true;
        else
            return false;
    }

    

    public static int leerNumero(){
        if(sc.hasNextInt()){
            int num = sc.nextInt();
            sc.nextLine();
            return num;
            
        }else{
            System.out.println("Es necesario ingresar un numero");
            sc.nextLine();
           
            return leerNumero();
        }
    }
    public static int leerNumeroEnRango(int minimo, int maximo){
        int a = leerNumero();
        if(a >= minimo && a <= maximo )
            return a;
        else{
            System.out.println("Ingrese un numero dentro del rango de: " + minimo + " - " + maximo);
            return leerNumeroEnRango(minimo, maximo);
        }
    }
    


    public Student createStudentService(){
        Student student = new Student();

        System.out.println("Ingrese el id del Estudiante");
        int id = leerNumeroEnRango( 1000, 9999);
        student.setId(id);
        
        System.out.println("Ingrese el Nombre del Estudiante");
        String name = sc.nextLine();
        student.setName(name);

        System.out.println("Ingrese el apellido del Estudiante");
        String lastName = sc.nextLine();
        student.setLastName(lastName);

        student.setEmail(leerCorreo());
        students.add(student);


        return student;

    }

    public Student updateStudentService(Student student){

        int option =0;
        System.out.println("Seleccione el dato a actualizar \n" +
                "1. id \n" +
                "2. Nombre \n" +
                "3. Apellido \n" +
                "4. Email \n" +
                "5. Estado \n" +
                "6. salir" );

        while(option != 6){
        option = leerNumeroEnRango( 1, 6);


       

        switch (option){
            case 1:
                System.out.println("Actualizar id");
                int id = leerNumeroEnRango( 1000, 9999);
                sc.nextLine();
                student.setId(id);
                break;
            case 2:
                System.out.println("Actualizar Nombre");
                String name = sc.nextLine();
                student.setName(name);
                break;
            case 3:
                System.out.println("Actualizar apellido");
                String lastName = sc.nextLine();
                student.setLastName(lastName);
                break;
            case 4:
                System.out.println("Actualizar email");
                String email = leerCorreo();
                student.setEmail(email);
                break;
            case 5: 
                System.out.println("Actualizar status");
                boolean status = leerStatus("a");
                student.setStatus(status);
                break;
        }
        }


        return student;
    }
        public Student getStudentById(int id){
            for(Student student : students){
                if(student.getId() == id){
                    return student;
                }
            }
             return null;
        
       
    }


}
