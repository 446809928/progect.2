import java.util.*;

abstract class Student {
    String name; int id; double marks;
    Student(String n, int i, double m){name=n;id=i;marks=m;}
    abstract boolean pass();
    public String toString(){return name+" ("+id+") "+marks;}
}

class UG extends Student {
    UG(String n,int i,double m){super(n,i,m);}
    boolean pass(){return marks>=60;}
}

class G extends Student {
    G(String n,int i,double m){super(n,i,m);}
    boolean pass(){return marks>=80;}
}

interface Manage {
    void add(Student s);
    void show();
    void edit(int id,double m);
}

class Sys implements Manage {
    ArrayList<Student> list=new ArrayList<>();
    public void add(Student s){list.add(s);}
    public void show(){
        if(list.isEmpty()) System.out.println("No data");
        for(Student s:list)
            System.out.println(s+" | Passed: "+(s.pass()?"✅":"❌"));
    }
    public void edit(int id,double m){
        for(Student s:list) if(s.id==id){s.marks=m;System.out.println("Updated!");return;}
        System.out.println("Not found");
    }
}

public class Main {
    public static void main(String[] a){
        Scanner sc=new Scanner(System.in);
        Sys sys=new Sys();
        while(true){
            System.out.println("\n1.Add 2.Show 3.Edit 4.Exit");
            int c=sc.nextInt();
            if(c==1){
                System.out.print("Name: ");String n=sc.next();
                System.out.print("ID: ");int i=sc.nextInt();
                System.out.print("Marks: ");double m=sc.nextDouble();
                System.out.print("G/U: ");char t=sc.next().toUpperCase().charAt(0);
                sys.add(t=='G'?new G(n,i,m):new UG(n,i,m));
            }else if(c==2) sys.show();
            else if(c==3){
                System.out.print("ID: ");int i=sc.nextInt();
                System.out.print("New Marks: ");double m=sc.nextDouble();
                sys.edit(i,m);
            }else break;
        }
    }
}