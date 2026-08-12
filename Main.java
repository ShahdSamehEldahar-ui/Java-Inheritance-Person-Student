class Person {
    String name;
    int age;
    void displayInfo(){
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
}
}
  class Student extends Person{
    double grade ; 
  void displayInfo() {
        super.displayInfo();
        System.out.println("Grade" + grade) ;
  }
    }
      public class Main{
            public static void main (String[] args) {
              Student s = new Student(); 
                s.name = "Shahd" ;
                s.age = 19 ;
                s.grade = 95 ; 
                s.displayInfo() ;
            }
         }