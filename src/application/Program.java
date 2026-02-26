package application;

import model.entities.LegalPerson;
import model.entities.NaturalPerson;
import model.entities.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Person> list = new ArrayList<>();

        System.out.print("Enter the number of tax payers: ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++){
            System.out.println("Tax payer #"+i+" data:");
            System.out.print("Individual or company (i/c)? ");
            char ch = sc.next().charAt(0);
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Annual income: ");
            double annualIncome = sc.nextDouble();
            if (ch == 'i'){
                System.out.print("Health expenditures: ");
                double healthExpenditures = sc.nextDouble();

                list.add(new NaturalPerson(name, annualIncome, healthExpenditures));
            } else{
                System.out.print("Number employees: ");
                int numberEmployees = sc.nextInt();

                list.add(new LegalPerson(name, annualIncome, numberEmployees));
            }
        }
        System.out.println();
        System.out.println("TAXES PAID: ");
        for (Person person : list){
            System.out.println(person.getName()+": $"+person.tax());
        }
        System.out.println();
        double sum = 0;
        for (Person person : list){
            sum += person.tax();
        }
        System.out.println("TOTAL TAXES: $"+sum);
    }
}
