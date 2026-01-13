import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> library = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Kitob qo‘shish");
            System.out.println("2. Hammasini ko‘rish");
            System.out.println("3. Kitobni olish (borrow)");
            System.out.println("4. Kitobni qaytarish (return)");
            System.out.println("5. Chiqish");
            System.out.print("Tanlovingiz: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Enterni tozalash

            if(choice == 1) {
                System.out.print("Kitob nomi: ");
                String title = sc.nextLine();
                System.out.print("Muallif: ");
                String author = sc.nextLine();
                library.add(new Book(title, author));
                System.out.println("Kitob qo‘shildi ✅");

            } else if(choice == 2) {
                if(library.isEmpty()) {
                    System.out.println("Hech qanday kitob yo‘q.");
                } else {
                    System.out.println("\n--- Kutubxona ---");
                    for(int i = 0; i < library.size(); i++) {
                        System.out.println((i+1) + ". " + library.get(i));
                    }
                }

            } else if(choice == 3) {
                System.out.print("Olish uchun kitob raqami: ");
                int index = sc.nextInt() - 1;
                if(index >= 0 && index < library.size()) {
                    Book b = library.get(index);
                    if(b.isAvailable()) {
                        b.borrowBook();
                        System.out.println("Kitob olindi ✅");
                    } else {
                        System.out.println("Kitob allaqachon olingan ❌");
                    }
                } else {
                    System.out.println("Noto‘g‘ri raqam!");
                }

            } else if(choice == 4) {
                System.out.print("Qaytarish uchun kitob raqami: ");
                int index = sc.nextInt() - 1;
                if(index >= 0 && index < library.size()) {
                    Book b = library.get(index);
                    if(!b.isAvailable()) {
                        b.returnBook();
                        System.out.println("Kitob qaytarildi ✅");
                    } else {
                        System.out.println("Kitob allaqachon mavjud ❌");
                    }
                } else {
                    System.out.println("Noto‘g‘ri raqam!");
                }

            } else if(choice == 5) {
                System.out.println("Dastur yakunlandi. Xayr!");
                break;

            } else {
                System.out.println("Noto‘g‘ri tanlov!");
            }
        }

        sc.close();
    }
}
