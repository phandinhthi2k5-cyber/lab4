package vn.edu.eaut.lab4;

import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.io.File;
import java.io.BufferedReader;

public class FileSearchFrame extends JFrame {

    private JButton btnChoose;
    private JButton btnSearch;

    private JTextField txtKeyword;

    private JLabel lblFile;
    private JLabel lblResult;

    private JTextArea txtOutput;

    private File selectedFile;

    public FileSearchFrame() {

        setTitle("Bài 7 - Tìm kiếm từ khóa");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        btnChoose = new JButton("Chọn file");

        btnSearch = new JButton("Tìm kiếm");

        txtKeyword =
                new JTextField();

        lblFile =
                new JLabel("Chưa chọn file");

        lblResult =
                new JLabel("Kết quả: -");

        txtOutput =
                new JTextArea();

        txtOutput.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(txtOutput);

        JPanel top =
                new JPanel(
                        new GridLayout(3, 1, 5, 5)
                );

        JPanel buttons =
                new JPanel(
                        new GridLayout(1, 2, 10, 10)
                );

        buttons.add(btnChoose);
        buttons.add(btnSearch);

        top.add(buttons);
        top.add(lblFile);
        top.add(txtKeyword);

        JPanel bottom =
                new JPanel(
                        new BorderLayout()
                );

        bottom.add(lblResult,
                BorderLayout.NORTH);

        bottom.add(scrollPane,
                BorderLayout.CENTER);

        setLayout(
                new BorderLayout(10, 10)
        );

        add(top, BorderLayout.NORTH);
        add(bottom, BorderLayout.CENTER);

        btnChoose.addActionListener(
                e -> chooseFile()
        );

        btnSearch.addActionListener(
                e -> searchKeyword()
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

    private void searchKeyword() {

        if (selectedFile == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn file!"
            );

            return;
        }

        String keyword =
                txtKeyword.getText().trim();

        if (keyword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập từ khóa!"
            );

            return;
        }

        btnSearch.setEnabled(false);

        txtOutput.setText("");

        lblResult.setText(
                "Đang tìm kiếm..."
        );

        SwingWorker<Integer, String> worker =
                new SwingWorker<>() {

                    @Override
                    protected Integer doInBackground()
                            throws Exception {

                        int count = 0;
                        int lineNumber = 0;

                        try (
                                BufferedReader reader =
                                        Files.newBufferedReader(
                                                selectedFile.toPath(),
                                                StandardCharsets.UTF_8
                                        )
                        ) {

                            String line;

                            while (
                                    (line =
                                            reader.readLine())
                                            != null
                            ) {

                                lineNumber++;

                                if (line.toLowerCase()
                                        .contains(
                                                keyword.toLowerCase()
                                        )) {

                                    count++;

                                    publish(
                                            "Dòng "
                                                    + lineNumber
                                                    + ": "
                                                    + line
                                    );
                                }
                            }
                        }

                        return count;
                    }

                    @Override
                    protected void process(
                            java.util.List<String> chunks) {

                        for (String line : chunks) {

                            txtOutput.append(
                                    line + "\n"
                            );
                        }
                    }

                    @Override
                    protected void done() {

                        try {

                            int count = get();

                            lblResult.setText(
                                    "Tìm thấy "
                                            + count
                                            + " dòng."
                            );

                        } catch (Exception ex) {

                            lblResult.setText(
                                    "Có lỗi khi tìm kiếm!"
                            );
                        }

                        btnSearch.setEnabled(true);
                    }
                };

        worker.execute();
    }
}