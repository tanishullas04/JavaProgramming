package calculator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class User extends JFrame implements ActionListener
{
    JPanel panel;
    JLabel First_Number;
    JLabel Second_Number;
    JLabel Result;
    JLabel status;
    JTextField no1;
    JTextField no2;
    JRadioButton add;
    JRadioButton sub;
    JRadioButton mul;
    JRadioButton div;
    JRadioButton mod;
    JRadioButton clr;
    ButtonGroup bg;
    User()
    {
        panel=new JPanel();
        bg=new ButtonGroup();
        First_Number=new JLabel("First Number:");
        Second_Number=new JLabel("Second Number:");
        Result=new JLabel("Result:");
        status=new JLabel();
        no1=new JTextField(10);
        no2=new JTextField(10);
        First_Number.setBounds(150,50,100,30);
        First_Number.setForeground(Color.WHITE);
        Second_Number.setBounds(150,100,100,30);
        Second_Number.setForeground(Color.WHITE);
        Result.setBounds(150,150,100,30);
        Result.setForeground(Color.WHITE);
        no1.setBounds(280,50,100,30);
        no2.setBounds(280,100,100,30);
        status.setBounds(280,150,200,30);
        status.setForeground(Color.GREEN);
        add=new JRadioButton("Add");
        sub=new JRadioButton("Sub");
        mul=new JRadioButton("Mul");
        div=new JRadioButton("Div");
        mod=new JRadioButton("Mod");
        clr=new JRadioButton("Clr");
        panel.add(First_Number);
        panel.add(Second_Number);
        panel.add(Result);
        panel.add(no1);
        panel.add(no2);
        panel.add(status);
        bg.add(add);
        bg.add(sub);
        bg.add(mul);
        bg.add(mod);
        bg.add(div);
        bg.add(clr);
        add.setBounds(150,200,50,25);
        sub.setBounds(150,230,50,25);
        mul.setBounds(150,260,50,25);
        div.setBounds(300,200,50,25);
        mod.setBounds(300,230,50,25);
        clr.setBounds(300,260,50,25);
        panel.add(add);
        panel.add(sub);
        panel.add(mul);
        panel.add(div);
        panel.add(mod);
        panel.add(clr);
        panel.setBackground(Color.GRAY);
        panel.setLayout(null);
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        mod.addActionListener(this);
        div.addActionListener(this);
        clr.addActionListener(this);
        add(panel);
        setSize(550,400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==add)
        {
            int x=Integer.valueOf(no1.getText());
            int y=Integer.valueOf(no2.getText());
            Integer sum=x+y;
            status.setText(sum.toString());
        }
        if(e.getSource()==sub)
        {
            int x=Integer.valueOf(no1.getText());
            int y=Integer.valueOf(no2.getText());
            Integer diff=x-y;
            status.setText(diff.toString());
        }
        if(e.getSource()==mul)
        {
            int x=Integer.valueOf(no1.getText());
            int y=Integer.valueOf(no2.getText());
            Integer mul=x*y;
            status.setText(mul.toString());
        }
        if(e.getSource()==div)
        {
            int x=Integer.valueOf(no1.getText());
            int y=Integer.valueOf(no2.getText());
            Integer div=x/y;
            status.setText(div.toString());
        }
        if(e.getSource()==mod)
        {
            int x=Integer.valueOf(no1.getText());
            int y=Integer.valueOf(no2.getText());
            Integer mod=x%y;
            status.setText(mod.toString());
        }
        if(e.getSource()==clr)
        {
            status.setText(" ");
            no1.setText(" ");
            no2.setText(" ");
        }
    }
}