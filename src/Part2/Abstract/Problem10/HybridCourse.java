package Part2.Abstract.Problem10;

class HybridCourse extends Course{
    double platformFee;
    double labFee;
    public HybridCourse(String courseName, int courseId, double courseFee, double platformFee, double labFee){
        super(courseName, courseId, courseFee);
        this.platformFee=platformFee;
        this.labFee=labFee;
    }
    @Override
    double calculateFinalFee(){
        return courseFee+platformFee+labFee;
    }
    @Override
    void displayCourseType(){
        System.out.println("Course type: Hybrid Course");
    }
}
