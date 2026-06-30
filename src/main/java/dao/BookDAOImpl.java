package dao;
import exception.BookException;
import model.Book;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAO{

    @Override
    public void addBook(Book book) {
        String sql = "insert into books values (?,?,?,?,?)";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps=con.prepareStatement(sql)
                )
        {
            ps.setInt(1, book.getBook_id());
            ps.setString(2,book.getTitle());
            ps.setString(3,book.getAuthor());
            ps.setDouble(4,book.getPrice());
            ps.setString(5, book.getCategory());
            ps.executeUpdate();
            System.out.println("Book Added");


        } catch (SQLException ex) {
            throw new BookException(ex.getMessage());
        }
    }

    @Override
    public Book getBookById(int id) {
        String sql = "SELECT * FROM BOOKS WHERE BOOK_ID = ?";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);

                )
        {
            ps.setInt(1,
                    id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                return new Book(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4),
                        rs.getString(5)
                );

            }
            throw new BookException("Book Not Found");
        }
        catch(SQLException ex) {
            throw new BookException(ex.getMessage());
        }

    }

    @Override
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        String sql = "select * from books";

        try(
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();

                )
        {
            ResultSet rs = st.executeQuery(sql);


            while (rs.next()){
                list.add(new Book(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4),
                        rs.getString(5)
                )
                );
            }
        } catch (SQLException e) {
            throw new BookException(e.getMessage());
        }
        return list;

    }

    @Override
    public void updateBook(Book book) {
        String sql =
                """
                UPDATE BOOKS
                SET TITLE=?,
                AUTHOR=?,
                PRICE=?,
                CATEGORY=?
                WHERE BOOK_ID=?
                """;
        try (
                Connection con =
                        DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {
            ps.setString(1,
                    book.getTitle());
            ps.setString(2,
                    book.getAuthor());
            ps.setDouble(3,
                    book.getPrice());
            ps.setString(4,
                    book.getCategory());
            ps.setInt(5,
                    book.getBook_id());
            ps.executeUpdate();
            System.out.println(
                    "Book Updated"
            );
        }
        catch(SQLException ex) {
            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    @Override
    public void deleteBook(int id) {
        String sql =
                "DELETE FROM BOOKS WHERE BOOK_ID=?";
        try (
                Connection con =
                        DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println(
                    "Book Deleted"
            );
        }
        catch(SQLException ex) {
            throw new BookException(
                    ex.getMessage()
            );
        }
    }

    }

