package Part2.Abstract.Problem10;

public class Main {
    public static void main(String[]args){
        Course[] c = new Course[3];
        c[0] = new OnlineCourse("Java Full Stack", 101, 15000, 500);
        c[1] = new OfflineCourse("Web Development", 102, 12000, 1000);
        c[2] = new HybridCourse("Software Testing", 103, 18000, 500, 1000);
        System.out.println("----Online Course Management System----");
        for (int i=0; i<c.length; i++){
            c[i].displayDetails();
            c[i].displayCourseType();
            System.out.println("Final fee: "+c[i].calculateFinalFee());
            System.out.println();
        }
    }
}
