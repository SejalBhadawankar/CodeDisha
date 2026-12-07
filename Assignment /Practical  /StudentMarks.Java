public class StudentMarks{
public static void main(String[]args){
int subject1= 80;
int subject2=75;
int subject3=85;
int subject4=90;
int subject5=70;
int total=subject1 + subject2 + subject3 + subject4 + subject5;
double percentage=(total/500.0)*100;
double average=total/5.0;
System.out.println("Total Marks:"+total);
System.out.println("Percentage:"+percentage+"%");
System.out.println("Average Marks:"+average);
}
}
