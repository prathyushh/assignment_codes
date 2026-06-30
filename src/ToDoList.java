import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Task{
    String taskTitle;
    String taskDescription;
    LocalDate dueDate;
    String categoryName;
    String taskStatus="Not Started";
    Task(String taskTitle,String taskDescription,LocalDate dueDate,String categoryName){
        this.taskTitle=taskTitle;
        this.taskDescription=taskDescription;
        this.dueDate=dueDate;
        this.categoryName=categoryName;  
    }
    public void setTaskStatus(int n){
        if(n==1){
            this.taskStatus="Completed";
        }
        else if(n==2){
            this.taskStatus="In Progress";
        }
        else{
            this.taskStatus="Not Started";
        }
    }
}

public class ToDoList {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        ArrayList<String> category = new ArrayList<>();
        boolean var = true; 
        while(var){
            System.out.println("1.Add Category\n2.View Category\n3.Add Task\n4.View Tasks\n"
                            + "5.Update Task Status\n6.Overall Progress\n7.Task Filter\n"
                            + "8.Task Sort\n9.Exit\n\n\n");
            System.out.print("Enter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            int i=1;
            switch(choice){
                case 1:
                      System.out.print("Enter Category name:");
                      String catName=sc.nextLine();
                      category.add(catName);
                      System.out.println("Category added successfully\n\n");
                      break;

                case 2: 
                      System.out.println("Categories:");
                      i=1;
                      for(String cat : category){
                        System.out.println(i+"."+cat);
                        i++;
                      }
                      System.out.println("\n\n");
                      break;
                      

                case 3: 
                      System.out.print("Enter task title:");
                      String taskTitle = sc.nextLine();
                      System.out.print("Enter task description:");
                      String taskDescription = sc.nextLine();
                      System.out.print("Enter due date(yyyy-mm-dd):");
                      LocalDate dueDate = LocalDate.parse(sc.nextLine());
                      System.out.println("Categories:");
                      i=1;
                      for(String cat : category){
                        System.out.println(i+"."+cat);
                        i++;
                      }
                      System.out.print("Select a Category:");
                      int catId = sc.nextInt();
                      String categoryName = category.get(catId-1);
                      tasks.add(new Task(taskTitle,taskDescription,dueDate,categoryName));
                      System.out.println("Task added successfully\n\n");
                      break;

                case 4:
                      System.out.println("Tasks:");
                      i=1;
                      for(Task tas : tasks){
                        System.out.println(i+"."+tas.taskTitle+"\t"+tas.taskDescription+"\t"
                                     +tas.dueDate+"\t"+tas.categoryName+"\t"+tas.taskStatus);
                       i++;
                      }
                      System.out.println("\n\n");
                      break; 
                case 5:
                      System.out.println("Tasks:");
                      i=1;
                      for(Task tas : tasks){
                        System.out.println(i+"."+tas.taskTitle);
                        i++;
                      }
                      System.out.print("Select the task to update status:");
                      int statusSelect = sc.nextInt();
                      System.out.print("1.Completed\n2.In Progress\n3.Not Started\n");
                      System.out.print("Enter the status number:");
                      int statusId = sc.nextInt();
                      tasks.get(statusSelect-1).setTaskStatus(statusId);
                      System.out.println("Status saved successfully\n\n");
                      break;
                case 6:
                      int completed=0,inProgress=0,notStarted=0;
                      for(Task task : tasks){
                       if(task.taskStatus.equals("Completed")){
                          completed++;}
                       else if(task.taskStatus.equals("In Progress")){
                          inProgress++;}
                       else if(task.taskStatus.equals("Not Started")){
                          notStarted++;}
                
                      }
                      System.out.println("Completed:"+completed);
                      System.out.println("In Progress:"+inProgress);
                      System.out.println("Not Started:"+notStarted);
                      System.out.println("\n\n");
                      break;
                case 7:
                      System.out.println("Filter based on:\n1.Category\n2.Status");
                      System.out.print("Enter the filter type:");
                      int filterType = sc.nextInt();
                      if(filterType==1){
                         System.out.println("Filter by Category:");
                         System.out.println("Categories:");
                         i=1;
                         for(String cat : category){
                           System.out.println(i+"."+cat);
                           i++;
                         }
                      System.out.print("Select the category:");
                      int categoryId=sc.nextInt();
                      System.out.println("Task Title\tDue Date\tStatus");
                      i=1;
                      for(Task tas : tasks){
                        if(tas.categoryName.equals(category.get(categoryId-1))){
                           System.out.println(i+"."+tas.taskTitle+"\t"+tas.dueDate+"\t"+tas.taskStatus);
                           i++;
                        }
                      }
                      }
                      else if(filterType==2){
                        System.out.println("Filter by Status:");
                        System.out.println("Status:");
                        String[] statusarray = {"Completed","In Progress","Not Started"};
                        System.out.println("1.Completed\n2.In Progress\n3.Not Started");
                        System.out.print("Select the status:");
                        int statId=sc.nextInt();
                        System.out.println("Task Title\tDue Date\tStatus");
                        i=1;
                        for(Task tas : tasks){
                           if(tas.taskStatus.equals(statusarray[statId-1])){
                              System.out.println(i+"."+tas.taskTitle+"\t"+tas.dueDate+"\t"+tas.taskStatus);
                              i++; 
                           }
                        }
                       }
                       System.out.println("\n\n");
                       break;
                case 8:
                       Comparator<Task> byCategory = (s1,s2)->s1.categoryName.compareTo(s2.categoryName);
                       Comparator<Task> bydueDate = (s1,s2)->s1.dueDate.compareTo(s2.dueDate);
                       Comparator<Task> byStatus = (s1,s2)->s1.taskStatus.compareTo(s2.taskStatus);
                       System.out.println("1.Sort by Category\n2.Sort by Duedate\n3.Sort by Status\nEnter your choice:");
                       int sortId = sc.nextInt();
                       if(sortId==1){
                         Collections.sort(tasks,byCategory);
                        }
                       else if(sortId==2){
                         Collections.sort(tasks,bydueDate);
                        }
                       else if(sortId==3){
                         Collections.sort(tasks,byStatus);
                        }
                
                       System.out.println("Task Title\tDue Date\tStatus");
                       i=1;
                       for(Task tas : tasks){
                        System.out.println(i+"."+tas.taskTitle+"\t"+tas.dueDate+"\t"+tas.taskStatus);
                        i++;
                       }
                       System.out.println("\n\n");
                       break; 
                case 9: 
                      var=false;
                      break;
                default : 
                      System.out.println("Error");
                      var=false;     
            }
        }
        sc.close();
    }
}
