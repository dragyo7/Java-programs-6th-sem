import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GymManagementSystem {

    JFrame loginFrame, dashboardFrame, registerFrame;

    JTextField usernameField;
    JPasswordField passwordField;

    DefaultTableModel model;

    public GymManagementSystem() {
        showLogin();
    }

    /* ---------------- LOGIN ---------------- */

    void showLogin(){

        loginFrame=
                new JFrame(
                        "Gym Management Login"
                );

        loginFrame.setSize(520,400);
        loginFrame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        loginFrame.setLocationRelativeTo(null);

        JPanel panel=
                new JPanel(null);

        panel.setBackground(
                new Color(230,240,255)
        );

        JLabel title=
                new JLabel(
                        "GYM MANAGEMENT SYSTEM"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                ));

        title.setBounds(
                90,40,350,30
        );

        JLabel user=
                new JLabel("Username");

        user.setBounds(
                100,120,100,30
        );

        usernameField=
                new JTextField();

        usernameField.setBounds(
                220,120,180,35
        );


        JLabel pass=
                new JLabel("Password");

        pass.setBounds(
                100,180,100,30
        );

        passwordField=
                new JPasswordField();

        passwordField.setBounds(
                220,180,180,35
        );


        JButton login=
                new JButton(
                        "Login"
                );

        login.setBounds(
                180,260,140,45
        );



        /* ANY LOGIN WORKS */

        login.addActionListener(e->{

            String u=
                    usernameField.getText().trim();

            String p=
                    String.valueOf(
                            passwordField
                                    .getPassword()
                    ).trim();

            if(u.isEmpty()
                    || p.isEmpty()){

                JOptionPane.showMessageDialog(
                        loginFrame,
                        "Enter Username and Password"
                );

                return;
            }

            JOptionPane.showMessageDialog(
                    loginFrame,
                    "Welcome "+u
            );

            loginFrame.dispose();

            showDashboard();

        });



        panel.add(title);
        panel.add(user);
        panel.add(usernameField);
        panel.add(pass);
        panel.add(passwordField);
        panel.add(login);

        loginFrame.add(panel);

        loginFrame.setVisible(true);

    }



    /* ---------------- DASHBOARD ---------------- */

    void showDashboard(){

        dashboardFrame=
                new JFrame(
                        "Gym Dashboard"
                );

        dashboardFrame.setSize(
                850,550
        );

        dashboardFrame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        dashboardFrame.setLocationRelativeTo(
                null
        );

        JPanel panel=
                new JPanel(null);

        panel.setBackground(
                new Color(245,245,245)
        );


        JLabel heading=
                new JLabel(
                        "GYM MANAGEMENT DASHBOARD"
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                ));

        heading.setBounds(
                200,20,450,40
        );




        JButton addMember=
                new JButton(
                        "Add Member"
                );

        addMember.setBounds(
                70,100,180,50
        );



        JButton view=
                new JButton(
                        "View Members"
                );

        view.setBounds(
                320,100,180,50
        );



        JButton fee=
                new JButton(
                        "Fee Calculator"
                );

        fee.setBounds(
                570,100,180,50
        );



        String cols[]={
                "ID",
                "Name",
                "Age",
                "Plan",
                "Fee"
        };

        model=
                new DefaultTableModel(
                        cols,0
                );

        JTable table=
                new JTable(model);

        JScrollPane pane=
                new JScrollPane(
                        table
                );

        pane.setBounds(
                100,200,620,250
        );



        addMember.addActionListener(
                e->showRegistration()
        );

        view.addActionListener(
                e->
                        JOptionPane.showMessageDialog(
                                dashboardFrame,
                                "Members shown below"
                        )
        );

        fee.addActionListener(
                e->showFeeCalculator()
        );



        panel.add(heading);
        panel.add(addMember);
        panel.add(view);
        panel.add(fee);
        panel.add(pane);

        dashboardFrame.add(panel);

        dashboardFrame.setVisible(true);

    }



    /* ---------------- REGISTER ---------------- */

    void showRegistration(){

        registerFrame=
                new JFrame(
                        "Member Registration"
                );

        registerFrame.setSize(
                480,500
        );

        registerFrame.setLocationRelativeTo(
                null
        );

        JPanel p=
                new JPanel(null);



        JLabel title=
                new JLabel(
                        "New Member Registration"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                ));

        title.setBounds(
                100,30,300,30
        );



        JLabel idL=
                new JLabel(
                        "Member ID"
                );

        idL.setBounds(
                60,100,100,30
        );

        JTextField id=
                new JTextField();

        id.setBounds(
                180,100,180,30
        );



        JLabel nameL=
                new JLabel(
                        "Name"
                );

        nameL.setBounds(
                60,150,100,30
        );

        JTextField name=
                new JTextField();

        name.setBounds(
                180,150,180,30
        );



        JLabel ageL=
                new JLabel(
                        "Age"
                );

        ageL.setBounds(
                60,200,100,30
        );

        JTextField age=
                new JTextField();

        age.setBounds(
                180,200,180,30
        );



        JLabel planL=
                new JLabel(
                        "Plan"
                );

        planL.setBounds(
                60,250,100,30
        );


        String plans[]={
                "Basic",
                "Premium",
                "VIP"
        };

        JComboBox<String> plan=
                new JComboBox<>(
                        plans
                );

        plan.setBounds(
                180,250,180,30
        );



        JButton save=
                new JButton(
                        "Register"
                );

        save.setBounds(
                160,350,130,45
        );



        save.addActionListener(e->{

            String memberId=id.getText();
            String memberName=name.getText();
            String memberAge=age.getText();

            String selected=
                    (String)
                            plan.getSelectedItem();

            int fees=0;

            if(selected.equals(
                    "Basic"))
                fees=1500;

            else if(selected.equals(
                    "Premium"))
                fees=3000;

            else
                fees=5000;


            model.addRow(
                    new Object[]{
                            memberId,
                            memberName,
                            memberAge,
                            selected,
                            fees
                    }
            );


            JOptionPane.showMessageDialog(
                    registerFrame,
                    "Member Registered"
            );

            registerFrame.dispose();

        });



        p.add(title);

        p.add(idL);
        p.add(id);

        p.add(nameL);
        p.add(name);

        p.add(ageL);
        p.add(age);

        p.add(planL);
        p.add(plan);

        p.add(save);

        registerFrame.add(p);

        registerFrame.setVisible(true);

    }



    /* ---------------- FEES ---------------- */

    void showFeeCalculator(){

        String plan=
                JOptionPane.showInputDialog(
                        dashboardFrame,
                        "Enter Basic / Premium / VIP"
                );

        if(plan==null)
            return;

        int fee=0;

        switch(
                plan.toLowerCase()
        ){

            case "basic":
                fee=1500;
                break;


            case "premium":
                fee=3000;
                break;


            case "vip":
                fee=5000;
                break;


            default:

                JOptionPane.showMessageDialog(
                        dashboardFrame,
                        "Invalid Plan"
                );

                return;

        }

        JOptionPane.showMessageDialog(
                dashboardFrame,
                "Monthly Fee = Rs. "
                        +fee
        );

    }



    /* ---------------- MAIN ---------------- */

    public static void main(
            String args[]
    ){

        SwingUtilities.invokeLater(
                GymManagementSystem::new
        );

    }

}