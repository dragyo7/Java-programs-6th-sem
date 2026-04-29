import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class SmartFileExplorerUI extends JFrame {

    JTextArea output;
    JTextField inputField;

    java.util.List<Integer> numbers = new ArrayList<>();
    java.util.List<Character> characters = new ArrayList<>();

    public SmartFileExplorerUI() {

        setTitle("Smart File Insight Explorer");
        setSize(600,450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(40,120,200));

        JLabel title = new JLabel("Smart File Insight Explorer");
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setForeground(Color.WHITE);
        topPanel.add(title);

        add(topPanel,BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Consolas",Font.PLAIN,14));
        output.setBackground(new Color(240,248,255));

        JScrollPane scroll = new JScrollPane(output);
        add(scroll,BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(220,235,255));

        JButton openButton = new JButton("Open File");
        JButton searchButton = new JButton("Find Nearest");

        inputField = new JTextField(10);

        bottom.add(openButton);
        bottom.add(new JLabel("Enter number/char:"));
        bottom.add(inputField);
        bottom.add(searchButton);

        add(bottom,BorderLayout.SOUTH);

        openButton.addActionListener(e -> chooseFile());
        searchButton.addActionListener(e -> searchNearest());
    }

    void chooseFile() {

        try {

            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);

            if(result != JFileChooser.APPROVE_OPTION)
                return;

            File file = chooser.getSelectedFile();

            numbers.clear();
            characters.clear();

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while((line = br.readLine()) != null) {

                String[] tokens = line.split("\\s+");

                for(String t: tokens){
                    try{
                        int num = Integer.parseInt(t.replaceAll("[^0-9-]",""));
                        numbers.add(num);
                    }catch(Exception ex){}
                }

                for(char c: line.toCharArray()){
                    if(Character.isLetter(c))
                        characters.add(c);
                }
            }

            br.close();

            showInsights(file.getName());

        }
        catch(Exception e){
            JOptionPane.showMessageDialog(this,"Error reading file.");
        }
    }

    void showInsights(String filename){

        output.setText("");

        output.append("File Loaded: "+filename+"\n\n");

        output.append("Numbers Found: "+numbers+"\n");
        output.append("Characters Found: "+characters+"\n\n");

        if(!numbers.isEmpty()){

            int max = Collections.max(numbers);
            int min = Collections.min(numbers);

            double avg = numbers.stream().mapToInt(i->i).average().orElse(0);

            output.append("Largest Number: "+max+"\n");
            output.append("Smallest Number: "+min+"\n");
            output.append("Average Number: "+avg+"\n\n");
        }

        if(!characters.isEmpty()){

            Map<Character,Integer> freq = new HashMap<>();

            for(char c: characters)
                freq.put(c,freq.getOrDefault(c,0)+1);

            char most=' ';
            int max=0;

            for(char c: freq.keySet()){
                if(freq.get(c)>max){
                    max=freq.get(c);
                    most=c;
                }
            }

            output.append("Most Frequent Character: "+most+"\n\n");
        }

        output.append("Enter a value below to find nearest match.\n");
    }

    void searchNearest(){

        try{

            String input = inputField.getText();

            if(input.length()==0) return;

            if(Character.isLetter(input.charAt(0))){

                char target = input.charAt(0);
                char nearest = characters.get(0);

                for(char c: characters)
                    if(Math.abs(c-target) < Math.abs(nearest-target))
                        nearest=c;

                output.append("\nNearest Character to '"+target+"' : "+nearest+"\n");
            }
            else{

                int target = Integer.parseInt(input);
                int nearest = numbers.get(0);

                for(int n: numbers)
                    if(Math.abs(n-target) < Math.abs(nearest-target))
                        nearest=n;

                output.append("\nNearest Number to "+target+" : "+nearest+"\n");
            }

        }
        catch(Exception e){
            JOptionPane.showMessageDialog(this,"Invalid input.");
        }
    }

    public static void main(String[] args){

        SwingUtilities.invokeLater(() -> {
            new SmartFileExplorerUI().setVisible(true);
        });

    }
}