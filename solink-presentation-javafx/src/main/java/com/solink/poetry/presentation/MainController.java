package com.solink.poetry.presentation;

import com.solink.poetry.domain.model.Poem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;
import java.util.UUID;

public class MainController {
    @FXML private ListView<Poem> poemList;
    @FXML private TextArea poemBody;
    @FXML private TextField poemTitle;
    @FXML private TextField poemTags;
    @FXML private Button addButton;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    private final ObservableList<Poem> items = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        poemList.setItems(items);
        poemList.setCellFactory(v -> new ListCell<>() {
            @Override protected void updateItem(Poem item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getTitle());
            }
        });
        poemList.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> {
            if (n != null) {
                poemTitle.setText(n.getTitle());
                poemBody.setText(n.getBody());
                poemTags.setText(String.join(", ", n.getTags()));
            }
        });

        refreshList();
    }

    @FXML
    public void onAddPoem() {
        String title = poemTitle.getText();
        String body = poemBody.getText();
        List<String> tags = List.of(poemTags.getText().split(",\\s*"));
        ServiceLocator.createPoem().execute(title, body, tags);
        refreshList();
        poemTitle.clear();
        poemBody.clear();
        poemTags.clear();
    }

    @FXML
    public void onSavePoem() {
        Poem selected = poemList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return; // nothing selected
        }
        UUID id = selected.getId();
        String title = poemTitle.getText();
        String body = poemBody.getText();
        List<String> tags = List.of(poemTags.getText().split(",\\s*"));
        ServiceLocator.updatePoem().execute(id, title, body, tags);
        refreshList();
        // Keep the same selection if possible
        items.stream().filter(p -> p.getId().equals(id)).findFirst().ifPresent(p -> poemList.getSelectionModel().select(p));
    }

    @FXML
    public void onDeletePoem() {
        Poem selected = poemList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        ServiceLocator.deletePoem().execute(selected.getId());
        refreshList();
        poemTitle.clear();
        poemBody.clear();
        poemTags.clear();
    }

    private void refreshList() {
        items.setAll(ServiceLocator.listPoems().execute());
    }
}

