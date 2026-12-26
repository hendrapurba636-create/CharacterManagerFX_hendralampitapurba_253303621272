
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class CharacterController {

    @FXML private Label countLabel;
    @FXML private Label nameCounter;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private ComboBox<CharacterType> filterCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Label messageLabel;
    @FXML private Label statusLabel;
    @FXML private VBox cardsBox;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    private CharacterManager manager;

    private Character selectedCharacter;
    private Label selectedCard;

    private static final String NORMAL_STYLE =
            "-fx-background-color: #dfe6e9;"
            + "-fx-background-radius: 6;"
            + "-fx-padding: 10 12;";

    private static final String HOVER_STYLE =
            "-fx-background-color: #b2bec3;"
            + "-fx-background-radius: 6;"
            + "-fx-padding: 10 12;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: #74b9ff;"
            + "-fx-background-radius: 6;"
            + "-fx-padding: 10 12;"
            + "-fx-border-color: #0984e3;"
            + "-fx-border-width: 2;";

    @FXML
    private void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        filterCombo.getItems().setAll(CharacterType.values());
        filterCombo.getSelectionModel().clearSelection();

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1, 99, 1
                )
        );

        // Listener untuk perubahan nama
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    int length = newValue.length();

                    nameCounter.setText(length + "/20");

                    saveButton.setDisable(newValue.isBlank());

                    // Hapus pesan ketika pengguna mulai mengetik
                    if (!messageLabel.getText().isBlank()) {
                        clearMessage();
                    }
                }
        );

        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        clearMessage();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

    // =========================
    // SIMPAN KARAKTER
    // =========================

    @FXML
    private void handleSave() {

        if (manager == null) {
            showError("Manager belum tersedia", nameField);
            return;
        }

        clearMessage();

        String name = nameField.getText().trim();

        String problem = validateName(name);

        if (problem != null) {
            showError(problem, nameField);
            nameField.requestFocus();
            return;
        }

        CharacterType role = typeCombo.getValue();

        if (role == null) {
            showError("Role wajib dipilih", typeCombo);
            return;
        }

        int level;

        try {
            level = Integer.parseInt(
                    levelSpinner.getEditor().getText().trim()
            );
        } catch (NumberFormatException ex) {
            showError("Level harus berupa angka", levelSpinner);
            return;
        }

        try {

            Character character =
                    new Character(name, role, level);

            boolean added = manager.addCharacter(character);

            if (!added) {
                showError("Nama sudah dipakai", nameField);
                return;
            }

        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), nameField);
            return;
        }

        resetForm();

        showSuccess("Karakter berhasil disimpan: " + name);

        refreshList();
    }

    private String validateName(String name) {

        if (name.isEmpty()) {
            return "Nama wajib diisi";
        }

        if (name.length() < 3 || name.length() > 20) {
            return "Nama harus 3-20 karakter";
        }

        if (!name.matches("[A-Za-z ]+")) {
            return "Nama hanya huruf dan spasi";
        }

        if (manager.isNameTaken(name)) {
            return "Nama sudah dipakai";
        }

        return null;
    }

    // =========================
    // RESET FORM DAN KEY EVENT
    // =========================

    private void resetForm() {

        nameField.clear();

        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.getValueFactory().setValue(1);

        clearMessage();
    }

    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            statusLabel.setText("Form berhasil dikosongkan");

            event.consume();

        } else if (event.getCode() == KeyCode.R
                && event.isControlDown()) {

            // Fitur tambahan: Ctrl + R untuk reset form
            resetForm();

            statusLabel.setText("Form direset dengan Ctrl + R");

            event.consume();
        }
    }

    // =========================
    // FILTER KARAKTER
    // =========================

    @FXML
    private void handleFilter() {

        if (manager == null) {
            return;
        }

        selectedCharacter = null;
        selectedCard = null;
        deleteButton.setDisable(true);

        refreshList();
    }

    // =========================
    // REFRESH DAFTAR
    // =========================

    private void refreshList() {

        if (manager == null || cardsBox == null) {
            return;
        }

        cardsBox.getChildren().clear();

        CharacterType selectedType =
                filterCombo.getValue();

        ArrayList<Character> characters;

        if (selectedType == null) {
            characters = manager.getAllCharacters();
        } else {
            characters = manager.findByType(selectedType);
        }

        for (Character character : characters) {

            Label card = createCard(character);

            cardsBox.getChildren().add(card);
        }

        int total = manager.getTotalCharacters();

        countLabel.setText(
                characters.size() + " dari " + total + " karakter"
        );

        if (selectedCharacter != null) {
            statusLabel.setText(
                    "Terpilih: " + selectedCharacter.getName()
            );
        } else {
            statusLabel.setText(
                    "Menampilkan " + characters.size()
                    + " dari " + total + " karakter"
            );
        }
    }

    // =========================
    // MEMBUAT KARTU
    // =========================

    private Label createCard(Character character) {

        String info = character.getName()
                + " | " + character.getType()
                + " | Lv." + character.getLevel()
                + " | HP:" + character.getHitPoints()
                + " | ATK:" + character.getAttackPower();

        Label card = new Label(info);

        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(NORMAL_STYLE);

        // Mouse masuk ke kartu
        card.setOnMouseEntered(event -> {

            if (selectedCard != card) {
                card.setStyle(HOVER_STYLE);
            }
        });

        // Mouse keluar dari kartu
        card.setOnMouseExited(event -> {

            if (selectedCard != card) {
                card.setStyle(NORMAL_STYLE);
            }
        });

        // Klik dan klik ganda
        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                selectCard(character, card);

                nameField.setText(character.getName());

                nameField.requestFocus();

                nameField.positionCaret(
                        nameField.getText().length()
                );

                statusLabel.setText(
                        "Nama disalin: " + character.getName()
                );

            } else {

                if (selectedCard == card) {

                    // Klik kedua pada kartu yang sama membatalkan pilihan
                    selectedCard.setStyle(NORMAL_STYLE);

                    selectedCard = null;
                    selectedCharacter = null;

                    deleteButton.setDisable(true);

                    statusLabel.setText("Pilihan kartu dibatalkan");

                } else {

                    selectCard(character, card);
                }
            }

            event.consume();
        });

        return card;
    }

    // =========================
    // MEMILIH KARTU
    // =========================

    private void selectCard(
            Character character,
            Label card) {

        if (selectedCard != null) {
            selectedCard.setStyle(NORMAL_STYLE);
        }

        selectedCharacter = character;
        selectedCard = card;

        selectedCard.setStyle(SELECTED_STYLE);

        deleteButton.setDisable(false);

        statusLabel.setText(
                "Terpilih: " + character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );
    }

    // =========================
    // HAPUS KARAKTER
    // =========================

    @FXML
    private void handleDelete() {

        if (manager == null || selectedCharacter == null) {
            return;
        }

        String name = selectedCharacter.getName();

        boolean removed = manager.removeCharacter(name);

        if (removed) {

            selectedCharacter = null;
            selectedCard = null;

            deleteButton.setDisable(true);

            refreshList();

            showSuccess("Karakter berhasil dihapus: " + name);

        } else {

            showError("Karakter tidak ditemukan", deleteButton);
        }
    }

    // =========================
    // PESAN
    // =========================

    private void showError(String text, Control source) {

        messageLabel.setText(text);

        messageLabel.setStyle(
                "-fx-text-fill: #d63031;"
        );

        source.setStyle(
                "-fx-border-color: #d63031;"
                + "-fx-border-width: 2;"
        );
    }

    private void showSuccess(String text) {

        messageLabel.setText(text);

        messageLabel.setStyle(
                "-fx-text-fill: #0a8f6a;"
        );
    }

    private void clearMessage() {

        messageLabel.setText(" ");

        messageLabel.setStyle("");

        nameField.setStyle("");

        levelSpinner.setStyle("");

        typeCombo.setStyle("");
    }
}
