package test.epam;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class UniqueAdultCities {

    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Anand", 25, new Address("Chennai")),
                new Person("Maya", 17, new Address("Mumbai")),
                new Person("Eli", 18, new Address("Delhi")),
                new Person("Ravi", 19, new Address("Chennai")),
                new Person("Neha", 30, new Address("Pune")));

        System.out.println(getUniqueAdultCities(people));
        System.out.println(getUniqueAdultCitiesOldJava(people));
    }

    static List<String> getUniqueAdultCities(List<Person> people) {
        return people.stream()
                .filter(person -> person.getAge() >= 18)
                .map(Person::getAddress)
                .filter(Objects::nonNull)
                .map(Address::getCity)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
    }

    static Set<String> getUniqueAdultCitiesOldJava(List<Person> people) {
       Set<String> uniqueCities = new java.util.HashSet<>();
       for (Person person : people) {
           if (person.getAge() >= 18) {
               Address address = person.getAddress();
                if (address != null) {
                     String city = address.getCity();
                     if (city != null) {
                          // Add city to a collection if it's not already present
                            uniqueCities.add(city);
                     }
                }
           }
       }
       return uniqueCities;
    }

    static class Person {
        private final String name;
        private final int age;
        private final Address address;

        Person(String name, int age, Address address) {
            this.name = name;
            this.age = age;
            this.address = address;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        Address getAddress() {
            return address;
        }
    }

    static class Address {
        private final String city;

        Address(String city) {
            this.city = city;
        }

        String getCity() {
            return city;
        }
    }
}
