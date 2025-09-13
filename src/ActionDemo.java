import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionDemo extends JFrame implements ActionListener {

    JButton btnHello, btnExit;

    public ActionDemo() {
        // สร้างปุ่ม
        btnHello = new JButton("Say Hello");
        btnExit = new JButton("Exit");

        // set ตำแหน่งและขนาดปุ่ม
        btnHello.setBounds(50, 50, 120, 40);
        btnExit.setBounds(200, 50, 120, 40);

        // ผูกปุ่มกับ action listener
        btnHello.addActionListener(this);
        btnExit.addActionListener(this);

        // เพิ่มปุ่มใน frame
        add(btnHello);
        add(btnExit);

        // ตั้งค่าหน้าต่าง
        setSize(400, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // เมธอด actionPerformed
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnHello) {
            JOptionPane.showMessageDialog(this, "Hello, World!");
        } else if (e.getSource() == btnExit) {
            System.exit(0); // ปิดโปรแกรม
        }
    }
}
