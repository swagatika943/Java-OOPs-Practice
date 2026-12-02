package Part2.Polymorphism.Problem9;

public class Main {
    public static void main(String[]args){
        Employee[] e = new Employee[2];
        e[0]=new Developer("Swagatika", 77777, "Java");
        e[1]=new Manager("Ammu", 99999, 5);

        for (int i = 0; i< e.length; i++){
            e[i].displayEmpDetails();
            e[i].displayRole();
            System.out.println("Bonus:"+e[i].calculateBonus(10));
            System.out.println("Extra Bonus:"+e[i].calculateBonus(10, 500));
            System.out.println();
        }
    }
}
