
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class SearchBook extends JFrame {

    JTextField tfSearch;
    JButton btnSearch;
    JTable table;
    DefaultTableModel model;

   public SearchBook(){

    setTitle("Search Book");
    setSize(750,450);
    setLayout(null);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JLabel label=new JLabel("Book Name: ");
    label.setBounds(30,30,100,30);
    add(label);


    tfSearch = new JTextField();
    tfSearch.setBounds(130,30,250,30);
    add(tfSearch);

    btnSearch=new JButton("Search");
    btnSearch.setBounds(400,30,100,30);
    add(btnSearch);

    model = new DefaultTableModel();

    model.addColumn("Book ID");
    model.addColumn("Book Name");
    model.addColumn("Author");
    model.addColumn("Category");
    model.addColumn("Quantity");

    table = new JTable(model);

    JScrollPane scrollPane=new JScrollPane(table);
    scrollPane.setBounds(30,90,670,280);
    add(scrollPane);

    btnSearch.addActionListener(e ->SearchBooks());

        setVisible(true);

    

}

    private void SearchBooks(){

      String bookName=tfSearch.getText();

      model.setRowCount(0);

    try{
        Connection con=DBConnection.getConnection();

        String sql="SELECT * FROM book WHERE book_name LIKE ?";

        PreparedStatement ps=con.prepareStatement(sql);
        ps.setString(1, "%" + bookName + "%");

        ResultSet rs=ps.executeQuery();

        boolean found=false;

        while(rs.next()){

            
            found=true;

            model.addRow(new Object[]{
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getString("category"),
                rs.getInt("quantity")

            });
        }

        if(!found){
            JOptionPane.showMessageDialog(
                this,
                "Book not found"
            );
        }

        rs.close();
        ps.close();
        con.close();

    }catch(Exception ex){
        ex.printStackTrace();

        JOptionPane.showMessageDialog(
            this,
            "Error: " + ex.getMessage()
        );
    }

   }
    
}
