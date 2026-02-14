import java.awt.*;
import javax.swing.*;
public class tabbedpane extends JFrame{
	JProgressBar jb;
	tabbedpane(){
		setSize(500,500);
		setVisible(true);
		setTitle("project2");
		setLayout(new FlowLayout());
		
		JTabbedPane tp=new JTabbedPane();
		tp.setBounds(50,50,250,200);
        JPanel p1=new JPanel();
		JPanel p2=new JPanel();
		JPanel p3=new JPanel();
		p1.add(new JLabel("this the first page"));
		p2.add(new JLabel("this the second page"));
		p3.add(new JLabel("this the third page"));
		this.add(tp);
		tp.add("first",p1);
		tp.add("second",p2);
		tp.add("third",p3);
	}
		public static void main(String args[]){
			tabbedpane p=new tabbedpane();
			//p.iterate();
	}
}