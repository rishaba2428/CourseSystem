

import java.util.Scanner;

public class Main
{
    public static void main(String[]args)
    {
        StudentInterface student1=new Student(10,"online" );
        StudentInterface student2=new Student();

     Scanner scanner=new Scanner(System.in);
     System.out.println("enter the student duration");
     int inputDuration=scanner.nextInt();
     scanner.nextLine();
     System.out.println("enter the course Type");
    String inputCourseType=scanner.nextLine();

    student2.setDuration(inputDuration);
    student2.setCourseType(inputCourseType);

    if(student1.getCourseType().equals("online")) {
        CourseInterface online = new OnlineClass(334, 1000);
        online.setStudent(student1);
        student1.setOnlineclass(online);
        System.out.println("course Id:");
        System.out.println(student1.getOnlineclass().getCourseId());
        online.enroll();
        System.out.println(student1.getOnlineclass().getFee());
    }
    else
    {
        CourseInterface offline = new OfflineClass(45,1000);
        offline.setStudent(student1);
        student1.setOfflineclass(offline);
        System.out.println("course Id:");
        System.out.println(student1.getOfflineclass().getCourseId());
        offline.enroll();
        System.out.println(student1.getOfflineclass().getFee());

    }

    System.out.println("------------------");

        if(student2.getCourseType().equals("offline")) {

            CourseInterface offline = new OfflineClass(45,1000);
            offline.setStudent(student2);
            student2.setOfflineclass(offline);
            System.out.println("course Id:");
            System.out.println(student2.getOfflineclass().getCourseId());
            offline.enroll();
            System.out.println(student2.getOfflineclass().getFee());

        }
        else
        {
            CourseInterface online = new OnlineClass(34, 1000);
            online.setStudent(student2);
            student2.setOnlineclass(online);
            System.out.println("course Id:");
            System.out.println(student2.getOnlineclass().getCourseId());
            online.enroll();
            System.out.println(student2.getOnlineclass().getFee());

        }


    }
}