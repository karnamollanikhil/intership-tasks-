import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        while(true){

            System.out.println("\n1.Add Task");
            System.out.println("2.View Tasks");
            System.out.println("3.Update Task");
            System.out.println("4.Delete Task");
            System.out.println("5.Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.print("Enter Task: ");
                    tasks.add(sc.nextLine());
                    break;

                case 2:

                    if(tasks.isEmpty()){
                        System.out.println("No Tasks.");
                    }else{

                        for(int i=0;i<tasks.size();i++){
                            System.out.println((i+1)+". "+tasks.get(i));
                        }
                    }
                    break;

                case 3:

                    System.out.print("Task Number: ");
                    int u=sc.nextInt();
                    sc.nextLine();

                    if(u<=tasks.size()){

                        System.out.print("New Task: ");
                        tasks.set(u-1,sc.nextLine());

                    }else{
                        System.out.println("Invalid");
                    }

                    break;

                case 4:

                    System.out.print("Task Number: ");
                    int d=sc.nextInt();

                    if(d<=tasks.size()){
                        tasks.remove(d-1);
                    }else{
                        System.out.println("Invalid");
                    }

                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

}