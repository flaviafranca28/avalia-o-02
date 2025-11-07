import java.util.Scanner;
public class avaliacao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Entrada das 8 notas
        System.out.print("Digite a 1ªnota:");
        double n1 = sc.nextDouble();
        System.out.print("Digite a 2ªnota:");
        double n2 = sc.nextDouble();
        System.out.print("Digite a 3ªnota:");
        double n3 = sc.nextDouble();
        System.out.print("Digite a 4ªnota:");
        double n4 = sc.nextDouble();
        System.out.print("Digite a 5ªnota:");
        double n5 = sc.nextDouble();
        System.out.print("Digite a 6ªnota:");
        double n6 = sc.nextDouble();
        System.out.print("Digite a 7ªnota:");
        double n7 = sc.nextDouble();
        System.out.print("Digite a 8ªnota:");
        double n8 = sc.nextDouble();
        //Médias bimestrais

        double b1 = (n1 + n2) / 2;
        double b2 = (n3 + n4) / 2;
        double b3 = (n5 + n6) / 2;
        double b4 = (n7 + n8) / 2;

        //Médias semestrais
        double semestre1 = (b1 + b2) / 2;
        double semestre2 = (b3 = b4) / 2;
        //Média final
        double mediaFinal = (semestre1 + semestre2) / 2;
        //Resultados
        System.out.println("\n1°Bimestre:" + b1);
        System.out.println("2ºBimestre:" + b2);
        System.out.println("1°Semestre:" + semestre1);
        System.out.println("-------------------");
        System.out.println("3°Bimestre:" + b3);
        System.out.println("4°Bimestre:" + b4);
        System.out.println("2°Semestre" + semestre2);
        System.out.println("-------------------");
        System.out.println("Média Final:" + mediaFinal);
        sc.close();
    }
}
