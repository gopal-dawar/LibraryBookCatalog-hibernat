package org.library.book.catalog;

import java.util.Scanner;

import org.library.book.catalog.entity.Library;
import org.library.book.catalog.repository.Repository;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean b = false;

		while (!b) {
			menu();
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("Provide following information");
				System.out.println("Enter the id : ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter the title : ");
				String title = sc.nextLine();

				System.out.println("Enter the author : ");
				String author = sc.nextLine();

				System.out.println("Enter the isbn : ");
				String isbn = sc.nextLine();

				System.out.println("Enter the availableCopies : ");
				int availableCopies = sc.nextInt();

				Library l = new Library();
				l.setId(id);
				l.setTitle(title);
				l.setAuthor(author);
				l.setIsbn(isbn);
				l.setAvailableCopies(availableCopies);
				Repository.addBooks(l);
				break;
			}
			case 2: {
				sc.nextLine();
				System.out.println("Enter the author : ");
				String author = sc.nextLine();
				Library l = Repository.searchByAuthor(author);
				System.out.println(l.toString());
				break;
			}
			case 3: {
				System.out.println("Enter id for change copies : ");
				int id = sc.nextInt();

				System.out.println("Enter the available copies : ");
				int copies = sc.nextInt();

				Repository.updateAvailableCopies(id, copies);
				System.out.println("Data successfully updated");
				break;
			}
			case 4: {
				sc.nextLine();
				System.out.println("Enter isbn : ");
				String isbn = sc.nextLine();

				Repository.deleteByISBN(isbn);
				System.out.println("Data deleted");
				break;
			}
			case 5: {
				sc.nextLine();
				System.out.println("Are you sure (yes/no) : ");
				String yes = sc.nextLine();

				if (yes.equalsIgnoreCase("yes")) {
					b = true;
				}
			}
			default:
				System.err.println("Application is close");
			}
		}
		sc.close();
	}

	public static void menu() {
		System.out.println("==================================");
		System.out.println("Welcome in the library");
		System.out.println("==================================");
		System.out.println("Select option");
		System.out.println("1. Add Book");
		System.out.println("2. Search Book by auther");
		System.out.println("3. update available copies");
		System.out.println("4. Delete by isbn");
		System.out.println("5. Close Application ");
	}

}
