class student
{
  static int count=0;
  student()
   {
     count++;
   }
 static void show()
  {
   System.out.println("object count:"+count);
  }
 public static void main(String[] args)
  {
    student s1=new student();
    student s2=new student();
    student.show();
  }
}