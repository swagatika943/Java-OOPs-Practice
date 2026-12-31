package Part2.Abstract.Problem10;

abstract class Course {
    String courseName;
    int courseId;
    double courseFee;
    public Course(String courseName, int courseId, double courseFee){
        this.courseName=courseName;
        this.courseId=courseId;
        this.courseFee=courseFee;
    }
    abstract double calculateFinalFee();
    abstract void displayCourseType();

    void displayDetails() {
        System.out.println("CourseName: "+courseName);
        System.out.println("CourseId: "+courseId);
        System.out.println("CourseFee: "+courseFee);
    }
}
