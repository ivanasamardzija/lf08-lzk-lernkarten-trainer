import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class LernkartGUI extends JFrame {
    private final db datenbank = new db();
    private final Map<String, Integer> kategorieNameZuId = new LinkedHashMap<>();
   
    private JComboBox<String> cbFilterKategorie;
    private JTextField txtSuche;

    private JComboBox<String> cbKategorie;
    private JComboBox<String> cbSchwierigkeit;
    private JTextArea txtFrage;
    private JTextArea txtAntwort;
    private JScrollPane scrollAntwort;
    private JCheckBox chkBeherrscht;

    private JTable tabelle;
    private DefaultTableModel tableModel;
    private int ausgewaehlteKartenID = -1;

    public LernkartGUI() {
        setTitle("LF_08 LZK-Lernkarten-Trainer (Java Swing + MariaDB)");
        setSize(980, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        kategorienLaden();
        tabelleLaden();
    }

    private void initComponents() {
        setLayout(new BorderLayout(8, 8));

        // 1. Oberer Bereich: Filter & Suche (READ)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        topPanel.setBorder(BorderFactory.createTitledBorder("Filter & Suche"));

        cbFilterKategorie = new JComboBox<>();
        cbFilterKategorie.addItem("Alle");
        cbFilterKategorie.addActionListener(e -> tabelleLaden());

        txtSuche = new JTextField(20);
        JButton btnSuchen = new JButton("Suchen / Aktualisieren");
        btnSuchen.addActionListener(e -> tabelleLaden());

        topPanel.add(new JLabel("Kategorie:"));
        topPanel.add(cbFilterKategorie);
        topPanel.add(new JLabel("Suchbegriff:"));
        topPanel.add(txtSuche);
        topPanel.add(btnSuchen);

        // 2. Mittlerer Bereich: Eingabeformular + Buttons
        JPanel centerContainer = new JPanel(new BorderLayout(6, 6));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Lernkarte anlegen / bearbeiten"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbKategorie = new JComboBox<>();
        cbSchwierigkeit = new JComboBox<>(new String[]{"Leicht", "Mittel", "Schwer", "LZK-Falle"});
        txtFrage = new JTextArea(2, 40);
        txtFrage.setLineWrap(true);
        txtFrage.setWrapStyleWord(true);

        txtAntwort = new JTextArea(3, 40);
        txtAntwort.setLineWrap(true);
        txtAntwort.setWrapStyleWord(true);
        scrollAntwort = new JScrollPane(txtAntwort);

        chkBeherrscht = new JCheckBox("Beherrscht (für LZK sitzt)");

        // Zeile 0: Kategorie & Schwierigkeit
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(new JLabel("Kategorie:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.5;
        formPanel.add(cbKategorie, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Schwierigkeit:"), gbc);
        gbc.gridx = 3; gbc.weightx = 0.5;
        formPanel.add(cbSchwierigkeit, gbc);

        // Zeile 1: Frage
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(new JLabel("Frage:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 1.0;
        formPanel.add(new JScrollPane(txtFrage), gbc);
        gbc.gridwidth = 1;

        // Zeile 2: Antwort
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(new JLabel("Antwort:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 1.0;
        formPanel.add(scrollAntwort, gbc);
        gbc.gridwidth = 1;

        // Zeile 3: Checkbox Beherrscht
        gbc.gridx = 1; gbc.gridy = 3; gbc.gridwidth = 3;
        formPanel.add(chkBeherrscht, gbc);
        gbc.gridwidth = 1;

        // Buttons (CRUD + Zusatzfunktionen)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));

        JButton btnAdd = new JButton("Add");
        JButton btnSpeichern = new JButton("Speichern");
        JButton btnRemove = new JButton("Remove");
        JButton btnZufall = new JButton("Zufallsfrage");
        JButton btnAntwortToggle = new JButton("Antwort ein/aus");
        JButton btnLeeren = new JButton("Felder leeren");

        btnAdd.addActionListener(e -> karteHinzufuegen());
        btnSpeichern.addActionListener(e -> karteAktualisieren());
        btnRemove.addActionListener(e -> karteLoeschen());
        btnZufall.addActionListener(e -> zufallsKarteLaden());
        btnAntwortToggle.addActionListener(e -> scrollAntwort.setVisible(!scrollAntwort.isVisible()));
        btnLeeren.addActionListener(e -> felderLeeren());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSpeichern);
        buttonPanel.add(btnRemove);
        buttonPanel.add(btnZufall);
        buttonPanel.add(btnAntwortToggle);
        buttonPanel.add(btnLeeren);

        centerContainer.add(formPanel, BorderLayout.CENTER);
        centerContainer.add(buttonPanel, BorderLayout.SOUTH);

        // 3. Unterer Bereich: Tabelle (READ)
        String[] spalten = {"ID", "Kategorie", "Frage", "Antwort", "Schwierigkeit", "Beherrscht"};
        tableModel = new DefaultTableModel(spalten, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelle = new JTable(tableModel);
        tabelle.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelle.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                auswahlInFormularUebernehmen();
            }
        });

        JScrollPane tableScroll = new JScrollPane(tabelle);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Gespeicherte Lernkarten"));

        add(topPanel, BorderLayout.NORTH);
        add(centerContainer, BorderLayout.CENTER);
        add(tableScroll, BorderLayout.SOUTH);
        tableScroll.setPreferredSize(new java.awt.Dimension(950, 220));
    }

    private void kategorienLaden() {
        try {
            kategorieNameZuId.clear();
            cbKategorie.removeAllItems();
            String aktuellerFilter = (String) cbFilterKategorie.getSelectedItem();
            cbFilterKategorie.removeAllItems();
            cbFilterKategorie.addItem("Alle");

            Map<Integer, String> kats = datenbank.getAlleKategorien();
            for (Map.Entry<Integer, String> entry : kats.entrySet()) {
                kategorieNameZuId.put(entry.getValue(), entry.getKey());
                cbKategorie.addItem(entry.getValue());
                cbFilterKategorie.addItem(entry.getValue());
            }

            if (aktuellerFilter != null) {
                cbFilterKategorie.setSelectedItem(aktuellerFilter);
            }
        } catch (SQLException ex) {
            zeigeFehler("Kategorien konnten nicht geladen werden: " + ex.getMessage());
        }
    }

    private void tabelleLaden() {
        try {
            String filter = (String) cbFilterKategorie.getSelectedItem();
            String suche = txtSuche.getText();
            List<model> karten = datenbank.getLernkarten(filter, suche);

            tableModel.setRowCount(0);
            for (model k : karten) {
                tableModel.addRow(new Object[]{
                        k.getKartenID(),
                        k.getKategorieName(),
                        k.getFrage(),
                        k.getAntwort(),
                        k.getSchwierigkeit(),
                        k.isBeherrscht() ? "Ja" : "Nein"
                });
            }
        } catch (SQLException ex) {
            zeigeFehler("Fehler beim Laden der Lernkarten: " + ex.getMessage());
        }
    }

    private void auswahlInFormularUebernehmen() {
        int row = tabelle.getSelectedRow();
        if (row == -1) {
            return;
        }

        ausgewaehlteKartenID = (int) tableModel.getValueAt(row, 0);
        String kategorieName = (String) tableModel.getValueAt(row, 1);
        String frage = (String) tableModel.getValueAt(row, 2);
        String antwort = (String) tableModel.getValueAt(row, 3);
        String schwierigkeit = (String) tableModel.getValueAt(row, 4);
        String beherrschtText = (String) tableModel.getValueAt(row, 5);

        cbKategorie.setSelectedItem(kategorieName);
        txtFrage.setText(frage);
        txtAntwort.setText(antwort);
        cbSchwierigkeit.setSelectedItem(schwierigkeit);
        chkBeherrscht.setSelected("Ja".equals(beherrschtText));
        scrollAntwort.setVisible(true);
    }

    // CREATE
    private void karteHinzufuegen() {
        String frage = txtFrage.getText().trim();
        String antwort = txtAntwort.getText().trim();
        if (frage.isEmpty() || antwort.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Bitte Frage und Antwort ausfüllen.");
            return;
        }

        String katName = (String) cbKategorie.getSelectedItem();
        Integer katId = kategorieNameZuId.get(katName);
        if (katId == null) {
            zeigeFehler("Keine gültige Kategorie ausgewählt.");
            return;
        }

        model neueKarte = new model(
                0,
                katId,
                katName,
                frage,
                antwort,
                (String) cbSchwierigkeit.getSelectedItem(),
                chkBeherrscht.isSelected()
        );

        try {
            datenbank.addLernkarte(neueKarte);
            felderLeeren();
            tabelleLaden();
            JOptionPane.showMessageDialog(this, "Lernkarte wurde gespeichert.");
        } catch (SQLException ex) {
            zeigeFehler("Fehler beim Hinzufügen: " + ex.getMessage());
        }
    }

    // UPDATE
    private void karteAktualisieren() {
        if (ausgewaehlteKartenID == -1) {
            JOptionPane.showMessageDialog(this, "Bitte zuerst eine Karte aus der Tabelle auswählen.");
            return;
        }

        String frage = txtFrage.getText().trim();
        String antwort = txtAntwort.getText().trim();
        if (frage.isEmpty() || antwort.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Frage und Antwort dürfen nicht leer sein.");
            return;
        }

        String katName = (String) cbKategorie.getSelectedItem();
        Integer katId = kategorieNameZuId.get(katName);

        model geaenderteKarte = new model(
                ausgewaehlteKartenID,
                katId,
                katName,
                frage,
                antwort,
                (String) cbSchwierigkeit.getSelectedItem(),
                chkBeherrscht.isSelected()
        );

        try {
            datenbank.updateLernkarte(geaenderteKarte);
            tabelleLaden();
            JOptionPane.showMessageDialog(this, "Lernkarte wurde aktualisiert.");
        } catch (SQLException ex) {
            zeigeFehler("Fehler beim Aktualisieren: " + ex.getMessage());
        }
    }

    // DELETE
    private void karteLoeschen() {
        if (ausgewaehlteKartenID == -1) {
            JOptionPane.showMessageDialog(this, "Bitte zuerst eine Karte zum Löschen auswählen.");
            return;
        }

        int bestaetigung = JOptionPane.showConfirmDialog(
                this,
                "Möchtest du Lernkarte #" + ausgewaehlteKartenID + " wirklich löschen?",
                "Löschen bestätigen",
                JOptionPane.YES_NO_OPTION
        );

        if (bestaetigung == JOptionPane.YES_OPTION) {
            try {
                datenbank.deleteLernkarte(ausgewaehlteKartenID);
                felderLeeren();
                tabelleLaden();
                JOptionPane.showMessageDialog(this, "Lernkarte wurde gelöscht.");
            } catch (SQLException ex) {
                zeigeFehler("Fehler beim Löschen: " + ex.getMessage());
            }
        }
    }

    // ZUFALLSFRAGE (Antwort zunächst verstecken zum Selbsttesten)
    private void zufallsKarteLaden() {
        try {
            String filter = (String) cbFilterKategorie.getSelectedItem();
            model karte = datenbank.getZufallsKarte(filter);
            if (karte == null) {
                JOptionPane.showMessageDialog(this, "Keine offenen Lernkarten für diesen Filter gefunden.");
                return;
            }

            ausgewaehlteKartenID = karte.getKartenID();
            cbKategorie.setSelectedItem(karte.getKategorieName());
            cbSchwierigkeit.setSelectedItem(karte.getSchwierigkeit());
            txtFrage.setText(karte.getFrage());
            txtAntwort.setText(karte.getAntwort());
            chkBeherrscht.setSelected(karte.isBeherrscht());
            scrollAntwort.setVisible(false);
        } catch (SQLException ex) {
            zeigeFehler("Fehler bei Zufallsfrage: " + ex.getMessage());
        }
    }

    private void felderLeeren() {
        ausgewaehlteKartenID = -1;
        tabelle.clearSelection();
        txtFrage.setText("");
        txtAntwort.setText("");
        chkBeherrscht.setSelected(false);
        if (cbSchwierigkeit.getItemCount() > 0) {
            cbSchwierigkeit.setSelectedIndex(0);
        }
        scrollAntwort.setVisible(true);
    }

    private void zeigeFehler(String nachricht) {
        JOptionPane.showMessageDialog(this, nachricht, "Fehler", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LernkartGUI().setVisible(true));
    }
}