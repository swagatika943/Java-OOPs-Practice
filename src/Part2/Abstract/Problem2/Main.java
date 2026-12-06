package Part2.Abstract.Problem2;

public class Main {
    public static void main(String[]args){
        Employee[] e = new Employee[3];
        e[0] = new Developer("Swagatika", 101, 40000, 5000);
        e[1] = new Manager("Ammu", 102, 60000, 10000);
        e[2] = new Tester("Luncy", 103, 30000, 40000);

        System.out.println("------Employee Sal Management-------");
        for (int i=0; i< e.length; i++){
            e[i].displayDetails();
            System.out.println("Final Sal:"+e[i].calculateSal());
            System.out.println();
        }
    }
}
