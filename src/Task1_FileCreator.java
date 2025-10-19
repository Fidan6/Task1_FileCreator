import java.io.File;
import java.io.IOException;
import java.util.Scanner;



public class Task1_FileCreator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Faylin adini qeyd edin:");
        String filename=sc.nextLine();

        //file obytekti yaradilir
        File file=new File(filename);

        try {
            if (file.exists()) {
                System.out.println("fayl artiq movcuddur");
                System.out.println("Faylin olcusu:" + file.length() + "bayt");
            } else {
                boolean created = file.createNewFile();


                if (created) {
                    System.out.println("Fayl ugurla yaradildi:" + file.getName());
                } else {
                    System.out.println("Fayl yaradilarken xeta yarandi");

                }
            }
        }catch (IOException e) {
            System.out.println("Xeta bas verdi:" + e.getMessage());
        }
    }
}