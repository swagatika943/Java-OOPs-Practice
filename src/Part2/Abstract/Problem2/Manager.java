package Part2.Abstract.Problem2;

   class Manager extends Employee{
       double allowance;
       public Manager(String name, int empId, double basicSal, double allowance){
           super(name, empId, basicSal);
           this.allowance=allowance;
       }
       @Override
       double calculateSal(){
           return basicSal + allowance;
       }
}
