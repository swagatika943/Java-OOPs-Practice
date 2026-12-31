package Part2.Abstract.Problem10;

class OnlineCourse extends Course {
    double platformFee;
    public OnlineCourse(String courseName, int courseId, double courseFee, double platformFee){
        super(courseName, courseId, courseFee);
        this.platformFee=platformFee;
    }
    @Override
    double calculateFinalFee(){
        return courseFee+platformFee;
    }
    @Override
    void displayCourseType(){
        System.out.println("Course type: Online Course");
    }
}
