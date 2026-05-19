package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryManagementSystem {

	private static LibraryDAO libraryDAO = new LibraryDAO();
	private static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		while (true) {
			try {
				System.out.println("\n=== Library Management System ===");
				System.out.println("1. Add Book");
				System.out.println("2. View All Books");
				System.out.println("3. Update Book");
				System.out.println("4. Delete Book");
				System.out.println("5. Search Books");
				System.out.println("6. Add Member");
				System.out.println("7. View All Members");
				System.out.println("8. Update Member");
				System.out.println("9. Delete Member");
				System.out.println("10. Search Members");
				System.out.println("11. Borrow Book");
				System.out.println("12. Return Book");
				System.out.println("13. View All Borrowings");
				System.out.println("14. Search Borrowings");
				System.out.println("0. Exit");
				System.out.print("Enter your choice: ");
				int choice = Integer.parseInt(scanner.nextLine());

				if (choice == 1) {
					addBook();
				} else if (choice == 2) {
					viewAllBooks();
				} else if (choice == 3) {
					updateBook();
				} else if (choice == 4) {
					deleteBook();
				} else if (choice == 5) {
					searchBooks();
				} else if (choice == 6) {
					addMember();
				} else if (choice == 7) {
					viewAllMembers();
				} else if (choice == 8) {
					updateMember();
				} else if (choice == 9) {
					deleteMember();
				} else if (choice == 10) {
					searchMembers();
				} else if (choice == 11) {
					borrowBook();
				} else if (choice == 12) {
					returnBook();
				} else if (choice == 13) {
					viewAllBorrowings();
				} else if (choice == 14) {
					searchBorrowings();
				}  else if (choice == 0) {
					System.out.println("Thank you for using the Library Management System!");
					return;
				} else {
					System.out.println("Invalid choice. Please try again.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
	}

	private static void addBook() throws SQLException {
		System.out.print("Enter book title: ");
		String title = scanner.nextLine();
		System.out.print("Enter author name: ");
		String author = scanner.nextLine();

		libraryDAO.addBook(title, author);
		System.out.println("Book added successfully!");
	}

	private static void viewAllBooks() throws SQLException {
		List<Book> books = libraryDAO.getAllBooks();
		System.out.println("\n=== Books List ===");
		System.out.printf("%-5s %-30s %-20s %-10s%n", "ID", "Title", "Author", "Available");
		for (Book book : books) {
			System.out.printf("%-5d %-30s %-20s %-10s%n",
					book.getId(),
					book.getTitle(),
					book.getAuthor(),
					book.isAvailable() ? "Yes" : "No");
		}
	}

	private static void addMember() throws SQLException {
		System.out.print("Enter member name: ");
		String name = scanner.nextLine();
		System.out.print("Enter member email: ");
		String email = scanner.nextLine();

		libraryDAO.addMember(name, email);
		System.out.println("Member added successfully!");
	}

	private static void viewAllMembers() throws SQLException {
		List<Member> members = libraryDAO.getAllMembers();
		System.out.println("\n=== Members List ===");
		System.out.printf("%-5s %-20s %-30s%n", "ID", "Name", "Email");
		for (Member member : members) {
			System.out.printf("%-5d %-20s %-30s%n",
					member.getId(),
					member.getName(),
					member.getEmail());
		}
	}

	private static void borrowBook() throws SQLException {
		viewAllMembers();
		System.out.print("Enter member ID: ");
		int memberId = Integer.parseInt(scanner.nextLine());

		viewAllBooks();
		System.out.print("Enter book ID: ");
		int bookId = Integer.parseInt(scanner.nextLine());

		libraryDAO.borrowBook(memberId, bookId);
		System.out.println("Book borrowed successfully!");
	}

	private static void returnBook() throws SQLException {
		viewAllBooks();
		System.out.print("Enter book ID to return: ");
		int bookId = Integer.parseInt(scanner.nextLine());

		libraryDAO.returnBook(bookId);
		System.out.println("Book returned successfully!");
	}

	private static void updateBook() throws SQLException {
		viewAllBooks();
		System.out.print("Enter book ID to update: ");
		int id = Integer.parseInt(scanner.nextLine());
		System.out.print("Enter new title (or press enter to skip): ");
		String title = scanner.nextLine();
		System.out.print("Enter new author (or press enter to skip): ");
		String author = scanner.nextLine();

		// Get current book details if fields are skipped
		List<Book> books = libraryDAO.getAllBooks();
		Book currentBook = books.stream()
				.filter(b -> b.getId() == id)
				.findFirst()
				.orElseThrow(() -> new SQLException("Book not found"));

		title = title.isEmpty() ? currentBook.getTitle() : title;
		author = author.isEmpty() ? currentBook.getAuthor() : author;

		libraryDAO.updateBook(id, title, author);
		System.out.println("Book updated successfully!");
	}

	private static void deleteBook() throws SQLException {
		viewAllBooks();
		System.out.print("Enter book ID to delete: ");
		int id = Integer.parseInt(scanner.nextLine());
		libraryDAO.deleteBook(id);
		System.out.println("Book deleted successfully!");
	}

	private static void searchBooks() throws SQLException {
		System.out.print("Enter search keyword (title or author): ");
		String keyword = scanner.nextLine();
		List<Book> books = libraryDAO.searchBooks(keyword);

		if (books.isEmpty()) {
			System.out.println("No books found matching your search.");
			return;
		}

		System.out.println("\n=== Search Results ===");
		System.out.printf("%-5s %-30s %-20s %-10s%n", "ID", "Title", "Author", "Available");
		for (Book book : books) {
			System.out.printf("%-5d %-30s %-20s %-10s%n",
					book.getId(),
					book.getTitle(),
					book.getAuthor(),
					book.isAvailable() ? "Yes" : "No");
		}
	}

	private static void updateMember() throws SQLException {
		viewAllMembers();
		System.out.print("Enter member ID to update: ");
		int id = Integer.parseInt(scanner.nextLine());
		System.out.print("Enter new name (or press enter to skip): ");
		String name = scanner.nextLine();
		System.out.print("Enter new email (or press enter to skip): ");
		String email = scanner.nextLine();

		// Get current member details if fields are skipped
		List<Member> members = libraryDAO.getAllMembers();
		Member currentMember = members.stream()
				.filter(m -> m.getId() == id)
				.findFirst()
				.orElseThrow(() -> new SQLException("Member not found"));

		name = name.isEmpty() ? currentMember.getName() : name;
		email = email.isEmpty() ? currentMember.getEmail() : email;

		libraryDAO.updateMember(id, name, email);
		System.out.println("Member updated successfully!");
	}

	private static void deleteMember() throws SQLException {
		viewAllMembers();
		System.out.print("Enter member ID to delete: ");
		int id = Integer.parseInt(scanner.nextLine());
		libraryDAO.deleteMember(id);
		System.out.println("Member deleted successfully!");
	}

	private static void searchMembers() throws SQLException {
		System.out.print("Enter search keyword (name or email): ");
		String keyword = scanner.nextLine();
		List<Member> members = libraryDAO.searchMembers(keyword);

		if (members.isEmpty()) {
			System.out.println("No members found matching your search.");
			return;
		}

		System.out.println("\n=== Search Results ===");
		System.out.printf("%-5s %-20s %-30s%n", "ID", "Name", "Email");
		for (Member member : members) {
			System.out.printf("%-5d %-20s %-30s%n",
					member.getId(),
					member.getName(),
					member.getEmail());
		}
	}

	private static void viewAllBorrowings() throws SQLException {
		libraryDAO.viewAllBorrowings();
	}

	private static void searchBorrowings() throws SQLException {
		System.out.print("Enter member name or book title to search: ");
		String keyword = scanner.nextLine();
		libraryDAO.searchBorrowings(keyword);
	}

	static class LibraryDAO {
		// Book operations
		public void addBook(String title, String author) throws SQLException {
			String sql = "INSERT INTO books (title, author, is_available) VALUES (?, ?, true)";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, title);
				pstmt.setString(2, author);
				pstmt.executeUpdate();
			}
		}

		public List<Book> getAllBooks() throws SQLException {
			List<Book> books = new ArrayList<>();
			String sql = "SELECT * FROM books";
			try (Connection conn = DBConnection.getConnection();
					Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(sql)) {
				while (rs.next()) {
					books.add(new Book(
							rs.getInt("id"),
							rs.getString("title"),
							rs.getString("author"),
							rs.getBoolean("is_available")
							));
				}
			}
			return books;
		}

		// Member operations
		public void addMember(String name, String email) throws SQLException {
			String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, name);
				pstmt.setString(2, email);
				pstmt.executeUpdate();
			}
		}

		public List<Member> getAllMembers() throws SQLException {
			List<Member> members = new ArrayList<>();
			String sql = "SELECT * FROM members";
			try (Connection conn = DBConnection.getConnection();
					Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(sql)) {
				while (rs.next()) {
					members.add(new Member(
							rs.getInt("id"),
							rs.getString("name"),
							rs.getString("email")
							));
				}
			}
			return members;
		}

		// Borrowing operations
		public void borrowBook(int memberId, int bookId) throws SQLException {
			Connection conn = null;
			try {
				conn = DBConnection.getConnection();
				conn.setAutoCommit(false);

				// Check if book is available
				String checkSql = "SELECT is_available FROM books WHERE id = ?";
				try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
					checkStmt.setInt(1, bookId);
					ResultSet rs = checkStmt.executeQuery();
					if (rs.next() && !rs.getBoolean("is_available")) {
						throw new SQLException("Book is not available");
					}
				}

				// Update book status
				String updateSql = "UPDATE books SET is_available = false WHERE id = ?";
				try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
					updateStmt.setInt(1, bookId);
					updateStmt.executeUpdate();
				}

				// Create borrowing record
				String borrowSql = "INSERT INTO borrowings (member_id, book_id, borrow_date) VALUES (?, ?, NOW())";
				try (PreparedStatement borrowStmt = conn.prepareStatement(borrowSql)) {
					borrowStmt.setInt(1, memberId);
					borrowStmt.setInt(2, bookId);
					borrowStmt.executeUpdate();
				}

				conn.commit();
			} catch (SQLException e) {
				if (conn != null) {
					conn.rollback();
				}
				throw e;
			} finally {
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			}
		}

		public void returnBook(int bookId) throws SQLException {
			Connection conn = null;
			try {
				conn = DBConnection.getConnection();
				conn.setAutoCommit(false);

				// Update book status
				String updateSql = "UPDATE books SET is_available = true WHERE id = ?";
				try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
					updateStmt.setInt(1, bookId);
					updateStmt.executeUpdate();
				}

				// Update borrowing record
				String returnSql = "UPDATE borrowings SET return_date = NOW() WHERE book_id = ? AND return_date IS NULL";
				try (PreparedStatement returnStmt = conn.prepareStatement(returnSql)) {
					returnStmt.setInt(1, bookId);
					returnStmt.executeUpdate();
				}

				conn.commit();
			} catch (SQLException e) {
				if (conn != null) {
					conn.rollback();
				}
				throw e;
			} finally {
				if (conn != null) {
					conn.setAutoCommit(true);
					conn.close();
				}
			}
		}

		// Add these methods to the LibraryDAO class

		// Search operations
		public List<Book> searchBooks(String keyword) throws SQLException {
			List<Book> books = new ArrayList<>();
			String sql = "SELECT * FROM books WHERE title LIKE ? OR author LIKE ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, "%" + keyword + "%");
				pstmt.setString(2, "%" + keyword + "%");
				ResultSet rs = pstmt.executeQuery();
				while (rs.next()) {
					books.add(new Book(
							rs.getInt("id"),
							rs.getString("title"),
							rs.getString("author"),
							rs.getBoolean("is_available")
							));
				}
			}
			return books;
		}

		public List<Member> searchMembers(String keyword) throws SQLException {
			List<Member> members = new ArrayList<>();
			String sql = "SELECT * FROM members WHERE name LIKE ? OR email LIKE ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, "%" + keyword + "%");
				pstmt.setString(2, "%" + keyword + "%");
				ResultSet rs = pstmt.executeQuery();
				while (rs.next()) {
					members.add(new Member(
							rs.getInt("id"),
							rs.getString("name"),
							rs.getString("email")
							));
				}
			}
			return members;
		}

		// Update operations
		public void updateBook(int id, String title, String author) throws SQLException {
			String sql = "UPDATE books SET title = ?, author = ? WHERE id = ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, title);
				pstmt.setString(2, author);
				pstmt.setInt(3, id);
				int affectedRows = pstmt.executeUpdate();
				if (affectedRows == 0) {
					throw new SQLException("Book update failed, no rows affected.");
				}
			}
		}

		public void updateMember(int id, String name, String email) throws SQLException {
			String sql = "UPDATE members SET name = ?, email = ? WHERE id = ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setString(1, name);
				pstmt.setString(2, email);
				pstmt.setInt(3, id);
				int affectedRows = pstmt.executeUpdate();
				if (affectedRows == 0) {
					throw new SQLException("Member update failed, no rows affected.");
				}
			}
		}

		// Delete operations
		public void deleteBook(int id) throws SQLException {
			// First check if book can be deleted (not borrowed)
			String checkSql = "SELECT COUNT(*) FROM borrowings WHERE book_id = ? AND return_date IS NULL";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
				checkStmt.setInt(1, id);
				ResultSet rs = checkStmt.executeQuery();
				if (rs.next() && rs.getInt(1) > 0) {
					throw new SQLException("Cannot delete book: it is currently borrowed");
				}
			}

			String sql = "DELETE FROM books WHERE id = ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setInt(1, id);
				int affectedRows = pstmt.executeUpdate();
				if (affectedRows == 0) {
					throw new SQLException("Book delete failed, no rows affected.");
				}
			}
		}

		public void deleteMember(int id) throws SQLException {
			// First check if member can be deleted (no active borrowings)
			String checkSql = "SELECT COUNT(*) FROM borrowings WHERE member_id = ? AND return_date IS NULL";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
				checkStmt.setInt(1, id);
				ResultSet rs = checkStmt.executeQuery();
				if (rs.next() && rs.getInt(1) > 0) {
					throw new SQLException("Cannot delete member: they have books checked out");
				}
			}

			String sql = "DELETE FROM members WHERE id = ?";
			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {
				pstmt.setInt(1, id);
				int affectedRows = pstmt.executeUpdate();
				if (affectedRows == 0) {
					throw new SQLException("Member delete failed, no rows affected.");
				}
			}
		}

		// Get all borrowings with details
		public void viewAllBorrowings() throws SQLException {
			String sql = "SELECT b.id, m.name as member_name, bk.title as book_title, " +
					"b.borrow_date, b.return_date " +
					"FROM borrowings b " +
					"JOIN members m ON b.member_id = m.id " +
					"JOIN books bk ON b.book_id = bk.id";

			try (Connection conn = DBConnection.getConnection();
					Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery(sql)) {

				System.out.println("\n=== Borrowing Records ===");
				System.out.printf("%-5s %-20s %-30s %-15s %-15s%n", 
						"ID", "Member Name", "Book Title", "Borrow Date", "Return Date");

				while (rs.next()) {
					System.out.printf("%-5d %-20s %-30s %-15s %-15s%n",
							rs.getInt("id"),
							rs.getString("member_name"),
							rs.getString("book_title"),
							rs.getDate("borrow_date"),
							rs.getDate("return_date") == null ? "Not Returned" : rs.getDate("return_date")
							);
				}
			}
		}

		// Search borrowings by member name or book title
		public void searchBorrowings(String keyword) throws SQLException {
			String sql = "SELECT b.id, m.name as member_name, bk.title as book_title, " +
					"b.borrow_date, b.return_date " +
					"FROM borrowings b " +
					"JOIN members m ON b.member_id = m.id " +
					"JOIN books bk ON b.book_id = bk.id " +
					"WHERE m.name LIKE ? OR bk.title LIKE ?";

			try (Connection conn = DBConnection.getConnection();
					PreparedStatement pstmt = conn.prepareStatement(sql)) {

				pstmt.setString(1, "%" + keyword + "%");
				pstmt.setString(2, "%" + keyword + "%");
				ResultSet rs = pstmt.executeQuery();

				System.out.println("\n=== Search Results ===");
				System.out.printf("%-5s %-20s %-30s %-15s %-15s%n", 
						"ID", "Member Name", "Book Title", "Borrow Date", "Return Date");

				while (rs.next()) {
					System.out.printf("%-5d %-20s %-30s %-15s %-15s%n",
							rs.getInt("id"),
							rs.getString("member_name"),
							rs.getString("book_title"),
							rs.getDate("borrow_date"),
							rs.getDate("return_date") == null ? "Not Returned" : rs.getDate("return_date")
							);
				}
			}
		}
	}

	static class Member {
		private int id;
		private String name;
		private String email;

		public Member(int id, String name, String email) {
			this.id = id;
			this.name = name;
			this.email = email;
		}

		// Getters
		public int getId() { return id; }
		public String getName() { return name; }
		public String getEmail() { return email; }
	}

	static class Book {
		private int id;
		private String title;
		private String author;
		private boolean isAvailable;

		public Book(int id, String title, String author, boolean isAvailable) {
			this.id = id;
			this.title = title;
			this.author = author;
			this.isAvailable = isAvailable;
		}

		// Getters and setters
		public int getId() { return id; }
		public String getTitle() { return title; }
		public String getAuthor() { return author; }
		public boolean isAvailable() { return isAvailable; }
		public void setAvailable(boolean available) { isAvailable = available; }
	}

	static class DBConnection {
		private static final String URL = "jdbc:mysql://localhost:3307/library_db";
		private static final String USERNAME = "root";
		private static final String PASSWORD = "root";

		public static Connection getConnection() throws SQLException {
			try {
				// Load MySQL JDBC Driver
				Class.forName("com.mysql.cj.jdbc.Driver");
				return DriverManager.getConnection(URL, USERNAME, PASSWORD);
			} catch (ClassNotFoundException e) {
				throw new SQLException("MySQL JDBC Driver not found. Add the MySQL JDBC driver to your project.");
			}
		}
	}

}