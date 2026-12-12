package Part2.Abstract.Problem3;

public class Main {
    public static void main(String[]args){
        BankAccount[] ac = new BankAccount[2];
        ac[0]= new SavingAccount("Swagatika", 111, 800000, 5);
        ac[1]= new CurrentAccount("Amrita", 999, 9000000, 3);
        System.out.println("-------Banking Management System--------");
        for(int i=0; i< ac.length; i++){
            ac[i].displayACType();
            ac[i].displayDetails();
            System.out.println("Interest:"+ac[i].calculateInterest());
            ac[i].deposit(5000);
            System.out.println("Update Bal:"+ac[i].bal);
            System.out.println();
        }
    }
}
