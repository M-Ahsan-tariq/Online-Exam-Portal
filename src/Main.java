import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
abstract class User{
    private String name;
    private String ID;
    abstract void login();
    void User(String name,String ID){
        this.name= name;
        this.ID = ID;
    }
    String getName(){return name;}
    String getID(){return ID;}
}
class Student_User extends User{
    @Override
    void login(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Username: ");
        String n = input.nextLine();
        System.out.print("Enter your Student ID: ");
        String id = input.nextLine();
        User(n,id);
    }
}
class Teacher_User extends User{
    private String Password = "1234";
    String getPassword(){return Password;}
    @Override
    void login(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Username: ");
        String n = input.nextLine();
        System.out.print("Enter your ID: ");
        String id = input.nextLine();
        User(n,id);
    }
}
class Questions {
    Scanner input = new Scanner(System.in);
    private String[] ans_mcq = {"C","B","C","C","B"};
    String[] getAns_mcq(){return ans_mcq;}
    int mcq_score=0;

    private String[] ans_TF = {"F", "T", "F", "T", "F"};
    String[] getAns_TF(){return ans_TF;}
    int T_F_score=0;

    private String[] ans_f_b = {"new", "encapsulation", "nextline", "extends", "array"};
    String[] getAns_f_b(){return ans_f_b;}
    int F_B_score=0;

    void mcq() {
        mcq_score =0;
        try {
            File mq = new File("MCQ.txt");
            Scanner reader = new Scanner(mq);
            int linecount=1;
            int x = 0;
            while (reader.hasNextLine()) {
                String Line = reader.nextLine();
                System.out.println(Line);
                if(linecount == 5) {
                    System.out.print("Answer: ");
                    String ans = input.nextLine().toUpperCase();
                    if(ans.equals(getAns_mcq()[x])) {
                        mcq_score+=10;
                        x++;
                    }
                    linecount = 0;
              }
             linecount++;
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("MCQs File not found");
        }
    }
    void fill_b() {
        F_B_score=0;
          try{
              File f = new File("F_B.txt");
              Scanner file = new Scanner(f);
              int x = 0;
              while(file.hasNextLine()){
                  String line = file.nextLine();
                  System.out.println(line);
                  System.out.print("Answer: ");
                  String ans = input.nextLine();
                  if (ans.equalsIgnoreCase(getAns_f_b()[x])){
                      F_B_score+=10;
                  }
                  x++;
              }
          }catch (FileNotFoundException e){
              System.out.println("'F_B.txt' file not found!");
          }
    }
    void true_false() {
        T_F_score=0;
        try {
            File f = new File("T_F.txt");
            Scanner file = new Scanner(f);
            int x = 0;
            while (file.hasNextLine()) {
                String line = file.nextLine();
                System.out.println(line);
                System.out.print("Answer: ");
                String ans = input.nextLine().toUpperCase();
                if (ans.equals(getAns_TF()[x])) {
                    T_F_score+=10;
                }
                x++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("'T_F.txt' file not found!");
        }
    }
}
class Result{
    String name;
    String ID;
    int score;
    String Examtype;
    Result(String name,String ID,int score,String Examtype){
        this.name = name;this.ID=ID;this.Examtype=Examtype;this.score=score;
    }
}
class Main{
    public static void main(String[] args) {
        User s = new Student_User();
        Teacher_User t = new Teacher_User();
        Questions q = new Questions();
        String Examtype = "";
        int score =0;
        List<Result> Students = new ArrayList<>();
        while (true) {
            Scanner input = new Scanner(System.in);
            System.out.println("===========================================");
            System.out.println("          EXAM-SYSTEM-PORTAL               ");
            System.out.println("===========================================");
            System.out.print("1.Teacher\n2.Student\n3.Exit\nEnter: ");
            String ch = input.nextLine();
            if (ch.equals("1")) {                     // Teacher
                System.out.println("\n==Teacher Portal==");
                t.login();
                while(true){
                System.out.print("Enter your Password: ");
                String pass = input.nextLine();
              if (pass.equals(t.getPassword())){
                System.out.println("\nWelcome Back," + t.getName());
                System.out.print("1.Update Exam\n2.View Result status\n3.Logout\nEnter your choice: ");
                String cho = input.nextLine();
                switch (cho) {
                    case "1":
                        System.out.println("\n==Update Exam==");
                        System.out.print("1)MCQs\n2)Fill in the Blanks\n3)True False\nEnter your choice: ");
                        String choi = input.nextLine();
                        switch (choi) {
                            case "1": Examtype = "MCQ";System.out.println("Exam uploaded..");break;
                            case "2": Examtype = "F/B";System.out.println("Exam uploaded..");break;
                            case "3": Examtype = "T/F";System.out.println("Exam uploaded..");break;
                        }
                        break;
                    case "2":
                        System.out.println("===RESULT STATUS===");
                        System.out.println("   USERNAME         ||         ID          ||       EXAM-TYPE       ||        OBTAINED-MARKS        ||        TOTAL-MARKS ");
                        for(Result a : Students){
                            System.out.printf("%-"+20+"s %-"+29+"s %-"+24+"s %-"+31+"s 50\n",a.name,a.ID,a.Examtype,a.score);
                        }
                        break;
                    case "3": break;
                }
                break;
              }else{System.out.println("Incorrect Password!!");}}
            } else if (ch.equals("2")) {                  // Student
                    System.out.println("==Student Protal==");
                    System.out.println("1. Login\n2. Result");
                    String choice = input.nextLine();
                    switch (choice){
                        case "1":
                            System.out.println("Please double check your ID and name!");
                            s.login();
                            System.out.println("\n==EXAM STARTS==");
                        if (Examtype.equals("MCQ")) {
                                q.mcq();
                                score = (int)q.mcq_score;
                            } else if (Examtype.equals("F/B")) {
                                q.fill_b();
                                score = (int)q.F_B_score;
                            } else if (Examtype.equals("T/F")) {
                                q.true_false();
                                score =(int)q.T_F_score;
                            } else {
                                System.out.println("The Exam is not Uploaded! Please Wait..");
                            }
                            break;
                        case "2":
                            if (Examtype.equals("MCQ")){System.out.println("Result:-"+q.mcq_score+"out of 50");}
                            else if (Examtype.equals("F/B")) {System.out.println("Result:-"+q.F_B_score+"out of 50");}
                            else if (Examtype.equals("T/F")) {System.out.println("Result:-"+q.T_F_score+"out of 50");}
                            break;
                    }
                Result r = new Result(s.getName(),s.getID(),score,Examtype);
                Students.add(r);
                }
        }
    }
}