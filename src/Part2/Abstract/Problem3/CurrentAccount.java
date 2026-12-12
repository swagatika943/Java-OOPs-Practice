package Part2.Abstract.Problem3;

class CurrentAccount extends BankAccount{
    double interestRate;
    public CurrentAccount(String acHolder, int acNum, double bal, double interestRate){
        super(acHolder, acNum, bal);
        this.interestRate=interestRate;
    }
    @Override
    double calculateInterest(){
        return bal*interestRate/100;
    }
    @Override
    void displayACType(){
        System.out.println("AC Type: Current Account");
    }
}
