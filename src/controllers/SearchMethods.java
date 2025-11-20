package controllers;

import models.Person;

public class SearchMethods {
    public Person binarySearchByAge(Person[] people, int age) {
        int izquierda = 0;
        int derecha = people.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            int valorMedio = people[medio].getAge();

            if (valorMedio == age) {
                return people[medio];
            } else if (valorMedio > age) {
                derecha = medio - 1;
            } else {
                izquierda = medio + 1;
            }
        }
        return null;
    }

    public Person binarySearchByName(Person[] people, String name) {
        int izquierda = 0;
        int derecha = people.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            int comparacion = people[medio].getName().compareTo(name);

            if (comparacion == 0) {
                return people[medio];
            }

            if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return null;
    }

    public boolean isSortedByAge(Person[] people) {
        for (int i = 0; i < people.length - 1; i++) {
            if (people[i].getAge() > people[i + 1].getAge()) {
                return false;
            }
        }
        return true;
    }

    public boolean isSortedByName(Person[] people) {
        for (int i = 0; i < people.length - 1; i++) {
            if (people[i].getName().compareTo(people[i + 1].getName()) > 0) {
                return false;
            }
        }
        return true;
    }

}
