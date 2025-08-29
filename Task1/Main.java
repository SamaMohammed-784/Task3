package Task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int size;
        int choice;
        String name;
        String phone;
        Scanner s = new Scanner(System.in);
        phoneBook a1 = new phoneBook();


        System.out.println("Enter size : ");
        size = s.nextInt();
        a1.setSize(size);

        for (int i = 0; i < size; i++) {
            System.out.printf("Enter Name %d : ", i + 1);
            name = s.next();
            System.out.printf("Enter phone %d : ", i + 1);
            phone = s.next();
            if (a1.addEntry(name, phone)) {
            }

        }


        System.out.println("Enter choice : \n1- Display all phone book\n2- Search for entry by name\n3- Search for entry by phone\n4- Find an entry by index\n5- Update name by index \n6- Update phone by index");
        System.out.println("7- Copy phone book to another and display entries of the new phone book\n8- Exit");
        System.out.println("choice");
        choice = s.nextInt();
        if (choice == 1) {

            a1.displayAll();
        } else if (choice == 2) {
            System.out.println("enter name you want search : ");
            String nam = s.next();
            a1.findByName(nam);
        } else if (choice == 3) {
            System.out.println("enter phone you want search : ");
            String phon = s.next();
            a1.findByPhone(phon);
        } else if (choice == 4) {
            System.out.println("enter index you want search : ");
            int index = s.nextInt();
            if (a1.displayEntryAtIndex(index)) ;
        } else if (choice == 8) {
            System.out.println("Exiting program");
            System.exit(0);
        } else {
            System.out.println("Invalid Choice");
        }


    };}