package classlearn;

public class Car {
    String model;
    int year;
    int price;

    Car(){
        System.out.println(model+" "+year+" "+price);
    }

    Car (String model,int year,int price){
        this.model = model;
        this.year = year;
        this.price = price;
    }
    void display(){
        System.out.println(model+" "+year+" "+price);
    }
    public static void main(String[] args){
        Car c1 = new Car("audii",2025,1200000);
        Car c2 = new Car();
        c1.display();

    }
}
