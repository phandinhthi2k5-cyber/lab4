package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductLoadFrame extends JFrame {

    private JButton btnLoad;

    private JProgressBar progressBar;

    private JLabel lblStatus;

    private JTable table;

    private DefaultTableModel model;

    public ProductLoadFrame() {

        setTitle("Bài 9 - Tải danh sách sản phẩm");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnLoad =
                new JButton("Tải sản phẩm");

        progressBar =
                new JProgressBar(0, 100);

        progressBar.setStringPainted(true);

        lblStatus =
                new JLabel(
                        "Chưa tải sản phẩm",
                        SwingConstants.CENTER
                );

        model =
                new DefaultTableModel(
                        new String[]{
                                "Mã SP",
                                "Tên SP",
                                "Đơn giá"
                        }, 0
                );

        table =
                new JTable(model);

        JPanel top =
                new JPanel(
                        new GridLayout(3, 1, 5, 5)
                );

        top.add(btnLoad);
        top.add(progressBar);
        top.add(lblStatus);

        add(
                top,
                BorderLayout.NORTH
        );

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        btnLoad.addActionListener(
                e -> loadProducts()
        );
    }

    private void loadProducts() {

        btnLoad.setEnabled(false);

        model.setRowCount(0);

        progressBar.setValue(0);

        lblStatus.setText(
                "Đang tải sản phẩm..."
        );

        SwingWorker<Void, Object[]> worker =
                new SwingWorker<>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        Object[][] products = {

                                {
                                        "SP01",
                                        "Bàn phím",
                                        250000
                                },

                                {
                                        "SP02",
                                        "Chuột",
                                        150000
                                },

                                {
                                        "SP03",
                                        "Màn hình",
                                        2500000
                                },

                                {
                                        "SP04",
                                        "Tai nghe",
                                        500000
                                },

                                {
                                        "SP05",
                                        "Webcam",
                                        750000
                                }
                        };

                        for (int i = 0;
                             i < products.length;
                             i++) {

                            Thread.sleep(1500);

                            publish(products[i]);

                            int progress =
                                    (i + 1)
                                            * 100
                                            / products.length;

                            setProgress(progress);
                        }

                        return null;
                    }

                    @Override
                    protected void process(
                            java.util.List<Object[]> chunks) {

                        for (Object[] product : chunks) {

                            model.addRow(product);
                        }
                    }

                    @Override
                    protected void done() {

                        progressBar.setValue(100);

                        lblStatus.setText(
                                "Tải sản phẩm hoàn tất!"
                        );

                        btnLoad.setEnabled(true);
                    }
                };

        worker.addPropertyChangeListener(evt -> {

            if ("progress".equals(
                    evt.getPropertyName())) {

                progressBar.setValue(
                        (int) evt.getNewValue()
                );

                lblStatus.setText(
                        "Đang tải: "
                                + evt.getNewValue()
                                + "%"
                );
            }
        });

        worker.execute();
    }
}