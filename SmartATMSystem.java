import javax.swing.*;
import java.awt.*;
import java.util.*;

public class SmartATMSystem {

    static HashMap<String,User> users=new HashMap<>();
    static User currentUser;

    static class User{
        String card;
        String pin;
        double balance;
        ArrayList<String> history=new ArrayList<>();

        User(String c,String p){
            card=c;
            pin=p;
            balance=10000; // demo default balance
            history.add("Account created +10000");
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

/* ---------------- THEME ---------------- */

class Theme{

    static Color bg=new Color(20,25,35);
    static Color accent=new Color(0,200,255);

    static JButton button(String txt){
        JButton b=new JButton(txt);
        b.setFont(new Font("Arial",Font.BOLD,16));
        b.setBackground(accent);
        b.setFocusPainted(false);
        return b;
    }

}

/* ---------------- LOGIN ---------------- */

class LoginFrame extends JFrame{

    JTextField card;
    JPasswordField pin;

    LoginFrame(){

        setTitle("Demo ATM System");
        setSize(500,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p=new JPanel(null);
        p.setBackground(Theme.bg);

        JLabel title=
                new JLabel("SMART ATM DEMO");

        title.setForeground(Color.WHITE);
        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28));

        title.setBounds(
                120,70,300,40);

        JLabel c=
                new JLabel("Card Number");

        c.setForeground(Color.WHITE);
        c.setBounds(
                100,180,200,30);

        card=new JTextField();
        card.setBounds(
                100,215,280,40);

        JLabel pinLabel=
                new JLabel("PIN");

        pinLabel.setForeground(Color.WHITE);
        pinLabel.setBounds(
                100,280,200,30);

        pin=new JPasswordField();
        pin.setBounds(
                100,315,280,40);

        JButton login=
                Theme.button("Login");

        login.setBounds(
                180,420,120,50);

        login.addActionListener(
                e->login());

        p.add(title);
        p.add(c);
        p.add(card);
        p.add(pinLabel);
        p.add(pin);
        p.add(login);

        add(p);
        setVisible(true);
    }


    void login(){

        String c=card.getText();
        String p=
                String.valueOf(
                        pin.getPassword());

        if(c.isEmpty()){
            JOptionPane.showMessageDialog(
                    this,
                    "Enter Card Number");
            return;
        }

        // Any card and pin works
        if(!SmartATMSystem.users.containsKey(c)){

            SmartATMSystem.users.put(
                    c,
                    new SmartATMSystem.User(
                            c,p));

        }

        SmartATMSystem.currentUser=
                SmartATMSystem.users.get(c);

        new Dashboard();
        dispose();

    }

}

/* ---------------- DASHBOARD ---------------- */

class Dashboard extends JFrame{

    JLabel bal;

    Dashboard(){

        setTitle("ATM Dashboard");
        setSize(850,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p=new JPanel(null);
        p.setBackground(
                new Color(20,25,35));

        JLabel head=
                new JLabel(
                        "Welcome User "
                                +
                                SmartATMSystem
                                        .currentUser.card);

        head.setForeground(Color.WHITE);

        head.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28));

        head.setBounds(
                70,40,500,40);

        bal=
                new JLabel();

        bal.setForeground(
                Theme.accent);

        bal.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25));

        bal.setBounds(
                70,90,500,40);

        updateBalance();

        p.add(head);
        p.add(bal);

        String ops[]={
                "Deposit",
                "Withdraw",
                "Transfer",
                "Statement",
                "Change PIN",
                "EMI",
                "FD",
                "Logout"
        };

        int x=120;
        int y=180;

        for(int i=0;i<ops.length;i++){

            JButton b=
                    Theme.button(
                            ops[i]);

            b.setBounds(
                    x,y,
                    250,60);

            String op=ops[i];

            b.addActionListener(
                    e->action(op));

            p.add(b);

            if(i%2==1){
                x=120;
                y+=100;
            }
            else{
                x=470;
            }

        }

        add(p);
        setVisible(true);

    }


    void updateBalance(){

        bal.setText(
                "Balance ₹ "
                        +
                        SmartATMSystem
                                .currentUser
                                .balance);

    }


    void action(String op){

        switch(op){

            case "Deposit":
                deposit();
                break;

            case "Withdraw":
                withdraw();
                break;

            case "Transfer":
                transfer();
                break;

            case "Statement":
                statement();
                break;

            case "Change PIN":
                changePin();
                break;

            case "EMI":
                emi();
                break;

            case "FD":
                fd();
                break;

            case "Logout":
                new LoginFrame();
                dispose();

        }

    }


    /* ---------- BANKING ---------- */

    void deposit(){

        String s=
                JOptionPane.showInputDialog(
                        "Amount");

        if(s==null) return;

        double a=
                Double.parseDouble(s);

        SmartATMSystem
                .currentUser
                .balance+=a;

        SmartATMSystem
                .currentUser
                .history.add(
                        "Deposit +"+a);

        updateBalance();

    }



    void withdraw(){

        String s=
                JOptionPane.showInputDialog(
                        "Amount");

        if(s==null)return;

        double a=
                Double.parseDouble(s);

        if(a>
                SmartATMSystem
                        .currentUser.balance){

            JOptionPane.showMessageDialog(
                    this,
                    "Insufficient");

            return;
        }

        SmartATMSystem
                .currentUser.balance-=a;

        SmartATMSystem
                .currentUser
                .history.add(
                        "Withdraw -"+a);

        updateBalance();

    }



    void transfer(){

        String card=
                JOptionPane.showInputDialog(
                        "Receiver Card");

        if(card==null) return;

        if(!SmartATMSystem.users
                .containsKey(card)){

            SmartATMSystem.users.put(
                    card,
                    new SmartATMSystem.User(
                            card,
                            "0000"));

        }

        String s=
                JOptionPane.showInputDialog(
                        "Amount");

        double a=
                Double.parseDouble(s);

        if(a>
                SmartATMSystem.currentUser.balance){
            JOptionPane.showMessageDialog(
                    this,
                    "Insufficient");
            return;
        }

        SmartATMSystem
                .currentUser.balance-=a;

        SmartATMSystem
                .users.get(card)
                .balance+=a;

        SmartATMSystem
                .currentUser.history.add(
                        "Transfer -"+a);

        updateBalance();

        JOptionPane.showMessageDialog(
                this,
                "Transfer Successful");

    }



    void statement(){

        StringBuilder sb=
                new StringBuilder();

        for(String h:
                SmartATMSystem
                        .currentUser.history)

            sb.append(h)
                    .append("\n");

        JTextArea area=
                new JTextArea(
                        sb.toString());

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area));

    }



    void changePin(){

        String p=
                JOptionPane.showInputDialog(
                        "New PIN");

        SmartATMSystem
                .currentUser.pin=p;

        JOptionPane.showMessageDialog(
                this,
                "PIN Updated");

    }



    /* ---- Calculators ---- */

    void emi(){

        double P=
                Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Principal"));

        double R=
                Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Rate"))/12/100;

        int N=
                Integer.parseInt(
                        JOptionPane.showInputDialog(
                                "Months"));

        double emi=
                (P*R*Math.pow(
                        1+R,N))
                        /
                        (Math.pow(
                                1+R,N)-1);

        JOptionPane.showMessageDialog(
                this,
                "EMI = "+emi);

    }


    void fd(){

        double p=
                Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Deposit"));

        double r=
                Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Rate"));

        double t=
                Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Years"));

        double amount=
                p*Math.pow(
                        1+r/100,t);

        JOptionPane.showMessageDialog(
                this,
                "Maturity = "+amount);

    }

}