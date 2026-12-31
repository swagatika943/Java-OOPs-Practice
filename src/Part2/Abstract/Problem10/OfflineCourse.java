package Part2.Abstract.Problem10;

class OfflineCourse extends Course{
    double labFee;
    public OfflineCourse(String courseName, int courseId, double courseFee, double labFee){
        super(courseName, courseId, courseFee);
        this.labFee=labFee;
    }
    @Override
    double calculateFinalFee(){
        return courseFee+labFee;
    }
    @Override
    void displayCourseType(){
        System.out.println("Course type: Offline Course");
    }
}
