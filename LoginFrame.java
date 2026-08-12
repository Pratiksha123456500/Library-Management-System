
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame extends JFrame{

    JLabel l1,l2;
    JTextField tfUser;
    JPasswordField pfPass;
    JButton btnLogin;


public  LoginFrame() {

    setTitle("Library Management System-Login");
    setSize(400,300);
    setLayout(null);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    

    l1=new JLabel("Username :");
    l1.setBounds(50,50,120,30);
    add(l1);

    tfUser=new JTextField();
    tfUser.setBounds(150,50,150,30);
    add( tfUser);

    l2=new JLabel("Password :");
    l2.setBounds(50,100,100,30); 
    add(l2);

    pfPass =new JPasswordField();
    pfPass.setBounds(150,100,150,30);
    add(pfPass);

    btnLogin =new JButton("Login");
    btnLogin.setBounds(130,170,100,35);

    add(btnLogin);

    btnLogin.addActionListener(new ActionListener(){

        @Override
        public void actionPerformed(ActionEvent e){

        
           String username = tfUser.getText();
           String password = new String(pfPass.getPassword());

           try{

            Connection con = DBConnection.getConnection();

            String sql="SELECT *FROM admin WHERE username=? AND password=?";

           

            PreparedStatement ps=con.prepareStatement(sql);
                    
                ps.setString(1, username);
                ps.setString(2,password);


                ResultSet rs =ps.executeQuery();
                
                if(rs.next()){
                    JOptionPane.showConfirmDialog(null, "Login Successfully");

                    new DashboardFrame();
                    dispose();

                }
                else{
                     JOptionPane.showConfirmDialog(null, "Invalid Username or Password");
                }


            }catch(Exception ex){
                ex.printStackTrace();
            }
        
        }
    });

    setVisible(true);
}
    
}

