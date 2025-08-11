import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String>names= new ArrayList<>();

        //Add Names
        names.add("Lux");
        names.add("Anex");
        names.add("Sma");
        names.add("Nanka");
        names.add("Anitha");
        names.add("Ruth");
        names.add("Matt");

        //Replace Sma and Anitha by Hope and Miradi
        names.set(2,"Hope");
        names.set(4, "Miradi");

        //Remove Lux and Matt
        names.remove("Lux");
        names.remove( "Matt");

        System.out.print(""+names);



        }
    }

