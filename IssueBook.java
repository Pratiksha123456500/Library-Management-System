
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import javax.swing.*;


public class IssueBook extends JFrame {
    JLabel l1,l2,l3;
    JTextField tfStudent, tfBookId,tfDate;
    JButton btnIssue;


    public IssueBook(){
        setTitle("Issue Book");
        setSize(450,350);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        l1 = new JLabel("Student Name");
        l1.setBounds(50,50,100,30);
        add(l1);

        tfStudent=new JTextField();
        tfStudent.setBounds(170,50,180,30);
        add(tfStudent);

        l2=new JLabel("Book ID");
        l2.setBounds(50,100,100,30);
        add(l2);

        tfBookId = new JTextField();
        tfBookId.setBounds(170,100,180,30);
        add(tfBookId);

        l3=new JLabel("Issue Date");
        l3.setBounds(50,150,100,30);
        add(l3);

        tfDate = new JTextField();
        tfDate.setBounds(170,150,180,30);
        tfDate.setText(LocalDate.now().toString());
        add(tfDate);

        btnIssue = new JButton("Issue Book");
        btnIssue.setBounds(140,220,130,35);
        add(btnIssue);

        btnIssue.addActionListener(e -> issueBook());
        
        setVisible(true);
    }

    private void issueBook(){

        String studentName= tfStudent.getText();
        String bookid= tfBookId.getText();
        String issueDate = tfDate.getText();

        if(studentName.isEmpty() || bookid.isEmpty()){
             
            JOptionPane.showMessageDialog(
                this,
                "Please fill all details"
                );

                return;
        }

        try{

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO issue_book" +
                    "(student_name, book_id, issue_date)" +
                    "VALUES (?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);


        ps.setString(1,studentName);
        ps.setInt(2, Integer.parseInt(bookid));
        ps.setString(3, issueDate);

        ps.executeUpdate();

        JOptionPane.showMessageDialog(
            this,
            "Book Issued Successufully"

            );

            ps.close();
            con.close();

            tfStudent.setText("");
            tfBookId.setText("");

    }catch(Exception ex){
        ex.printStackTrace();

        JOptionPane.showMessageDialog(
                  
            this,
            "Error: " + ex.getMessage()

        );
    }

}

}
