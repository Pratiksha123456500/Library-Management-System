
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.sql.ResultSet;

public class ReturnBook extends JFrame {

    JLabel l1,l2,l3;
    JTextField tfStudent, tfBookId, tfDate;
    JButton btnReturn;

    public ReturnBook(){

        setTitle("Return Book");
        setSize(450,350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        l1 =new JLabel("Student Name");
        l1.setBounds(50,50,100,30);
        add(l1);

        tfStudent=new JTextField();
        tfStudent.setBounds(170,50,180,30);
        add(tfStudent);

        l2=new JLabel("Book Id");
        l2.setBounds(50,100,180,30);
        add(l2);

        tfBookId=new JTextField();
        tfBookId.setBounds(170,100,180,30);
        add(tfBookId);

        l3=new JLabel("Return Date");
        l3.setBounds(50,150,100,30);
        add(l3);

        tfDate = new JTextField();
        tfDate.setBounds(170,150,180,30);
        tfDate.setText(LocalDate.now().toString());
        add(tfDate);

        btnReturn= new JButton("Return Book");
        btnReturn.setBounds(140,220,130,35);
        add(btnReturn);

        btnReturn.addActionListener(e -> returnBook());
        setVisible(true);

    }

    private void returnBook(){

         String studentName = tfStudent.getText();
         String bookId= tfBookId.getText();
         String returnDate=tfDate.getText();

         if(studentName.isEmpty() || bookId.isEmpty()){
            JOptionPane.showMessageDialog(
                this,
                "Please fill all Details"
            );
            return;
         }

         try{
            Connection con = DBConnection.getConnection();

            String checksql=
                      "SELECT issue_id FROM issue_book WHERE student_name=? AND book_id=?";
                      

                      PreparedStatement checkps=con.prepareStatement(checksql);

                      checkps.setString(1, studentName);
                      checkps.setInt(2, Integer.parseInt(bookId));

                      ResultSet rs= checkps.executeQuery();

                      if(rs.next()){

                        int issueId=rs.getInt("issue_id");
                        String updateIssue=
                                         "UPDATE issue_book SET return_date=? WHERE issue_id=?";

                       PreparedStatement updateps=con.prepareStatement(updateIssue);
                        
                       updateps.setString(1, returnDate);
                       updateps.setInt(2, issueId);

                       updateps.executeUpdate();

                       String updateBook=
                                   "UPDATE book SET quantity = quantity-1 WHERE book_id=?";

                        PreparedStatement bookps=con.prepareStatement(updateBook);
                        bookps.setInt(1, Integer.parseInt(bookId));
                        bookps.executeUpdate();

                        JOptionPane.showMessageDialog(
                            this,
                            "Book Returned Successfully"
                        );
                            
                        updateps.close();
                        bookps.close();

                        tfStudent.setText("");
                        tfBookId.setText("");


                      }else{

                        JOptionPane.showMessageDialog(
                            this,
                            "No action issue record found"
                        );

                      }
                      rs.close();
                      checkps.close();
                      con.close();


         }catch(Exception ex){
            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "Error: " +ex.getMessage()
            );
         } 
    }


    
}
