package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Scanner;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableView<Koltseg> koltsegTable;

    @FXML
    private TableColumn<Koltseg, Integer> idColumn;

    @FXML
    private TableColumn<Koltseg, String> chefnameColumn;

    @FXML
    private TableColumn<Koltseg, LocalDate> datumColumn;

    @FXML
    private TableColumn<Koltseg, String> kategoriaColumn;

    @FXML
    private TableColumn<Koltseg, Integer> osszegColumn;

    @FXML
    private TableColumn<Koltseg, String> megjegyzesColumn;

    @FXML
    private TextField chefnameField;

    @FXML
    private DatePicker datumPicker;

    @FXML
    private ComboBox<String> kategoriaComboBox;

    @FXML
    private TextField osszegField;

    @FXML
    private TextArea megjegyzesArea;

    private ObservableList<Koltseg> koltsegLista = FXCollections.observableArrayList();

    private final String FILE_NAME = "chef_koltsegek_2025.csv";

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        chefnameColumn.setCellValueFactory(new PropertyValueFactory<>("chefname"));
        datumColumn.setCellValueFactory(new PropertyValueFactory<>("datum"));
        kategoriaColumn.setCellValueFactory(new PropertyValueFactory<>("kategoria"));
        osszegColumn.setCellValueFactory(new PropertyValueFactory<>("osszeg"));
        megjegyzesColumn.setCellValueFactory(new PropertyValueFactory<>("megjegyzes"));

        kategoriaComboBox.getItems().addAll(
                "Travel",
                "Ingredients",
                "Accommodation",
                "Equipment",
                "Other"
        );

        beolvas();
        koltsegTable.setItems(koltsegLista);
    }

    private void beolvas() {
        koltsegLista.clear();

        File file = new File(FILE_NAME);

        try (Scanner sc = new Scanner(file, "UTF-8")) {
            if (sc.hasNextLine()) {
                sc.nextLine();
            }

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] adatok = line.split(";", -1);

                int id = Integer.parseInt(adatok[0].replace("\uFEFF", ""));
                String chefname = adatok[1];
                LocalDate datum = LocalDate.parse(adatok[2]);
                String kategoria = adatok[3];
                int osszeg = Integer.parseInt(adatok[4]);
                String megjegyzes = adatok[5];

                Koltseg koltseg = new Koltseg(id, chefname, datum, kategoria, osszeg, megjegyzes);
                koltsegLista.add(koltseg);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Nem található a fájl: " + FILE_NAME);
        }
    }

    @FXML
    private void hozzaadas() {
        String chefname = chefnameField.getText();
        LocalDate datum = datumPicker.getValue();
        String kategoria = kategoriaComboBox.getValue();
        String osszegText = osszegField.getText();
        String megjegyzes = megjegyzesArea.getText();

        if (chefname.isEmpty() || datum == null || kategoria == null || osszegText.isEmpty()) {
            System.out.println("Minden kötelező mezőt ki kell tölteni!");
            return;
        }

        int osszeg = Integer.parseInt(osszegText);
        int ujId = kovetkezoId();

        Koltseg ujKoltseg = new Koltseg(ujId, chefname, datum, kategoria, osszeg, megjegyzes);

        koltsegLista.add(ujKoltseg);
        fajlbaIr();

        chefnameField.clear();
        datumPicker.setValue(null);
        kategoriaComboBox.setValue(null);
        osszegField.clear();
        megjegyzesArea.clear();
    }

    private int kovetkezoId() {
        int maxId = 0;

        for (Koltseg koltseg : koltsegLista) {
            if (koltseg.getId() > maxId) {
                maxId = koltseg.getId();
            }
        }

        return maxId + 1;
    }

    private void fajlbaIr() {
    try (PrintWriter pw = new PrintWriter(FILE_NAME)) {
        pw.println("id;chefname;datum;kategoria;osszeg;megjegyzes");

        for (Koltseg koltseg : koltsegLista) {
            pw.printf("%d;%s;%s;%s;%d;%s%n",
                    koltseg.getId(),
                    koltseg.getChefname(),
                    koltseg.getDatum(),
                    koltseg.getKategoria(),
                    koltseg.getOsszeg(),
                    koltseg.getMegjegyzes());
        }

    } catch (FileNotFoundException e) {
        System.out.println("Hiba a fájl írásakor!");
    }
}
}