

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

import javax.swing.*;

public class AddBookFrame extends JFrame {

    JLabel l1,l2,l3,l4;
    JTextField tfBookName, tfAuthor, tfCategory, tfQuantity;
    JButton btnAdd;

    public AddBookFrame(){
        setTitle("Add Book");
        setSize(450,400);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        

        l1=new JLabel("Book Name");
        l1.setBounds(50,40,100,30);
        add(l1);

        tfBookName = new JTextField();
        tfBookName.setBounds(170,40,180,30);
        add(tfBookName);

        l2=new JLabel("Author");
        l2.setBounds(50,90,100,30);
        add(l2);

       tfAuthor = new JTextField();
       tfAuthor.setBounds(170,90,180,30);
        add(tfAuthor);

        l3=new JLabel("Category");
        l3.setBounds(50,190,100,30);
        add(l3);

       tfCategory = new JTextField();
       tfCategory.setBounds(170,190,180,30);
       add(tfCategory);

       l4=new JLabel("Quantity");
       l4.setBounds(50,240,100,30);
       add(l4);
       
      tfQuantity = new JTextField();
      tfQuantity.setBounds(170,240,180,30);
       add(tfQuantity);

       btnAdd=new JButton("Add Book");
       btnAdd.setBounds(140,300,120,35);
       add(btnAdd);

       btnAdd.addActionListener(e ->{
        try{

            Connection con = DBConnection.getConnection();
            String sql ="INSERT INTO book(book_name,author,category,quantity) VALUES(?,?,?,?)";

            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1,tfBookName.getText());
            ps.setString(2,tfAuthor.getText());
            ps.setString(3,tfCategory.getText());
            ps.setInt(4,Integer.parseInt(tfQuantity.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Added Successfully!");

         }catch(Exception ex){
            JOptionPane.showMessageDialog(this, ex.getMessage());

         }
       });

       setVisible(true);


    }




    
}
