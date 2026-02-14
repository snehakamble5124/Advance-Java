import javax.swing.*;

public class progressbar extends JFrame{
int i=0;
JProgressBar jb; // it should be present here so it can be access to whole class
progressbar(){
setSize(250,150);
setLayout(null);
setVisible(true);

jb=new JProgressBar(0,2000);
jb.setBounds(140,40,160,30);
jb.setValue(0);
jb.setStringPainted(true); //used to display the numebr
add(jb);
}
public void iterate(){
	while(i<=2000){
	jb.setValue(i);
	i=i+20;
	try{
		Thread.sleep(150);
	}
	catch(Exception e){}
		
}}
public static void main(String args[]){
progressbar p=new progressbar();
p.iterate();
}
}