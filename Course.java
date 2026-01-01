public abstract class Course implements CourseInterface {
    private int courseId;
    private int fee;
    private StudentInterface student;

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }


    public void enroll()
    {
        this.fee=this.student.getDuration()*1000;
        System.out.println("student1 fee:");

    }

    public StudentInterface getStudent() {
        return student;
    }

    public void setStudent(StudentInterface student) {
        this.student = student;

    }
}
