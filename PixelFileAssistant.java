import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class PixelFileAssistant extends JFrame {

    JTextArea answerArea;
    JTextField queryField;
    JLabel previewLabel;

    File currentFile;

    List<Integer> numbers = new ArrayList<>();
    List<String> words = new ArrayList<>();

    String fileType="unknown";

    Color pixelBlue = new Color(66,133,244);
    Color pixelGreen = new Color(52,168,83);

    public PixelFileAssistant(){

        setTitle("Pixel File Intelligence Assistant");
        setSize(950,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(header(),BorderLayout.NORTH);
        add(centerPanel(),BorderLayout.CENTER);
        add(controlPanel(),BorderLayout.SOUTH);
    }

    JPanel header(){

        JPanel panel=new JPanel();
        panel.setBackground(pixelBlue);

        JLabel title=new JLabel("📂 Pixel File Intelligence Assistant");
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setForeground(Color.white);

        panel.add(title);

        return panel;
    }

    JPanel centerPanel(){

        JPanel panel=new JPanel(new GridLayout(1,2));

        previewLabel=new JLabel("File Preview",SwingConstants.CENTER);
        previewLabel.setBorder(new EmptyBorder(10,10,10,10));

        answerArea=new JTextArea();
        answerArea.setEditable(false);
        answerArea.setFont(new Font("Consolas",Font.PLAIN,14));

        panel.add(new JScrollPane(previewLabel));
        panel.add(new JScrollPane(answerArea));

        return panel;
    }

    JPanel controlPanel(){

        JPanel panel=new JPanel();

        JButton open=createButton("Open File",pixelGreen);
        JButton ask=createButton("Ask",pixelBlue);

        queryField=new JTextField(20);

        panel.add(open);
        panel.add(new JLabel("Ask about file:"));
        panel.add(queryField);
        panel.add(ask);

        open.addActionListener(e->openFile());
        ask.addActionListener(e->processQuery());

        return panel;
    }

    JButton createButton(String text,Color c){

        JButton b=new JButton(text);
        b.setBackground(c);
        b.setForeground(Color.white);
        b.setFocusPainted(false);

        return b;
    }

    void openFile(){

        JFileChooser chooser=new JFileChooser();
        int result=chooser.showOpenDialog(this);

        if(result!=JFileChooser.APPROVE_OPTION)
            return;

        currentFile=chooser.getSelectedFile();

        numbers.clear();
        words.clear();

        answerArea.setText("");

        String name=currentFile.getName().toLowerCase();

        try{

            if(name.endsWith(".png")||name.endsWith(".jpg")||name.endsWith(".jpeg")){

                fileType="image";

                BufferedImage img=ImageIO.read(currentFile);
                previewLabel.setIcon(new ImageIcon(img));
                previewLabel.setText("");

            }

            else{

                fileType="text";

                previewLabel.setIcon(null);
                previewLabel.setText("Text File Loaded");

                BufferedReader br=new BufferedReader(new FileReader(currentFile));
                String line;

                while((line=br.readLine())!=null){

                    String[] tokens=line.split("\\s+");

                    for(String t:tokens){

                        words.add(t.toLowerCase());

                        try{
                            int n=Integer.parseInt(t.replaceAll("[^0-9-]",""));
                            numbers.add(n);
                        }
                        catch(Exception ignored){}

                    }

                }

                br.close();

            }

            answerArea.append("File loaded successfully\n");

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(this,"Error loading file");

        }
    }

    void processQuery(){

        if(currentFile==null){

            JOptionPane.showMessageDialog(this,"Load a file first");
            return;
        }

        String q=queryField.getText().toLowerCase();

        answerArea.append("\n> "+q+"\n");

        if(q.contains("file type"))
            answerArea.append("File Type: "+fileType+"\n");

        else if(q.contains("file size"))
            answerArea.append("Size: "+currentFile.length()/1024+" KB\n");

        else if(q.contains("what is this file"))
            answerArea.append("Name: "+currentFile.getName()+"\nType: "+fileType+"\n");

        else if(q.contains("how many words"))
            answerArea.append("Word Count: "+words.size()+"\n");

        else if(q.contains("how many numbers"))
            answerArea.append("Numbers Found: "+numbers.size()+"\n");

        else if(q.contains("show numbers"))
            answerArea.append(numbers.toString()+"\n");

        else if(q.contains("average number")){

            if(numbers.isEmpty()){
                answerArea.append("No numbers in file\n");
            }
            else{

                double avg=numbers.stream().mapToInt(i->i).average().orElse(0);
                answerArea.append("Average Number: "+avg+"\n");

            }

        }

        else if(q.contains("most frequent word")){

            Map<String,Integer> freq=new HashMap<>();

            for(String w:words)
                freq.put(w,freq.getOrDefault(w,0)+1);

            String best="";
            int max=0;

            for(String w:freq.keySet())
                if(freq.get(w)>max){
                    best=w;
                    max=freq.get(w);
                }

            answerArea.append("Most Frequent Word: "+best+"\n");

        }

        else
            answerArea.append("I don't understand that question yet.\nTry asking about size, type, words, numbers.\n");

    }

    public static void main(String[] args){

        SwingUtilities.invokeLater(()->{
            new PixelFileAssistant().setVisible(true);
        });

    }

}