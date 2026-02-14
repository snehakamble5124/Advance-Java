import java.awt.*;

public class form extends Frame {

    public form() {

        setTitle("Registration Form");
        setSize(600,550);
        setLayout(null);
        setVisible(true);

        setBackground(new Color(230, 245, 255));

        MenuBar mb = new MenuBar();

        Menu file = new Menu("File");
        Menu edit = new Menu("Edit");

        file.add("New");
        file.add("Save");
        file.add("Exit");

        edit.add("Cut");
        edit.add("Copy");
        edit.add("Paste");

        mb.add(file);
        mb.add(edit);

        setMenuBar(mb);

        Label title = new Label("User Registration");
        title.setBounds(230,50,150,30);
        add(title);

        Label name = new Label("Name:");
        name.setBounds(100,100,100,30);
        add(name);

        TextField tname = new TextField();
        tname.setBounds(200,100,200,30);
        add(tname);

        Label email = new Label("Email:");
        email.setBounds(100,150,100,30);
        add(email);

        TextField temail = new TextField();
        temail.setBounds(200,150,200,30);
        add(temail);

        Label pass = new Label("Password:");
        pass.setBounds(100,200,100,30);
        add(pass);

        TextField tpass = new TextField();
        tpass.setEchoChar('*');
        tpass.setBounds(200,200,200,30);
        add(tpass);

        Label gender = new Label("Gender:");
        gender.setBounds(100,250,100,30);
        add(gender);

        CheckboxGroup bg = new CheckboxGroup();

        Checkbox male = new Checkbox("Male", false, bg);
        male.setBounds(200,250,70,30);
        add(male);

        Checkbox female = new Checkbox("Female", false, bg);
        female.setBounds(280,250,80,30);
        add(female);

        Label course = new Label("Course:");
        course.setBounds(100,300,100,30);
        add(course);

        Choice c = new Choice();
        c.add("Java");
        c.add("Python");
        c.add("C++");
        c.add("Web Development");
        c.setBounds(200,300,150,30);
        add(c);

        Label address = new Label("Address:");
        address.setBounds(100,340,100,30);
        add(address);

        TextArea ta = new TextArea();
        ta.setBounds(200,340,200,60);
        add(ta);

        Label hobbies = new Label("Hobbies:");
        hobbies.setBounds(100,420,100,30);
        add(hobbies);

        Checkbox h1 = new Checkbox("Reading");
        h1.setBounds(200,420,80,30);
        add(h1);

        Checkbox h2 = new Checkbox("Coding");
        h2.setBounds(290,420,80,30);
        add(h2);

        Button register = new Button("Register");
        register.setBounds(250,470,100,30);
        add(register);
    }

    public static void main(String[] args) {
        new form();
    }
}
