package Part2.Abstract.Problem11;

public class Main {
    public static void main(String[]args){
        LibraryItem[] l = new LibraryItem[3];
        l[0] = new Book("Java Programming Book", 111, 800, 10);
        l[1] = new Magazine("Tech Magazine", 222, 200, 5);
        l[2] = new DVD("Java Tutorial DVD", 333, 500, 15);
        System.out.println("---Library Management System---");
        for (int i=0; i<l.length; i++){
            l[i].displayDetails();
            l[i].displayItemType();
            if(i==0){
                System.out.println("Late Fines: "+l[i].calculateLateFine(3));
            } else if(i == 1){
                System.out.println("Late Fines: "+l[i].calculateLateFine(4));
            } else {
                System.out.println("Late Fines: "+l[i].calculateLateFine(2));
            }
            System.out.println();
        }
    }
}
