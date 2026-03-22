package school.driver;
import java.util.List;
import java.util.Scanner;
import school.entity.Student;
import school.service.StudentService;
public class StudentDriver
{
	public static void main(String[] args)
	{
		StudentService service = new StudentService();
		Scanner sc = new Scanner(System.in);
		System.out.println("WELCOME TO TECHNO SCHOOL");
		boolean flag = true;
		while(flag)
		{
			System.out.println("Enter 1 to save student data");
		    System.out.println("Enter 2 to update student data");
		    System.out.println("Enter 3 to fetch student data");
		    System.out.println("Enter 4 to delete student data");
		    System.out.println("Enter 5 to close Application");
		    System.out.println("Enter your choice");
		    int choice = sc.nextInt();
		    switch(choice)
		    {
		      case 1:
			  //call save
		    	System.out.println("Enter your Id");
			    int id = sc.nextInt();
			    System.out.println("Enter your Name");
			    String name = sc.next();
			    System.out.println("Enter your Age");
			    int age = sc.nextInt();
			    Student student = new Student();
			    student.setId(id);
			    student.setName(name);
			    student.setAge(age);
			    int save = service.save(student);
			    if(save != 0)
			    {
			    	System.out.println("Data Saved!!!");
			    }
			    break;
			  case 2:
				  //call update
				  System.out.println("Enter your Id to be updated");
				  int idu = sc.nextInt();
				  System.out.println("Enter your Name to be updated");
				  String nameu = sc.next();
				  System.out.println("Enter your Age to be updated");
				  int ageu = sc.nextInt();
				  Student stu = new Student();
				  stu.setId(idu);
				  stu.setName(nameu);
				  stu.setAge(ageu);
				  int update = service.update(stu);
				  if(update != 0)
				  {
					  System.out.println("Data Updated!!!");
				  }
				  break;
			  case 3:
				  //call fetch
				  List<Student> sts = service.getAll();
				  if(sts != null)
				  {
					  for(Student stud : sts)
					  {
						  System.out.println(stud);  
					  }
				  }
				  else
				  {
					  System.out.println("Data not found");	  
				  }
				  break;
			  case 4:
				  //call delete
					System.out.println("Enter the Id to be deleted");
					int idd = sc.nextInt();
					int delete = service.delete(idd);
					if(delete != 0)
					{
						System.out.println("Data Deleted!!");
					}
					else
					{
						System.out.println("ID INVALID!!");
					}
					break;
			  case 5:
		            //close connection
	            	 boolean closed = service.exit();
	            	    if(closed) {
	            	        System.out.println("Connection Closed Successfully!");
	            	    } 
	            	    else {
	            	        System.out.println("Connection failed!!");
	            	    }
	            	flag = false;
	            	break;
	         default:
				 System.out.println("Invalid Input");
		     }
		 }
	}
}
