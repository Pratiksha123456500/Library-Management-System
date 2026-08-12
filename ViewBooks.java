import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;

public class ViewBooks extends JFrame {

    JTable table;
    DefaultTableModel model;

    ViewBooks(){
        setTitle("View Books");
        setSize(700,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model=new DefaultTableModel();

        model.addColumn("Book Id");
        model.addColumn("Book Name");
        model.addColumn("Author");
        model.addColumn("Category");
        model.addColumn("Quantity");

        table =new JTable(model);

        JScrollPane scrollPane =new JScrollPane(table);
        add(scrollPane);

      loadBooks();

        setVisible(true);
    
    }
    void loadBooks(){
        try{
            Connection con=DBConnection.getConnection();

            String sql= "SELECT * FROM book";

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                int id=rs.getInt("book_id");
                String bookName=rs.getString("book_name");
                String author=rs.getString("author");
                String category=rs.getString("category");
                int quantity =rs.getInt("quantity");

                model.addRow(new Object[]{
                     id ,
                     bookName,
                     author,
                     category,
                     quantity
                });      
            }
            rs.close();
            ps.close();
            con.close();

                }catch(Exception e){
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(
                        this,
                        "Error loading books:" + e.getMessage()

                        );
                }
            }
        }
    



    
    

