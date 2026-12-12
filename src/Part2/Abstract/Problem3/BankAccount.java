package Part2.Abstract.Problem3;

abstract class BankAccount {
    String acHolder;
    int acNum;
    double bal;
    public BankAccount(String acHolder, int acNum, double bal){
        this.acHolder=acHolder;
        this.acNum=acNum;
        this.bal=bal;
    }
    abstract double calculateInterest();
    abstract void displayACType();
    void deposit(double amt){
        if(amt > 0){
            bal = amt+bal;
            System.out.println("Deposit:"+ amt);
            System.out.println("New Balance:"+bal);
        } else {
            System.out.println("Invalid amount");
        }
    }
    void  displayDetails(){
        System.out.println("Ac Holder:"+acHolder);
        System.out.println("AcNum:"+acNum);
        System.out.println("Balance:"+bal);
    }
}
