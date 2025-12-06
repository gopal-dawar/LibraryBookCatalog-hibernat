package org.library.book.catalog.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.library.book.catalog.entity.Library;
import org.library.book.catalog.utility.DesignPattern;

public class Repository {
	private static SessionFactory factory = DesignPattern.getSessionFactory();

	public static void addBooks(Library l) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			session.persist(l);
			transaction.commit();
		}
	}

	public static Library searchByAuthor(String author) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Library l = session.createQuery("from Library where author = :author", Library.class)
					.setParameter("author", author).getSingleResult();
			transaction.commit();
			return l;
		}
	}

	public static void updateAvailableCopies(int id, int copies) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Library l = session.find(Library.class, id);
			l.setAvailableCopies(copies);
			transaction.commit();
		}
	}

	public static void deleteByISBN(String isbn) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Library l = session.createQuery("from Library where isbn = :isbn", Library.class).setParameter("isbn", isbn)
					.getSingleResult();
			session.refresh(l);
			transaction.commit();
		}
	}
}
