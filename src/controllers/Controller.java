package controllers;

import java.util.Scanner;

import models.Person;
import views.View;

public class Controller {
    private View view;
    private Person[] persons = new Person[0];
    private SortingMethods sortingMethods;
    private SearchMethods searchMethods;
    private Scanner scanner = new Scanner(System.in);

    public Controller(View view, SortingMethods sortingMethods, SearchMethods searchMethods) {
        this.view = view;
        this.persons = new Person[0];
        this.sortingMethods = sortingMethods;
        this.searchMethods = searchMethods;
    }

    public void start() {
        int option;

        do{
            option= view.showMenu();
            switch (option) {
                case 1:
                    inputPersons();
                    break;

                case 2:
                    view.displayPersons(persons);
                    break;

                case 3:
                    sortPersons();
                    break;

                case 4:
                    searchPerson();
                    break;

                case 5:
                    System.out.println("Saliendo del programa .........");
                    break;
            
                default:
                    break;
            }
        }while (option !=5);
    }

    public void inputPersons() {
        int n = 0;
        while (true) {
            System.out.print("¿Cuántas personas desea ingresar? ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                scanner.nextLine();
                if (n > 0) {
                    break;
                } else {
                    System.out.println("Por favor ingrese un número entero positivo.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
                scanner.next();
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\nPersona #" + (i + 1));
            addPersons();
        }
    }

    public void addPersons() {
        Person person = view.inputPerson();

        Person[] aux = new Person[persons.length + 1];

        for (int i = 0; i < persons.length; i++) {
            aux[i] = persons[i];
        }

        aux[persons.length] = person;
        persons = aux;

        System.out.println("Persona agregada correctamente.");
    }

    public void sortPersons() {
        if (persons.length == 0) {
            System.out.println("No hay personas registradas, porfavor agregue personas.");
            return;
        }

        int option = view.selectSortingMethod();

        switch (option) {
            case 1:
                sortingMethods.sortByNameWithBubble(persons);
                System.out.println("Ordenado por nombre usando (Bubble Mejorado).");
                break;

            case 2:
                sortingMethods.sortByNameWithSelectionDes(persons);
                System.out.println("Ordenado por nombre usando (Seleccion DESCENDENTE).");
                break;

            case 3:
                sortingMethods.sortByAgeWithInsertion(persons);
                System.out.println("Ordenado por edad usando (Insertion).");
                break;

            case 4:
                sortingMethods.sortByNameWithInsertion(persons);
                System.out.println("Ordenado por nombre usando (Insertion).");
                break;
        }

        view.displayPersons(persons);
    }

    public void searchPerson() {
        if (persons.length == 0) {
            System.out.println("No hay personas registradas.");
            return;
        }

        int option = view.selectSearchCriterion();
        Person result = null;

        switch (option) {
            case 1:
                if (!searchMethods.isSortedByAge(persons)) {
                    System.out.println("Ordenar por edad antes de buscar.");
                    return;
                }

                int age = view.inputAge();
                result = searchMethods.binarySearchByAge(persons, age);
                break;

            case 2:
                if (!searchMethods.isSortedByName(persons)) {
                    System.out.println("Ordenar por nombre antes de buscar.");
                    return;
                }

                String name = view.inputName();
                result = searchMethods.binarySearchByName(persons, name);
                break;
        }

        view.displaySearchResult(result);
    }

}
