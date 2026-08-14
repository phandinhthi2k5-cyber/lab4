package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import javax.swing.SwingUtilities;

public class App extends JFrame {

    public App() {
        setTitle("LAB 4 - SwingWorker - Công nghệ Java");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel(
                "LAB 4 - XỬ LÝ TÁC VỤ NỀN BẰNG SWINGWORKER",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel panel = new JPanel(new GridLayout(10, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton[] buttons = {
                new JButton("Bài 1 - Đồng hồ đếm ngược"),
                new JButton("Bài 2 - Mô phỏng tải dữ liệu"),
                new JButton("Bài 3 - Tổng số nguyên tố"),
                new JButton("Bài 4 - Fibonacci"),
                new JButton("Bài 5 - Đếm dòng file"),
                new JButton("Bài 6 - Hủy tác vụ"),
                new JButton("Bài 7 - Tìm kiếm từ khóa"),
                new JButton("Bài 8 - CSV điểm sinh viên"),
                new JButton("Bài 9 - Tải danh sách sản phẩm"),
                new JButton("Bài 10 - Quản lý sản phẩm CSV")
        };

        buttons[0].addActionListener(e ->
                new CountdownFrame().setVisible(true));

        buttons[1].addActionListener(e ->
                new ProgressDemoFrame().setVisible(true));

        buttons[2].addActionListener(e ->
                new PrimeSumFrame().setVisible(true));

        buttons[3].addActionListener(e ->
                new FibonacciFrame().setVisible(true));

        buttons[4].addActionListener(e ->
                new FileLineCounterFrame().setVisible(true));

        buttons[5].addActionListener(e ->
                new CancelTaskFrame().setVisible(true));

        buttons[6].addActionListener(e ->
                new FileSearchFrame().setVisible(true));

        buttons[7].addActionListener(e ->
                new CsvStudentFrame().setVisible(true));

        buttons[8].addActionListener(e ->
                new ProductLoadFrame().setVisible(true));

        buttons[9].addActionListener(e ->
                new ProductCsvFrame().setVisible(true));

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.PLAIN, 15));
            panel.add(button);
        }

        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new App().setVisible(true)
        );
    }
}