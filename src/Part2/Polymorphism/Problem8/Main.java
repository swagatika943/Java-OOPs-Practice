package Part2.Polymorphism.Problem8;

public class Main {
    public static void main(String[]args){
        Employee[] e = new Employee[3];
        e[0]=new Developer("Swagatika", 70000, "Java");
        e[1]=new Manager("Swayan", 90000, 6);
        e[2]=new Tester("Amrita", 40000, "Selenium");

        for(int i=0; i<e.length; i++){
            e[i].displayDetails();
            System.out.println("Bonus:"+e[i].calculateBonus());
            System.out.println();
        }
    }
}
