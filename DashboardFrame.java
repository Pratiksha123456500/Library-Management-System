
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class DashboardFrame extends JFrame {

   
    JButton btnAddBook,
            btnViewBook,
            btnSearchBook,
            btnIssueBook,
            btnReturnBook,
            btnLogout;

        
   public  DashboardFrame(){

    setTitle("Library Management System");
    setSize(500,450);
    setLayout(null);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    btnAddBook=new JButton("Add Book");
    btnAddBook.setBounds(150,40,180,35);

    btnAddBook.addActionListener(new ActionListener() {

        @Override 
        public void actionPerformed(ActionEvent e){
            new AddBookFrame();
        }
        
    });

    add(btnAddBook);

    btnViewBook=new JButton("View Book");
    btnViewBook.setBounds(150,90,180,35);
    add(btnViewBook);

    btnViewBook.addActionListener(e ->{
        new ViewBooks();
    });


    btnSearchBook=new JButton("Search Book");
    btnSearchBook.setBounds(150,140,180,35);
    add(btnSearchBook);

    btnSearchBook.addActionListener(e ->{
        new SearchBook();

    });


    btnIssueBook=new JButton("Issue Book");
    btnIssueBook.setBounds(150,190,180,35);
    add(btnIssueBook);

    btnIssueBook.addActionListener(e ->
        {
            new IssueBook();
        }
    );

    btnReturnBook=new JButton("Return Book");
    btnReturnBook.setBounds(150,240,180,35);
    add(btnReturnBook);

    btnReturnBook.addActionListener(e ->{
        new ReturnBook();
    });

    btnLogout=new JButton("Logout");
    btnLogout.setBounds(150,290,180,35);
    add(btnLogout);
    

    btnLogout.addActionListener(e ->{
        new LoginFrame();
        dispose();
    });



    setVisible(true);

   }
}
