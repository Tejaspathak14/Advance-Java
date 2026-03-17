class Person {
   void display() {
        System.out.println("this is parent class");
    }
}

class Student extends Person {
    void show() {
        System.out.println("this is child class");
//        super.display();
    }
    public  void main(String[]args){
        Student s1 = new Student();
        display();
        show();
    }
}
