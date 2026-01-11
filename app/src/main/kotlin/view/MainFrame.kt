package view

import dao.BukuTamuDao
import model.BukuTamu
import java.awt.*
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date
import javax.swing.*
import javax.swing.table.DefaultTableModel
import javax.swing.SpinnerDateModel

class MainFrame : JFrame("Aplikasi Buku Tamu Digital") {

    private val dao = BukuTamuDao()
    private var selectedId: Int? = null

    // ===== FORM FIELDS =====
    private val tfNama = JTextField()
    private val tfInstansi = JTextField()
    private val tfKeperluan = JTextField()
    private val tfWaktu = JTextField(LocalDateTime.now().toString().replace("T", " ").substring(0, 16))

    private val dateModel = SpinnerDateModel()
    private val spinnerTanggal = JSpinner(dateModel)

    // ===== TABLE =====
    private val tableModel = DefaultTableModel(arrayOf("ID", "Nama", "Instansi", "Keperluan", "Waktu Datang"), 0)
    private val table = JTable(tableModel)

    init {
        UIManager.put("Label.font", Font("Segoe UI", Font.PLAIN, 14))
        UIManager.put("Button.font", Font("Segoe UI", Font.BOLD, 14))
        UIManager.put("TextField.font", Font("Segoe UI", Font.PLAIN, 14))
        UIManager.put("Table.font", Font("Segoe UI", Font.PLAIN, 13))
        UIManager.put("TableHeader.font", Font("Segoe UI", Font.BOLD, 14))

        defaultCloseOperation = EXIT_ON_CLOSE
        setSize(1200, 650)
        setLocationRelativeTo(null)
        layout = BorderLayout(12, 12)
        background = Color(245, 246, 248)

        add(buildHeader(), BorderLayout.NORTH)
        add(buildForm(), BorderLayout.WEST)
        add(buildTable(), BorderLayout.CENTER)

        loadTable()
        isVisible = true
    }

    // ===== HEADER =====
    private fun buildHeader(): JPanel {
        val panel = JPanel(BorderLayout())
        panel.background = Color(33, 150, 243)
        panel.border = BorderFactory.createEmptyBorder(12, 20, 12, 20)

        val title = JLabel("Aplikasi Buku Tamu Digital")
        title.font = Font("Segoe UI", Font.BOLD, 20)
        title.foreground = Color.WHITE

        val subtitle = JLabel("Sistem pencatatan kunjungan tamu")
        subtitle.foreground = Color(230, 230, 230)

        val textPanel = JPanel(GridLayout(2, 1))
        textPanel.isOpaque = false
        textPanel.add(title)
        textPanel.add(subtitle)

        panel.add(textPanel, BorderLayout.WEST)
        panel.add(buildFilter(), BorderLayout.EAST)
        return panel
    }

    // ===== FILTER PANEL =====
    private fun buildFilter(): JPanel {
        val panel = JPanel(FlowLayout(FlowLayout.RIGHT, 8, 0))
        panel.isOpaque = false

        spinnerTanggal.editor = JSpinner.DateEditor(spinnerTanggal, "yyyy-MM-dd")

        val btnFilter = JButton("Filter")
        val btnAll = JButton("Semua")

        btnFilter.addActionListener {
            val date = (spinnerTanggal.value as Date).toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
            loadTable(dao.getByTanggal(date.toString()))
        }

        btnAll.addActionListener { loadTable() }

        panel.add(JLabel("Tanggal:"))
        panel.add(spinnerTanggal)
        panel.add(btnFilter)
        panel.add(btnAll)
        return panel
    }

    // ===== TABLE PANEL =====
    private fun buildTable(): JScrollPane {
        table.rowHeight = 28
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION)
        table.setShowGrid(false)
        table.intercellSpacing = Dimension(0, 0)

        table.selectionModel.addListSelectionListener {
            if (!it.valueIsAdjusting && table.selectedRowCount == 1) {
                val r = table.selectedRow
                selectedId = tableModel.getValueAt(r, 0).toString().toInt()
                tfNama.text = tableModel.getValueAt(r, 1).toString()
                tfInstansi.text = tableModel.getValueAt(r, 2).toString()
                tfKeperluan.text = tableModel.getValueAt(r, 3).toString()
                tfWaktu.text = tableModel.getValueAt(r, 4).toString().substring(0, 16)
            }
        }

        val scrollPane = JScrollPane(table)
        scrollPane.viewport.addMouseListener(object : java.awt.event.MouseAdapter() {
            override fun mousePressed(e: java.awt.event.MouseEvent) {
                table.clearSelection()
                clearForm()
            }
        })
        return scrollPane
    }

    // ===== FORM PANEL =====
    private fun buildForm(): JPanel {
        val panel = JPanel(GridBagLayout())
        panel.border = BorderFactory.createTitledBorder("Form Buku Tamu")
        panel.preferredSize = Dimension(360, 0)
        panel.background = Color(250, 250, 250)

        val gbc = GridBagConstraints().apply {
            insets = Insets(10, 12, 10, 12)
            fill = GridBagConstraints.HORIZONTAL
            anchor = GridBagConstraints.WEST
        }

        fun addField(row: Int, labelText: String, field: JTextField, placeholder: String = "") {
            gbc.gridx = 0
            gbc.gridy = row
            gbc.weightx = 0.0
            val label = JLabel(labelText)
            label.horizontalAlignment = JLabel.LEFT
            panel.add(label, gbc)

            gbc.gridx = 1
            gbc.weightx = 1.0
            field.preferredSize = Dimension(0, 32)
            field.toolTipText = placeholder
            panel.add(field, gbc)
        }

        addField(0, "Nama", tfNama, "Masukkan nama tamu")
        addField(1, "Instansi", tfInstansi, "Masukkan instansi/organisasi")
        addField(2, "Keperluan", tfKeperluan, "Masukkan keperluan kunjungan")
        addField(3, "Waktu Datang", tfWaktu, "yyyy-MM-dd HH:mm")

        // ===== BUTTONS =====
        val btnSimpan = JButton("Simpan")
        btnSimpan.background = Color(33, 150, 243)
        btnSimpan.foreground = Color.WHITE
        val btnUpdate = JButton("Update")
        val btnHapus = JButton("Hapus")
        val btnReset = JButton("Reset")

        val buttonPanel = JPanel(GridLayout(2, 2, 8, 8))
        buttonPanel.add(btnSimpan)
        buttonPanel.add(btnUpdate)
        buttonPanel.add(btnHapus)
        buttonPanel.add(btnReset)

        gbc.gridx = 0
        gbc.gridy = 4
        gbc.gridwidth = 2
        gbc.weightx = 1.0
        gbc.insets = Insets(12, 12, 12, 12)
        panel.add(buttonPanel, gbc)

        // ===== ACTIONS =====
        btnSimpan.addActionListener {
            dao.insert(
                BukuTamu(
                    0,
                    tfNama.text,
                    tfInstansi.text,
                    tfKeperluan.text,
                    LocalDateTime.parse(tfWaktu.text.replace(" ", "T"))
                )
            )
            loadTable()
            clearForm()
        }

        btnUpdate.addActionListener {
            if (selectedId == null) return@addActionListener
            dao.update(
                BukuTamu(
                    selectedId!!,
                    tfNama.text,
                    tfInstansi.text,
                    tfKeperluan.text,
                    LocalDateTime.parse(tfWaktu.text.replace(" ", "T"))
                )
            )
            loadTable()
            clearForm()
        }

        btnHapus.addActionListener {
            if (table.selectedRowCount == 0) return@addActionListener
            val confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
            )
            if (confirm == JOptionPane.YES_OPTION) {
                for (r in table.selectedRows) {
                    dao.delete(tableModel.getValueAt(r, 0).toString().toInt())
                }
                loadTable()
                clearForm()
            }
        }

        btnReset.addActionListener {
            table.clearSelection()
            clearForm()
            loadTable()
        }

        return panel
    }

    private fun loadTable(data: List<BukuTamu> = dao.getAll()) {
        tableModel.setRowCount(0)
        for (b in data) {
            tableModel.addRow(arrayOf(b.id, b.nama, b.instansi, b.keperluan, b.waktuDatang.toString().replace("T", " ")))
        }
    }

    private fun clearForm() {
        selectedId = null
        tfNama.text = ""
        tfInstansi.text = ""
        tfKeperluan.text = ""
        tfWaktu.text = LocalDateTime.now().toString().replace("T", " ").substring(0, 16)
    }
}

