import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
public class Jtreedemo {
	Jtreedemo(){
		JFrame jf=new JFrame();
		jf.setSize(500,500);
		jf.setVisible(true);
		jf.setTitle("tree demo");
		
		DefaultMutableTreeNode india=new DefaultMutableTreeNode("India");
		DefaultMutableTreeNode maharashtra=new DefaultMutableTreeNode("Maharashtra");
		DefaultMutableTreeNode andrapradesh=new DefaultMutableTreeNode("Andrapradesh");

		india.add(maharashtra);
		india.add(andrapradesh);
		
		DefaultMutableTreeNode mumbai=new DefaultMutableTreeNode("MUMBAI");
		DefaultMutableTreeNode pune=new DefaultMutableTreeNode("PUNE");
		DefaultMutableTreeNode nashik=new DefaultMutableTreeNode("NASHIK");
		maharashtra.add(mumbai);
		maharashtra.add(pune);
		maharashtra.add(nashik);
		
		DefaultMutableTreeNode hyderabad=new DefaultMutableTreeNode("HYDERABAD");
		DefaultMutableTreeNode tirupati=new DefaultMutableTreeNode("TIRUPATI");
		DefaultMutableTreeNode renigunta=new DefaultMutableTreeNode("RENIGUNTA");
		andrapradesh.add(hyderabad);
		andrapradesh.add(tirupati);
		andrapradesh.add(renigunta);
		
		
		JTree jt=new JTree(india);
		jf.add(jt);
		
	}
	public static void main(String args[]){
		new Jtreedemo();
}}

