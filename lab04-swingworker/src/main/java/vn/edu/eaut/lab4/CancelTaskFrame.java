package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;

public class CancelTaskFrame extends JFrame {

    private JButton btnStart;
    private JButton btnCancel;

    private JProgressBar progressBar;

    private JLabel lblStatus;

    private SwingWorker<Void, Void> worker;

    public CancelTaskFrame() {

        setTitle("Bài 6 - Hủy tác vụ");
        setSize(500, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnStart = new JButton("Bắt đầu");

        btnCancel = new JButton("Hủy");
        btnCancel.setEnabled(false);

        progressBar =
                new JProgressBar(0, 100);

        progressBar.setStringPainted(true);

        lblStatus =
                new JLabel(
                        "Chưa chạy",
                        SwingConstants.CENTER
                );

        JPanel buttons =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        buttons.add(btnStart);
        buttons.add(btnCancel);

        JPanel panel =
                new JPanel(
                        new GridLayout(3, 1, 10, 10)
                );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        30, 30, 30, 30
                )
        );

        panel.add(buttons);
        panel.add(progressBar);
        panel.add(lblStatus);

        add(panel);

        btnStart.addActionListener(
                e -> startTask()
        );

        btnCancel.addActionListener(
                e -> cancelTask()
        );
    }

    private void startTask() {

        btnStart.setEnabled(false);
        btnCancel.setEnabled(true);

        progressBar.setValue(0);

        lblStatus.setText(
                "Đang xử lý..."
        );

        worker =
                new SwingWorker<>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        for (int i = 0;
                             i <= 100;
                             i++) {

                            if (isCancelled()) {
                                return null;
                            }

                            setProgress(i);

                            Thread.sleep(100);
                        }

                        return null;
                    }

                    @Override
                    protected void done() {

                        if (isCancelled()) {

                            lblStatus.setText(
                                    "Đã hủy tác vụ!"
                            );

                        } else {

                            progressBar.setValue(100);

                            lblStatus.setText(
                                    "Hoàn thành!"
                            );
                        }

                        btnStart.setEnabled(true);
                        btnCancel.setEnabled(false);
                    }
                };

        worker.addPropertyChangeListener(evt -> {

            if ("progress".equals(
                    evt.getPropertyName())) {

                progressBar.setValue(
                        (int) evt.getNewValue()
                );
            }
        });

        worker.execute();
    }

    private void cancelTask() {

        if (worker != null &&
                !worker.isDone()) {

            worker.cancel(true);
        }
    }
}