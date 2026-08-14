package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CountdownFrame extends JFrame {

    private JTextField txtSeconds;
    private JButton btnStart;
    private JLabel lblTime;

    public CountdownFrame() {
        setTitle("Bài 1 - Đồng hồ đếm ngược");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        txtSeconds = new JTextField();
        btnStart = new JButton("Bắt đầu");
        lblTime = new JLabel("Thời gian còn lại: -", SwingConstants.CENTER);

        lblTime.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        inputPanel.add(new JLabel("Nhập số giây:"), BorderLayout.WEST);
        inputPanel.add(txtSeconds, BorderLayout.CENTER);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(inputPanel);
        panel.add(btnStart);
        panel.add(lblTime);

        add(panel);

        btnStart.addActionListener(e -> startCountdown());
    }

    private void startCountdown() {

        int seconds;

        try {
            seconds = Integer.parseInt(txtSeconds.getText().trim());

            if (seconds <= 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Số giây phải lớn hơn 0!"
                );
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập số nguyên hợp lệ!"
            );
            return;
        }

        btnStart.setEnabled(false);

        int finalSeconds = seconds;

        SwingWorker<Void, Integer> worker = new SwingWorker<>() {

            @Override
            protected Void doInBackground() throws Exception {

                for (int i = finalSeconds; i >= 0; i--) {

                    publish(i);

                    Thread.sleep(1000);
                }

                return null;
            }

            @Override
            protected void process(List<Integer> chunks) {

                int value = chunks.get(chunks.size() - 1);

                lblTime.setText(
                        "Thời gian còn lại: " + value + " giây"
                );
            }

            @Override
            protected void done() {

                btnStart.setEnabled(true);

                JOptionPane.showMessageDialog(
                        CountdownFrame.this,
                        "Đếm ngược hoàn thành!"
                );
            }
        };

        worker.execute();
    }
}