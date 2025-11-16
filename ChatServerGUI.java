import java.javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

class ChatMessanger implements ActionListener
{
    JButton bobj;
    JTextField tobj;
    JLabel Messagelabel , Resultlabel;

    public ChatMessanger (String title , int width , int height)
    {
        fobj = new JFrame("title");

        tobj = new JTextField();
        tobj.setBounds(150,50,150,30);

        bobj = new JButton("SEND");
        bobj.setBounds(150,150,100,30);

        Messagelabel = new JLabel("MESSAGE");
        Messagelabel.setBounds(150,200,150,30);

        Resultlabel = new JLabel("");
        Resultlabel.setBounds(150,200,250,30);

        fobj.add(bobj);
        fobj.add(tobj);
        fobj.add(Resultlabel);
        fobj.add(Messagelabel);

        bobj.addActionListener(this);

        
        fobj.setLayout(null);
        fobj.setSize(width , height);

        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void actionPerformed(ActionEvent aobj)
    {
        String Message = mobj.getText();

        if((Message.equals("Hii")))
        {
           Resultlabel.setText("Client says Hii..");
        }
        
    }
} 


    


class ChatServerLoop
{
    public static void main(String A[]) throws Exception 
    {
        ServerSocket ssobj = new ServerSocket(5100);
        System.out.println("Server is waiting at port 5100");

        Socket sobj = ssobj.accept();
        System.out.println("Client request gets accepted sucessfully");

        PrintStream pobj = new PrintStream(sobj.getOutputStream());
        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("-----------------------------------");
        System.out.println("-------Marvellous Server-----------");
        System.out.println("-----------------------------------");

        String str1 = null , str2 = null;

        while ((str1 = bobj1.readLine()) != null)

        {
            System.out.println("Client says :" +str1);
            System.out.println("Enter message for client :");
            str2 = bobj2.readLine();
            pobj.println(str2);
        }
    }

     ChatMessanger cobj = new ChatMessanger("SEND" , 400 , 300 );
}