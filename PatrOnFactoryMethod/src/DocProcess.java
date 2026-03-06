import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;

public class DocProcess extends JFrame {

    private static final Color BG_MAIN       = new Color(245, 247, 250);
    private static final Color BG_CARD       = new Color(255, 255, 255);
    private static final Color BG_INPUT      = new Color(248, 250, 252);
    private static final Color BG_HEADER     = new Color(255, 255, 255);
    private static final Color ACCENT_BLUE   = new Color(37,  99,  235);
    private static final Color ACCENT_TEAL   = new Color(20,  184, 166);
    private static final Color ACCENT_INDIGO = new Color(99,  102, 241);
    private static final Color ACCENT_SLATE  = new Color(100, 116, 139);
    private static final Color ACCENT_GREEN  = new Color(22,  163, 74);
    private static final Color ACCENT_RED    = new Color(220, 38,  38);
    private static final Color TEXT_DARK     = new Color(15,  23,  42);
    private static final Color TEXT_MUTED    = new Color(100, 116, 139);
    private static final Color BORDER_COLOR  = new Color(226, 232, 240);
    private static final Color ROW_ALT       = new Color(248, 250, 252);

    private static final String[] COUNTRIES = {"Colombia", "Mexico", "Argentina", "Chile"};
    private static final String[] DOC_TYPES = {
            "Factura Electronica", "Contrato Legal", "Reporte Financiero",
            "Certificado Digital", "Declaracion Tributaria"
    };
    private static final String[] FORMATS = {
            ".pdf", ".doc", ".docx", ".md", ".csv", ".txt", ".xlsx", ".xml"
    };
    private static final String[] TABLE_HEADERS = {
            "Hora", "Pais", "Tipo de Documento", "Archivo", "Formato", "Estado", "Resultado"
    };

    private final BatchProcessor    batchProcessor = new BatchProcessor();
    private final DefaultTableModel tableModel     = buildTableModel();
    private       int totalProcessed = 0;
    private       int totalSuccess   = 0;

    private final JComboBox<String> cbCountry  = styledCombo(COUNTRIES);
    private final JComboBox<String> cbDocType  = styledCombo(DOC_TYPES);
    private final JComboBox<String> cbFormat   = styledCombo(FORMATS);
    private final JTextField        tfFileName = styledField("nombre_documento");
    private final JLabel            lblStatus  = new JLabel(" ");
    private final JLabel            lblStats   = statsLabel();

    public DocProcess() {
        setTitle("DocProcess Pro — Sistema de Procesamiento de Documentos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1300, 840);
        setMinimumSize(new Dimension(1100, 700));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_MAIN);
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(BG_HEADER);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(BORDER_COLOR);
                g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(14, 28, 14, 28));

        JLabel logo = new JLabel("DocProcess Pro");
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setForeground(ACCENT_BLUE);

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        left.setOpaque(false);
        left.add(logo);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        right.setOpaque(false);
        for (String tag : new String[]{"Colombia", "Mexico", "Argentina", "Chile"}) {
            JLabel lbl = new JLabel(tag);
            lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
            lbl.setForeground(TEXT_MUTED);
            right.add(lbl);
        }

        p.add(left,  BorderLayout.WEST);
        p.add(right, BorderLayout.EAST);
        return p;
    }

    private JPanel buildCenter() {
        JPanel p = new JPanel(new BorderLayout(0, 14));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(18, 22, 0, 22));
        p.add(buildControlRow(), BorderLayout.NORTH);
        p.add(buildTablePanel(), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildControlRow() {
        JPanel row = new JPanel(new GridLayout(1, 2, 14, 0));
        row.setOpaque(false);
        row.add(buildSingleCard());
        row.add(buildBatchCard());
        return row;
    }

    private JPanel buildSingleCard() {
        JPanel card = card("Procesamiento Individual");

        JPanel grid = new JPanel(new GridLayout(1, 4, 10, 0));
        grid.setOpaque(false);
        grid.add(labeled("Pais",               cbCountry));
        grid.add(labeled("Tipo de Documento",  cbDocType));
        grid.add(labeled("Formato",            cbFormat));
        grid.add(labeled("Nombre del Archivo", tfFileName));

        JButton btn = accentButton("Procesar Documento", ACCENT_BLUE);
        btn.addActionListener(e -> processSingle());

        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel actionRow = new JPanel(new BorderLayout(10, 0));
        actionRow.setOpaque(false);
        actionRow.add(btn,       BorderLayout.WEST);
        actionRow.add(lblStatus, BorderLayout.CENTER);

        JPanel body = new JPanel(new BorderLayout(0, 10));
        body.setOpaque(false);
        body.add(grid,      BorderLayout.NORTH);
        body.add(actionRow, BorderLayout.SOUTH);

        card.add(body, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildBatchCard() {
        JPanel card = card("Procesamiento por Lotes");

        JButton btn5   = accentButton("5 documentos",  ACCENT_TEAL);
        JButton btn10  = accentButton("10 documentos", ACCENT_INDIGO);
        JButton btnClr = accentButton("Limpiar tabla", ACCENT_SLATE);

        btn5  .addActionListener(e -> runBatchDemo(5));
        btn10 .addActionListener(e -> runBatchDemo(10));
        btnClr.addActionListener(e -> clearTable());

        JPanel btnRow = new JPanel(new GridLayout(1, 3, 10, 0));
        btnRow.setOpaque(false);
        btnRow.add(btn5);
        btnRow.add(btn10);
        btnRow.add(btnClr);

        JLabel hint = new JLabel("Genera documentos aleatorios de los 4 paises para pruebas del sistema.");
        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(TEXT_MUTED);
        hint.setBorder(new EmptyBorder(8, 0, 0, 0));

        JPanel body = new JPanel(new BorderLayout(0, 0));
        body.setOpaque(false);
        body.add(btnRow, BorderLayout.NORTH);
        body.add(hint,   BorderLayout.SOUTH);

        card.add(body, BorderLayout.CENTER);
        return card;
    }

    private JScrollPane buildTablePanel() {
        JTable table = new JTable(tableModel);
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_DARK);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setRowHeight(28);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT_DARK);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);

        JTableHeader header = table.getTableHeader();
        header.setBackground(new Color(241, 245, 249));
        header.setForeground(ACCENT_BLUE);
        header.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.setPreferredSize(new Dimension(0, 34));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        int[] widths = {130, 85, 170, 180, 65, 80, 0};
        for (int i = 0; i < widths.length; i++)
            if (widths[i] > 0)
                table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        table.setDefaultRenderer(Object.class, new ZebraRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(new StatusRenderer());

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(BG_CARD);
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        return scroll;
    }

    private JPanel buildFooter() {
        JPanel p = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(new Color(248, 250, 252));
                g.fillRect(0, 0, getWidth(), getHeight());
                g.setColor(BORDER_COLOR);
                ((Graphics2D) g).drawLine(0, 0, getWidth(), 0);
            }
        };
        p.setBorder(new EmptyBorder(10, 24, 10, 24));

        JLabel copy = new JLabel("DocProcess Pro  |  Patron Factory Method  |  Taller Patrones de Software");
        copy.setFont(new Font("SansSerif", Font.PLAIN, 11));
        copy.setForeground(new Color(203, 213, 225));

        p.add(lblStats, BorderLayout.WEST);
        p.add(copy,     BorderLayout.EAST);
        return p;
    }

    private void processSingle() {
        String country  = (String) cbCountry.getSelectedItem();
        String docType  = (String) cbDocType.getSelectedItem();
        String format   = (String) cbFormat.getSelectedItem();
        String fileName = tfFileName.getText().trim();

        if (fileName.isEmpty()) {
            lblStatus.setText("  Ingrese un nombre de archivo");
            lblStatus.setForeground(ACCENT_RED);
            return;
        }

        if (!fileName.contains(".")) fileName += format;

        DocumentProcessorFactory factory = batchProcessor.getFactory(country);
        ProcessingResult result = factory.processDocument(docType, fileName, format);

        appendRow(result);
        updateStats(result.isSuccess());

        lblStatus.setText(result.isSuccess() ? "  Procesado correctamente" : "  Error en el procesamiento");
        lblStatus.setForeground(result.isSuccess() ? ACCENT_GREEN : ACCENT_RED);
    }

    private void runBatchDemo(int count) {
        Random rnd = new Random();
        List<BatchDocument> docs = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            String country  = COUNTRIES[rnd.nextInt(COUNTRIES.length)];
            String docType  = DOC_TYPES [rnd.nextInt(DOC_TYPES.length)];
            String format   = FORMATS   [rnd.nextInt(FORMATS.length)];
            String fileName = "doc_" + (1000 + rnd.nextInt(9000)) + format;
            docs.add(new BatchDocument(country, docType, fileName, format));
        }

        List<ProcessingResult> results = batchProcessor.processBatch(docs);
        for (ProcessingResult r : results) {
            appendRow(r);
            updateStats(r.isSuccess());
        }
    }

    private void clearTable() {
        tableModel.setRowCount(0);
        totalProcessed = 0;
        totalSuccess   = 0;
        refreshStats();
        lblStatus.setText(" ");
    }

    private void appendRow(ProcessingResult r) {
        tableModel.addRow(new Object[]{
                r.getTimestamp(),
                r.getCountry(),
                r.getDocumentType(),
                r.getFileName(),
                r.getFormat(),
                r.isSuccess() ? "EXITOSO" : "ERROR",
                r.getMessage()
        });
        int last = tableModel.getRowCount() - 1;
        for (Component c : ((JPanel) getContentPane().getComponent(1)).getComponents()) {
            if (c instanceof JScrollPane) {
                JTable tbl = (JTable) ((JScrollPane) c).getViewport().getView();
                tbl.scrollRectToVisible(tbl.getCellRect(last, 0, true));
                break;
            }
        }
    }

    private DefaultTableModel buildTableModel() {
        return new DefaultTableModel(TABLE_HEADERS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    private void updateStats(boolean success) {
        totalProcessed++;
        if (success) totalSuccess++;
        refreshStats();
    }

    private void refreshStats() {
        int errors = totalProcessed - totalSuccess;
        lblStats.setText(
                "Procesados: " + totalProcessed +
                        "   Exitosos: " + totalSuccess +
                        "   Errores: " + errors);
        lblStats.setForeground(errors > 0 ? new Color(234, 88, 12) : ACCENT_GREEN);
    }

    private JPanel card(String title) {
        JPanel p = new JPanel(new BorderLayout(0, 10)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
                g2.setColor(BORDER_COLOR);
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 12, 12));
            }
        };
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel lbl = new JLabel(title);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        lbl.setForeground(TEXT_DARK);
        lbl.setBorder(new EmptyBorder(0, 0, 2, 0));
        p.add(lbl, BorderLayout.NORTH);
        return p;
    }

    private JPanel labeled(String text, JComponent comp) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setOpaque(false);
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        lbl.setForeground(TEXT_MUTED);
        p.add(lbl,  BorderLayout.NORTH);
        p.add(comp, BorderLayout.CENTER);
        return p;
    }

    private JComboBox<String> styledCombo(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(BG_INPUT);
        cb.setForeground(TEXT_DARK);
        cb.setFont(new Font("SansSerif", Font.PLAIN, 13));
        cb.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        cb.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> l, Object v, int i, boolean sel, boolean foc) {
                super.getListCellRendererComponent(l, v, i, sel, foc);
                setBackground(sel ? new Color(219, 234, 254) : BG_INPUT);
                setForeground(TEXT_DARK);
                setBorder(new EmptyBorder(4, 10, 4, 10));
                return this;
            }
        });
        return cb;
    }

    private JTextField styledField(String placeholder) {
        JTextField tf = new JTextField(placeholder);
        tf.setBackground(BG_INPUT);
        tf.setForeground(TEXT_DARK);
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(4, 10, 4, 10)));
        tf.setCaretColor(ACCENT_BLUE);
        return tf;
    }

    private JButton accentButton(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color base = getModel().isPressed()  ? color.darker()   :
                        getModel().isRollover() ? color.brighter() : color;
                g2.setColor(base);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 8, 8));
                super.paintComponent(g);
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        return btn;
    }

    private JLabel statsLabel() {
        JLabel lbl = new JLabel("Procesados: 0   Exitosos: 0   Errores: 0");
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lbl.setForeground(TEXT_MUTED);
        return lbl;
    }

    class ZebraRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(
                JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            super.getTableCellRendererComponent(t, v, sel, foc, r, c);
            setBackground(sel ? new Color(219, 234, 254) :
                    r % 2 == 0 ? BG_CARD : ROW_ALT);
            setForeground(TEXT_DARK);
            setBorder(new EmptyBorder(0, 10, 0, 10));
            return this;
        }
    }

    class StatusRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(
                JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            super.getTableCellRendererComponent(t, v, sel, foc, r, c);
            boolean ok = "EXITOSO".equals(v == null ? "" : v.toString());
            setForeground(ok ? ACCENT_GREEN : ACCENT_RED);
            setFont(new Font("SansSerif", Font.BOLD, 11));
            setBackground(sel ? new Color(219, 234, 254) :
                    r % 2 == 0 ? BG_CARD : ROW_ALT);
            setHorizontalAlignment(CENTER);
            setBorder(new EmptyBorder(0, 8, 0, 8));
            return this;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("ComboBox.background",          new Color(248, 250, 252));
            UIManager.put("ComboBox.foreground",          new Color(15, 23, 42));
            UIManager.put("ComboBox.selectionBackground", new Color(219, 234, 254));
            UIManager.put("ComboBox.selectionForeground", new Color(15, 23, 42));
            UIManager.put("PopupMenu.background",         new Color(255, 255, 255));
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(DocProcess::new);
    }
}