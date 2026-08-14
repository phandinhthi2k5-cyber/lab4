package vn.edu.eaut.lab4;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class ProductCsvFrame extends JFrame {

    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSave;
    private JButton btnLoad;

    private JTable table;

    private DefaultTableModel model;

    private File csvFile;

    public ProductCsvFrame() {

        setTitle("Bài 10 - Quản lý sản phẩm CSV");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        txtMa = new JTextField();
        txtTen = new JTextField();
        txtGia = new JTextField();

        btnAdd =
                new JButton("Thêm");

        btnUpdate =
                new JButton("Sửa");

        btnDelete =
                new JButton("Xóa");

        btnSave =
                new JButton("Lưu CSV");

        btnLoad =
                new JButton("Đọc CSV");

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

        // FORM
        JPanel form =
                new JPanel(
                        new GridLayout(3, 2, 10, 10)
                );

        form.setBorder(
                BorderFactory.createTitledBorder(
                        "Thông tin sản phẩm"
                )
        );

        form.add(
                new JLabel("Mã sản phẩm:")
        );

        form.add(txtMa);

        form.add(
                new JLabel("Tên sản phẩm:")
        );

        form.add(txtTen);

        form.add(
                new JLabel("Đơn giá:")
        );

        form.add(txtGia);

        // BUTTON
        JPanel buttons =
                new JPanel(
                        new GridLayout(1, 5, 10, 10)
                );

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnSave);
        buttons.add(btnLoad);

        JPanel top =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        top.add(
                form,
                BorderLayout.CENTER
        );

        top.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(
                top,
                BorderLayout.NORTH
        );

        add(
                new JScrollPane(table),
                BorderLayout.CENTER
        );

        // EVENTS

        btnAdd.addActionListener(
                e -> addProduct()
        );

        btnUpdate.addActionListener(
                e -> updateProduct()
        );

        btnDelete.addActionListener(
                e -> deleteProduct()
        );

        btnSave.addActionListener(
                e -> saveCSV()
        );

        btnLoad.addActionListener(
                e -> loadCSV()
        );

        table.getSelectionModel()
                .addListSelectionListener(
                        e -> fillForm()
                );
    }

    private boolean validateInput() {

        if (txtMa.getText().trim().isEmpty()
                || txtTen.getText().trim().isEmpty()
                || txtGia.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin!"
            );

            return false;
        }

        try {

            Double.parseDouble(
                    txtGia.getText().trim()
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Đơn giá phải là số!"
            );

            return false;
        }

        return true;
    }

    private void addProduct() {

        if (!validateInput())
            return;

        model.addRow(
                new Object[]{
                        txtMa.getText().trim(),
                        txtTen.getText().trim(),
                        Double.parseDouble(
                                txtGia.getText().trim()
                        )
                }
        );

        clearForm();
    }

    private void updateProduct() {

        int row =
                table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn sản phẩm cần sửa!"
            );

            return;
        }

        if (!validateInput())
            return;

        model.setValueAt(
                txtMa.getText().trim(),
                row,
                0
        );

        model.setValueAt(
                txtTen.getText().trim(),
                row,
                1
        );

        model.setValueAt(
                Double.parseDouble(
                        txtGia.getText().trim()
                ),
                row,
                2
        );

        clearForm();
    }

    private void deleteProduct() {

        int row =
                table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn sản phẩm cần xóa!"
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc muốn xóa?",
                        "Xác nhận",
                        JOptionPane.YES_NO_OPTION
                );

        if (confirm ==
                JOptionPane.YES_OPTION) {

            model.removeRow(row);

            clearForm();
        }
    }

    private void fillForm() {

        int row =
                table.getSelectedRow();

        if (row == -1)
            return;

        txtMa.setText(
                model.getValueAt(row, 0)
                        .toString()
        );

        txtTen.setText(
                model.getValueAt(row, 1)
                        .toString()
        );

        txtGia.setText(
                model.getValueAt(row, 2)
                        .toString()
        );
    }

    private void clearForm() {

        txtMa.setText("");
        txtTen.setText("");
        txtGia.setText("");

        table.clearSelection();
    }

    private void saveCSV() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showSaveDialog(this);

        if (result !=
                JFileChooser.APPROVE_OPTION) {

            return;
        }

        csvFile =
                chooser.getSelectedFile();

        btnSave.setEnabled(false);

        SwingWorker<Void, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected Void doInBackground()
                            throws Exception {

                        try (
                                BufferedWriter writer =
                                        Files.newBufferedWriter(
                                                csvFile.toPath(),
                                                StandardCharsets.UTF_8
                                        )
                        ) {

                            writer.write(
                                    "MaSP,TenSP,DonGia"
                            );

                            writer.newLine();

                            for (int i = 0;
                                 i < model.getRowCount();
                                 i++) {

                                String ma =
                                        model.getValueAt(
                                                i, 0
                                        ).toString();

                                String ten =
                                        model.getValueAt(
                                                i, 1
                                        ).toString();

                                String gia =
                                        model.getValueAt(
                                                i, 2
                                        ).toString();

                                writer.write(
                                        ma + ","
                                                + ten + ","
                                                + gia
                                );

                                writer.newLine();
                            }
                        }

                        return null;
                    }

                    @Override
                    protected void done() {

                        btnSave.setEnabled(true);

                        try {

                            get();

                            JOptionPane.showMessageDialog(
                                    ProductCsvFrame.this,
                                    "Lưu CSV thành công!"
                            );

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    ProductCsvFrame.this,
                                    "Lỗi khi lưu CSV:\n"
                                            + ex.getMessage()
                            );
                        }
                    }
                };

        worker.execute();
    }

    private void loadCSV() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result !=
                JFileChooser.APPROVE_OPTION) {

            return;
        }

        csvFile =
                chooser.getSelectedFile();

        btnLoad.setEnabled(false);

        SwingWorker<List<String[]>, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected List<String[]> doInBackground()
                            throws Exception {

                        return Files.readAllLines(
                                        csvFile.toPath(),
                                        StandardCharsets.UTF_8
                                )
                                .stream()
                                .skip(1)
                                .map(line ->
                                        line.split(","))
                                .toList();
                    }

                    @Override
                    protected void done() {

                        try {

                            List<String[]> data =
                                    get();

                            model.setRowCount(0);

                            for (String[] row : data) {

                                if (row.length >= 3) {

                                    model.addRow(
                                            new Object[]{
                                                    row[0],
                                                    row[1],
                                                    Double.parseDouble(
                                                            row[2]
                                                    )
                                            }
                                    );
                                }
                            }

                            JOptionPane.showMessageDialog(
                                    ProductCsvFrame.this,
                                    "Đọc CSV thành công!"
                            );

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    ProductCsvFrame.this,
                                    "Lỗi đọc CSV:\n"
                                            + ex.getMessage()
                            );
                        }

                        btnLoad.setEnabled(true);
                    }
                };

        worker.execute();
    }
}