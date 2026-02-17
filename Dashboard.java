import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class Dashboard {
    public static  void main(String[] args){



        /* int ticketToProcess=3;
        for(int curruntfTicket=1;curruntfTicket<=ticketToProcess;++curruntfTicket){
            System.out.println("hi");

        }










      Scanner x= new Scanner(System.in);
        int noOfTicket=3;
        int curruntfTicket=1;

        while(curruntfTicket<=noOfTicket)
        {
        //input tickit number
        System.out.println("please Enter your ticket number to check status: ");
        String ticketNumber =  x.nextLine();


        // procec
        String dummyStatus="pending";

        //output2
        //System.out.println("the complain status of ticket number: "+ticketNumber+" is "+dummyStatus);

        System.out.printf("the complain status of ticket number %s is :%s\n",ticketNumber,dummyStatus);
        curruntfTicket++;

        }
        System.out.println("--------------------");
        System.out.println("------end loop-------");
        System.out.println("--------------------");

        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");
        System.out.println("*****");


        System.out.println("=".repeat(50));

        System.out.println("#");
        System.out.println("##");
        System.out.println("###");
        System.out.println("####");
        System.out.println("#####");



        System.out.println("********************");
        System.out.println("*                  *");
        System.out.println("*  \"Keep Learning\" *");
        System.out.println("*                  *");
        System.out.println("********************");




                System.out.println("Section 1: Introduction");
                System.out.println("--------------------");

                System.out.println("Section 2: Methods");
                System.out.println("--------------------");

                System.out.println("Section 3: Conclusion");
                System.out.println("--------------------");


        System.out.println("He said, \"Practice makes perfect!\"");
        System.out.println("Path:C:\\Users\\Codeline\\IdeaProjects");
        System.out.println("*****");
        System.out.println("*\t*");
        System.out.println("*\t*");
        System.out.println("*****");

        System.out.println("Teacher: \"What is your name?\" \n Student: \"My name is Alex.\" \n Teacher: \"Welcome, Alex!\"");


        System.out.println("===========================");
        System.out.println("Mon\tTue\tWed\tThu\tFri\tSat\tSun");
        System.out.println("===========================");

        System.out.println("    *");
        System.out.println("   ***");
        System.out.println("  *****");
        System.out.println(" *******");
        System.out.println("*********");
        System.out.println("1\t2");
        System.out.println("1\t2\t3");
        System.out.println("1\t2\t3\t4");
        System.out.println("1\t2\t3\t4\t5");
        System.out.println("1\t2\t3\t4\t5\t6")

        System.out.println("Name \t Age \t Grade");
        System.out.println("John \t 20	\t A");
        System.out.println("Sarah \t 22 \t B");
        System.out.println("The article states: \"The programmer said, \"Code is poetry,\" and smiled.\"");
        System.out.println("*========================================\n" +
                "\tSTORE RECEIPT\n" +
                "========================================\n" +
                "Item\t\tPrice\n" +
                "----------------------------------------\n" +
                "Apple\t\t$1.50\n" +
                "Banana\t\t$0.75\n" +
                "Orange\t\t$2.00\n" +
                "----------------------------------------\n" +
                "Total:\t\t$4.25\n" +
                "========================================");
        System.out.println("C:\\Users\\Codeline\\IdeaProjects\\CustomerComplainMgmt");
        System.out.println("Welcome to Java Programming\n Learn, Practice, Succeed\n Happy Coding!");




       System.out.println("Root\\\n \tDocuments\\\n\t\tresume.pdf\n\t\tletter.doc\n\tPhotos\\\n\t\tvacation.jpg");
        System.out.println("    *\n" + "   **\n" + "  ***\n" + " ****\n" +"*****");

        System.out.println("========================================");
        System.out.println("\tMULTIPLICATION TABLE");
        System.out.println("========================================");
        System.out.println("1\t2\t3\t4\t5\t6\t7\t8\t9\t10");
        System.out.println("----------------------------------------");*/


        Scanner inputBuff= new Scanner(System.in);
        ArrayList<String> customerFeedbacks= new ArrayList<>();
        int currentFeedbackCount=0;
        boolean mainRunning=true;

//        for (int currentFeedbackIndex=0;currentFeedbackIndex<customerFeedbacks.length;currentFeedbackIndex++)
//        {
//            customerFeedbacks[currentFeedbackIndex]="";
//        }

        while (mainRunning)
        {
            System.out.print("enter [1] for feedback & [2] for dashboard & [3] shutdown:");
            int userChoice=Integer.parseInt(inputBuff.nextLine());

            if(userChoice==1)
            {
                System.out.print("please enter your comment: ");
                customerFeedbacks.add(inputBuff.nextLine());
            } else if (userChoice==2) {
                System.out.println("I have selectd \"2\"");
                System.out.print("please Enter your pin:");
                int adminPin =Integer.parseInt(inputBuff.nextLine());

                if(adminPin==242)
                {

                    for(String currentFeedback:customerFeedbacks )
                    {
                        System.out.printf("the feed back is: \"%s%n\" ",currentFeedback);

                    }


                }
                else
                {
                    System.out.println("Admin Pin Not correct");
                }
            } else if (userChoice==3) {
                System.out.println("i have selected 3");
                mainRunning= false;

            }
            else {
                System.out.println("wrong!!");
            }
        }






        }




    }

