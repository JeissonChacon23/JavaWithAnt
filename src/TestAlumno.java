import java.util.ArrayList;
import java.util.List;

public class TestAlumno {
    public static void main(String[] args) {
        List<Alumno> alumnos = new ArrayList<Alumno>();alumnos.add(new Alumno(1, "12345678", "Jeisson Javier", "Chacon", "Bootcamp", 4.3, 29));
        alumnos.add(new Alumno(2, "98765432", "Laura", "Martínez", "Backend", 3.8, 24));
        alumnos.add(new Alumno(3, "11223344", "Carlos", "Ramírez", "Frontend", 4.5, 27));
        alumnos.add(new Alumno(4, "22334455", "Valentina", "Gómez", "Bootcamp", 3.2, 22));
        alumnos.add(new Alumno(5, "33445566", "Andrés", "López", "Data Science", 4.7, 30));
        alumnos.add(new Alumno(6, "44556677", "María", "Hernández", "Backend", 2.9, 21));
        alumnos.add(new Alumno(7, "55667788", "David", "Torres", "Frontend", 4.0, 26));
        alumnos.add(new Alumno(8, "66778899", "Camila", "Rojas", "UX/UI", 3.6, 23));
        alumnos.add(new Alumno(9, "77889900", "Felipe", "Castro", "Bootcamp", 4.9, 28));
        alumnos.add(new Alumno(10, "88990011", "Natalia", "Vargas", "Data Science", 3.4, 25));
        alumnos.add(new Alumno(11, "99001122", "Santiago", "Morales", "Backend", 4.1, 29));

        System.out.println("Lista de alumnos");
        System.out.println("-------------");
        alumnos.stream().forEach(a -> a.imprimirDatos());

        System.out.println("\nAlumnos cuyo nombre inicia con L y J");
        System.out.println("-------------");
        alumnos.stream().filter(c -> c.getNombre().charAt(0) == 'L' || c.getNombre().charAt(0) == 'J').forEach(c -> c.imprimirDatos());

        System.out.println("\nImprimir el número de alumnos");
        System.out.println("-------------");
        System.out.println(alumnos.stream().count());

        System.out.println("\nImprimir el alumno con menor edad");
        System.out.println("-------------");
        System.out.println(alumnos.stream().min((a,b) -> a.getEdad() - b.getEdad()).get().getEdad());

        System.out.println("\nImprimir el alumno con mayor edad");
        System.out.println("-------------");
        System.out.println(alumnos.stream().max((a,b) -> a.getEdad() - b.getEdad()).get().getEdad());

        System.out.println("\nEncontrar el primer alumno");
        System.out.println("-------------");
        System.out.println(alumnos.stream().findFirst());

        System.out.println("\nEncontrar alumnos los cuales los nombres de los cursos terminen en d");
        System.out.println("-------------");
        alumnos.stream().filter(a -> a.getNombreCurso().endsWith("d")).forEach(Alumno::imprimirDatos);
        //alumnos.stream().filter(a -> a.getNombreCurso().endsWith("d")).forEach(a -> a.imprimirDatos());

        System.out.println("\nEncontrar alumnos los cuales el nombre contiene la letra a");
        System.out.println("-------------");
        alumnos.stream().filter(a -> a.getNombreCurso().contains("a")).forEach(Alumno::imprimirDatos);

        System.out.println("\nListar los alumnos que el tamaño de su nombre es mayot a diez caracteres");
        System.out.println("-------------");
        alumnos.stream().filter(a -> a.getNombre().length() > 10).forEach(Alumno::imprimirDatos);
    }
}






















