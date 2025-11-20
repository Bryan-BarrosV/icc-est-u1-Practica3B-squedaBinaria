package views;

import java.util.Scanner;

import models.Person;

public class View {
    private Scanner scanner = new Scanner(System.in);

    public int showMenu() {
        int option;

        do {
            System.out.println("\n============ Menu ===========");
            System.out.println("==============================");
            System.out.println("1. Ingresar Persona");
            System.out.println("2. Listar Persona");
            System.out.println("3. Ordenar Persona");
            System.out.println("4. Buscar Persona");
            System.out.println("5. Salir");
            System.out.println("==============================");
            System.out.println("\nSeleccione una opcion: ");

            option = scanner.nextInt();

            if (option < 1 || option > 5) {
                System.out.println("Opcion Invalida. Por favor ingresar de nuevo....");
            }
        } while (option < 1 || option > 5);
        return option;
    }

    public Person inputPerson() {
        scanner.nextLine();
        System.out.println("Ingresar Nombre: ");
        String name = scanner.nextLine();
        int age;
        do {
            System.out.println("Ingresar edad: ");
            age = scanner.nextInt();

            if (age <= 0) {
                System.out.println("Edad no valida debe ser positiva y mayor a 0.");
            }
        } while (age <= 0);
        return new Person(name, age);
    }

    public int selectSortingMethod() {
        int option;
        do {
            System.out.println("\n=== MÉTODOS DE ORDENAMIENTO ===");
            System.out.println("1. Ordenar por Nombre [Burbuja Mejorado]");
            System.out.println("2. Ordenar por Nombre Descendente [Selección]");
            System.out.println("3. Ordenar por Edad [Inserción]");
            System.out.println("4. Ordenar por Nombre [Inserción]");
            System.out.print("Seleccione un método: ");

            option = scanner.nextInt();
            if (option < 1 || option > 4) {
                System.out.println("Porfavor ingresar una opcion Valida");
            }
        } while (option < 1 || option > 4);
        return option;
    }

    public int selectSearchCriterion() {
        int opcion;
        do {
            System.out.println("\n==Metodos de Busqueda==");
            System.out.println("1. Busqueda por edad");
            System.out.println("2. Busqueda por nombre");
            System.out.println("Seleccione Metodo de Busqueda: ");
            opcion = scanner.nextInt();
            if (opcion < 1 || opcion > 2) {
                System.out.println("Porfavor ingresar una opcion Valida");
            }
        } while (opcion < 1 || opcion > 2);
        return opcion;
    }

    public void displayPersons(Person[] persons) {
        System.out.println("\n===LISTA DE PERSONAS===");

        if (persons == null || persons.length == 0) {
            System.out.println("No hay personas registradas.");
            return;
        }

        for (Person people : persons) {
            System.out.println("Nombre: " + people.getName() + " | Edad: " + people.getAge());
        }
    }

    public void displaySearchResult(Person person) {
        if (person == null) {
            System.out.println("Persona no encontrada");
        } else {
            System.out.println("Persona encontrada: " + person.getName() + " | Edad: " + person.getAge());
        }
    }

    public String inputName() {
        scanner.nextLine();
        System.out.print("Ingrese el nombre a buscar: ");
        return scanner.nextLine();
    }

    public int inputAge() {
        int age;
        do {
            System.out.print("Ingrese la edad a buscar: ");
            age = scanner.nextInt();

            if (age <= 0) {
                System.out.println("Edad inválida. Debe ser > 0.");
            }
        } while (age <= 0);

        return age;
    }

}
