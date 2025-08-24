import Entities.ImportedProduct;
import Entities.Product;
import Entities.UsedProduct;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> list = new ArrayList<>();

        System.out.print("Enter the number of products : ");
        int n = sc.nextInt();


        for(int i = 0; i<n; i++){

            System.out.println("Product # " + (i+1) + " data: ");
            System.out.print("Common,used or imported ? (c/u/i): ");
            char answer = sc.next().charAt(0);
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Price : ");
            double price = sc.nextDouble();

            if(answer == 'i'){
                System.out.print("Customs fee: ");
                double customsFee = sc.nextDouble();
                list.add(new ImportedProduct(name,price,customsFee));

            } else if(answer == 'u'){
                System.out.print("Manufacture date (DD/MM/YYYY): ");
                LocalDate manufactureDate = LocalDate.parse(sc.next(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                list.add(new UsedProduct(name,price,manufactureDate));
            }

            else{
                list.add(new Product(name,price));
            }

        }

    for(Product product : list){
        System.out.println(product.priceTag());
    }

    sc.close();

    }
}