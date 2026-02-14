import javax.swing.*;

public class scrollpane extends JFrame {
    scrollpane() {
        setSize(500, 500);
        setVisible(true);

        String data[][] = { 
            {"101", "amit", "123456"},
            {"102", "sachin", "789456"},
            {"103", "jay", "198456"}
        };
        String column[] = {"ID", "NAME", "SALARY"};
        JTable jt = new JTable(data, column);
        jt.setBounds(30, 40, 400, 300); 
        JScrollPane sp = new JScrollPane(jt); 
        add(sp);
    }

	public static void main(String args[]){
		scrollpane p=new scrollpane();
		
	}
}