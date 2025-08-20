package assignment;

public class Main {

 
    static class Person {
        public String introduce() {
            return "I am a person.";
        }
    }
    static class Student extends Person {        
        public String introduce() {
            return "I am a student. I study hard!";
        }
    }

   
    static class Teacher extends Person {
      
        public String introduce() {
            return "I am a teacher. I teach students.";
        }
    }

   
    public static void describePerson(Person person) {
        System.out.println(person.introduce());
    }


    public static void main(String[] args) {
        Person p1 = new Person();
        Person p2 = new Student();
        Person p3 = new Teacher();

        describePerson(p1);
        describePerson(p2);
        describePerson(p3);
    }
}