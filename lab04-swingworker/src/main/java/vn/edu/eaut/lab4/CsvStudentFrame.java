package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class CsvStudentFrame extends JFrame {

    private JButton btnChoose;
    private JButton btnLoad;

    private JLabel lblFile;
    private JLabel lblAverage;
    private JLabel lblMax;

    private JTable table;

    private DefaultTableModel model;

    private File selectedFile;

    public CsvStudentFrame() {

        setTitle("Bài 8 - Quản lý điểm sinh viên CSV");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnChoose =
                new JButton("Chọn CSV");

        btnLoad =
                new JButton("Đọc dữ liệu");

        lblFile =
                new JLabel("Chưa chọn file");

        lblAverage =
                new JLabel("Điểm trung bình: -");

        lblMax =
                new JLabel("Điểm cao nhất: -");

        model =
                new DefaultTableModel(
                        new String[]{
                                "Mã SV",
                                "Họ tên",
                                "Điểm"
                        }, 0
                );

        table =
                new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel buttons =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        buttons.add(btnChoose);
        buttons.add(btnLoad);

        JPanel top =
                new JPanel(
                        new GridLayout(4, 1, 5, 5)
                );

        top.add(buttons);
        top.add(lblFile);
        top.add(lblAverage);
        top.add(lblMax);

        setLayout(
                new BorderLayout(10, 10)
        );

        add(top, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        btnChoose.addActionListener(
                e -> chooseFile()
        );

        btnLoad.addActionListener(
                e -> loadCSV()
        );
    }

    private void chooseFile() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result ==
                JFileChooser.APPROVE_OPTION) {

            selectedFile =
                    chooser.getSelectedFile();

            lblFile.setText(
                    "File: "
                            + selectedFile.getAbsolutePath()
            );
        }
    }

    private void loadCSV() {

        if (selectedFile == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn file CSV!"
            );

            return;
        }

        btnLoad.setEnabled(false);

        SwingWorker<List<String[]>, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected List<String[]> doInBackground()
                            throws Exception {

                        List<String[]> data =
                                new ArrayList<>();

                        try (
                                BufferedReader reader =
                                        Files.newBufferedReader(
                                                selectedFile.toPath(),
                                                StandardCharsets.UTF_8
                                        )
                        ) {

                            String line;

                            boolean firstLine = true;

                            while (
                                    (line =
                                            reader.readLine())
                                            != null
                            ) {

                                if (firstLine) {

                                    firstLine = false;
                                    continue;
                                }

                                String[] parts =
                                        line.split(",");

                                if (parts.length >= 3) {

                                    data.add(parts);
                                }
                            }
                        }

                        return data;
                    }

                    @Override
                    protected void done() {

                        try {

                            List<String[]> data =
                                    get();

                            model.setRowCount(0);

                            double total = 0;

                            double max = -1;

                            String maxName = "";

                            for (String[] row : data) {

                                String maSV =
                                        row[0].trim();

                                String hoTen =
                                        row[1].trim();

                                double diem =
                                        Double.parseDouble(
                                                row[2].trim()
                                        );

                                model.addRow(
                                        new Object[]{
                                                maSV,
                                                hoTen,
                                                diem
                                        }
                                );

                                total += diem;

                                if (diem > max) {

                                    max = diem;
                                    maxName = hoTen;
                                }
                            }

                            if (!data.isEmpty()) {

                                double average =
                                        total / data.size();

                                lblAverage.setText(
                                        String.format(
                                                "Điểm trung bình: %.2f",
                                                average
                                        )
                                );

                                lblMax.setText(
                                        String.format(
                                                "Điểm cao nhất: %.2f - %s",
                                                max,
                                                maxName
                                        )
                                );
                            }

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    CsvStudentFrame.this,
                                    "Lỗi đọc file CSV:\n"
                                            + ex.getMessage()
                            );
                        }

                        btnLoad.setEnabled(true);
                    }
                };

        worker.execute();
    }
}