import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[]months={"JAN","FEB","MAR"};
        String [][]Distance={{"KM128","KM135","139km"},{"55km","129km","175km"},{"129km","130km","185km"},{"195km","155km","221km"}};
        String []Cities={"JHB","DBN","CTN","PE"};
         int j=0;

        System.out.println("***************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("***************************************");

        System.out.printf("%-15s%-14s%-19s%n","JAN","FEB","MAR");
        for(int i=0;i<Distance.length;i++){
            for(j=0;j<Cities.length;j++)
                System.out.printf("%-15s%-18s%-15s%n"+Cities[i],Distance[i][0],Distance[i][1],Distance[i][2]);

        }
        System.out.println("****************************************");
        System.out.println("SPEEDDING FINES STATISTICS");
        System.out.println("****************************************");
        int total;





    }
}