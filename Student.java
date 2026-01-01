public  class Student implements StudentInterface {
    private int duration;
    private String courseType;
    private CourseInterface onlineclass;
    private CourseInterface offlineclass;




    public Student(int duration,String courseType)
    {
        this.duration=duration;
        this.courseType=courseType;
    }
    public Student()
    {

    }



    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }


    public CourseInterface getOnlineclass() {
        return onlineclass;
    }

    public void setOnlineclass(CourseInterface onlineclass) {
        this.onlineclass = onlineclass;
    }

    public CourseInterface getOfflineclass() {
        return offlineclass;
    }

    public void setOfflineclass(CourseInterface offlineclass) {
        this.offlineclass = offlineclass;
    }
}
