public interface StudentInterface  {

    public int getDuration();
    public void setDuration(int duration);
    public String getCourseType();
    public void setCourseType(String courseType);
    public CourseInterface getOnlineclass();
    public void setOnlineclass(CourseInterface onlineclass);
    public CourseInterface getOfflineclass();
    public void setOfflineclass(CourseInterface offlineclass);
}
