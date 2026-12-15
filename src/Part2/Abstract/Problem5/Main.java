package Part2.Abstract.Problem5;

public class Main {
    public static void main(String[]args){
        FoodItem[] f= new FoodItem[3];
        f[0]= new Pizza("Pizza", 250, 50);
        f[1]= new Burger("Burger",120, 20);
        f[2]= new Biryani("Biryani", 180, 30);

        System.out.println("-----Online Food Ordering System------");
        for(int i=0; i< f.length; i++){
            f[i].displayCategory();
            f[i].displayDetails();

            if(i==0) {
                System.out.println("Final Price:" + f[i].calculatePrice(2));
            }else if (i==1) {
                System.out.println("Final Price:" + f[i].calculatePrice(3));
            } else{
                System.out.println("Final Price:"+f[i].calculatePrice(2));
            }
            System.out.println();
        }
    }
}
