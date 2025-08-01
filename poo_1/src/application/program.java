package application;
import entities.Trianglo;
import java.util.Scanner;

public class program {


    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double p;

        Trianglo x,y;
        x= new Trianglo();
        y= new Trianglo();

        System.out.println("entre com o valores do triangulo A>");
        x.a= sc.nextDouble();
        x.b= sc.nextDouble();
        x.c= sc.nextDouble();

        System.out.println("entre com os valores de triangulo y");
        y.a=sc.nextDouble();
        y.b=sc.nextDouble();
        y.c=sc.nextDouble();
        
   
        double areaX= x.area();

        double areaY= y.area();
    

        System.out.println("Area do triangulo X é"+ areaX);
        System.out.println("Area do triangulo Y é"+ areaY);

        if(areaX> areaY){
            System.out.println("triangulo x é maior");
        }
        else{
            System.out.println("triangulo y é maior");
        }



        sc.close();
    }
}

