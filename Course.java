public class Course {
    private String course;
    private String subject;
    private String teacher;
    int roomNum;
    public Course(String course, String subject, String teacher, int roomNum){
        this.course = course;
        this.subject = subject;
        this.teacher = teacher;
        this.roomNum = roomNum;

    }

    public String getCourse(){
        return course;
    }

    public String getSubject(){
        return subject;
    }

    public String getTeacher(){
        return teacher;
    }

    public String toString(){
        return course + "|" + subject + "|" + teacher + "|" + roomNum;
    }

    

}
