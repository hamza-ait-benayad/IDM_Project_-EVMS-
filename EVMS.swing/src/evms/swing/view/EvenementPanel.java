package evms.swing.view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.table.DefaultTableModel;

import eVMS.EVMSFactory;
import eVMS.Enseignant;
import eVMS.Evenement;
import eVMS.Lieu;
import evms.swing.repository.EnseignantRepository;
import evms.swing.repository.LieuRepository;
import evms.swing.service.EvenementService;

/** Swing panel providing CRUD management for {@link Evenement} entities. */
public class EvenementPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final String DATE_PATTERN = "yyyy-MM-dd HH:mm";

    private final EvenementService service = new EvenementService();
    private final EnseignantRepository enseignantRepository = new EnseignantRepository();
    private final LieuRepository lieuRepository = new LieuRepository();
    private List<Evenement> evenements = new ArrayList<>();

    private final DefaultTableModel model = new DefaultTableModel(
            new String[] { "ID", "Titre", "Enseignant", "Lieu", "Date debut", "Date fin" }, 0) {
        private static final long serialVersionUID = 1L;

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable table = new JTable(model);

    public EvenementPanel() {
        setLayout(new BorderLayout(10, 10));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        JButton ajouter = new JButton("Ajouter");
        JButton modifier = new JButton("Modifier");
        JButton supprimer = new JButton("Supprimer");
        JButton actualiser = new JButton("Actualiser");

        buttons.add(ajouter);
        buttons.add(modifier);
        buttons.add(supprimer);
        buttons.add(actualiser);
        add(buttons, BorderLayout.SOUTH);

        ajouter.addActionListener(e -> showForm(null));
        modifier.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selectionnez un evenement a modifier.",
                        "Information", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            showForm(evenements.get(table.convertRowIndexToModel(row)));
        });
        supprimer.addActionListener(e -> deleteSelected());
        actualiser.addActionListener(e -> loadData());

        loadData();
    }

    private void loadData() {
        try {
            evenements = service.findAll();
            model.setRowCount(0);
            SimpleDateFormat formatter = new SimpleDateFormat(DATE_PATTERN);
            for (Evenement e : evenements) {
                String enseignantLabel = e.getEnseignant().getNom()
                        + (e.getEnseignant().getPrenom() != null ? " " + e.getEnseignant().getPrenom() : "");
                model.addRow(new Object[] {
                        e.getId(),
                        e.getTitre(),
                        enseignantLabel,
                        e.getLieu().getNom(),
                        formatDisplayDate(formatter, e.getDateDebut()),
                        formatDisplayDate(formatter, e.getDateFin())
                });
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private String formatDisplayDate(SimpleDateFormat formatter, Date date) {
        return date == null ? "" : formatter.format(date);
    }

    private void showForm(Evenement existing) {
        try {
            boolean creation = existing == null;
            JTextField idField = new JTextField(creation ? "" : String.valueOf(existing.getId()));
            idField.setEditable(creation);

            JTextField titreField = new JTextField(creation ? "" : existing.getTitre());
            JTextArea descriptionField = new JTextArea(creation ? "" : existing.getDescription(), 3, 20);
            descriptionField.setLineWrap(true);
            descriptionField.setWrapStyleWord(true);

            JSpinner debutSpinner = new JSpinner(new SpinnerDateModel());
            JSpinner finSpinner = new JSpinner(new SpinnerDateModel());
            debutSpinner.setEditor(new JSpinner.DateEditor(debutSpinner, DATE_PATTERN));
            finSpinner.setEditor(new JSpinner.DateEditor(finSpinner, DATE_PATTERN));

            List<Enseignant> enseignants = enseignantRepository.findAll();
            List<Lieu> lieux = lieuRepository.findAll();

            JComboBox<String> enseignantBox = new JComboBox<>();
            for (Enseignant ens : enseignants) {
                enseignantBox.addItem(ens.getNom() + " " + ens.getPrenom());
            }

            JComboBox<String> lieuBox = new JComboBox<>();
            for (Lieu lieu : lieux) {
                lieuBox.addItem(lieu.getNom());
            }

            if (!creation) {
                if (existing.getDateDebut() != null) {
                    debutSpinner.setValue(existing.getDateDebut());
                }
                if (existing.getDateFin() != null) {
                    finSpinner.setValue(existing.getDateFin());
                }
                for (int i = 0; i < enseignants.size(); i++) {
                    if (enseignants.get(i).getId() == existing.getEnseignant().getId()) {
                        enseignantBox.setSelectedIndex(i);
                        break;
                    }
                }
                for (int i = 0; i < lieux.size(); i++) {
                    if (lieux.get(i).getId() == existing.getLieu().getId()) {
                        lieuBox.setSelectedIndex(i);
                        break;
                    }
                }
            }

            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.add(new JLabel("ID"));
            form.add(idField);
            form.add(new JLabel("Titre"));
            form.add(titreField);
            form.add(new JLabel("Description"));
            form.add(new JScrollPane(descriptionField));
            form.add(new JLabel("Date debut"));
            form.add(debutSpinner);
            form.add(new JLabel("Date fin"));
            form.add(finSpinner);
            form.add(new JLabel("Enseignant"));
            form.add(enseignantBox);
            form.add(new JLabel("Lieu"));
            form.add(lieuBox);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    creation ? "Nouvel evenement" : "Modifier evenement",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            if (enseignantBox.getSelectedIndex() < 0 || lieuBox.getSelectedIndex() < 0) {
                throw new IllegalArgumentException("Enseignant et lieu obligatoires.");
            }

            int parsedId;
            try {
                parsedId = Integer.parseInt(idField.getText().trim());
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("L'identifiant doit etre un entier valide.");
            }

            debutSpinner.commitEdit();
            finSpinner.commitEdit();

            Evenement evenement = EVMSFactory.eINSTANCE.createEvenement();
            evenement.setId(parsedId);
            evenement.setTitre(titreField.getText().trim());
            evenement.setDescription(descriptionField.getText().trim());
            evenement.setDateDebut((Date) debutSpinner.getValue());
            evenement.setDateFin((Date) finSpinner.getValue());
            evenement.setEnseignant(enseignants.get(enseignantBox.getSelectedIndex()));
            evenement.setLieu(lieux.get(lieuBox.getSelectedIndex()));

            if (creation) {
                service.create(evenement);
            } else {
                service.update(evenement);
            }
            loadData();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Selectionnez un evenement a supprimer.",
                    "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Evenement evenement = evenements.get(table.convertRowIndexToModel(row));
        int result = JOptionPane.showConfirmDialog(
                this,
                "Supprimer l'evenement \"" + evenement.getTitre() + "\" ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (result != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.delete(evenement.getId());
            loadData();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}
