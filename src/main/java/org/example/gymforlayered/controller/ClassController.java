package org.example.gymforlayered.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import org.example.gymforlayered.bo.custom.BOFactory;
import org.example.gymforlayered.bo.custom.ClassBO;
import org.example.gymforlayered.dto.ClassDTO;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Optional;

public class ClassController {
    ClassBO classBO = (ClassBO) BOFactory.getBoFactory().getBO(BOFactory.BOTypes.CLASS);

    @FXML
    private TableColumn<?, ?> DurationClm;

    @FXML
    private TableColumn<?, ?> IdClm;

    @FXML
    private TableColumn<?, ?> TimeClm;

    @FXML
    private TableView<ClassDTO> tblClassTable;

    @FXML
    private TextField txtClassId;

    @FXML
    private TextField txtIDuration;

    @FXML
    private TextField txtTime;

    public void initialize() throws SQLException, ClassNotFoundException {
        setCellValueFactory();
        setNextId();
        loadtable();
    }

    private void loadtable() throws SQLException, ClassNotFoundException {
        ArrayList <ClassDTO> classInfoDTOS = (ArrayList<ClassDTO>) classBO.getAllClass();

        ObservableList<ClassDTO> data = FXCollections.observableArrayList();

        for (ClassDTO classDTO : classInfoDTOS) {
            data.add(classDTO);
        }

        tblClassTable.setItems(data);
    }

    private void setNextId() throws SQLException, ClassNotFoundException {
        String nextId = classBO.getNextId();
        txtClassId.setText(nextId);
    }

    private void setCellValueFactory() {
        IdClm.setCellValueFactory(new PropertyValueFactory<>("classId"));
        TimeClm.setCellValueFactory(new PropertyValueFactory<>("time"));
        DurationClm.setCellValueFactory(new PropertyValueFactory<>("Duration"));
    }


    @FXML
    void btnDeleteOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String id = txtClassId.getText();

        if (id == null || id.trim().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Please select a class to delete.", ButtonType.OK).show();
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Delete Confirmation");
        confirmAlert.setHeaderText(null);
        confirmAlert.setContentText("Are you sure you want to delete the class with ID: " + id + "?");

        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean isDelete = classBO.delete(id);
            if (isDelete) {
                setNextId();
                loadtable();
                new Alert(Alert.AlertType.INFORMATION, "Deleted Successfully").show();
            } else {
                new Alert(Alert.AlertType.ERROR, "Deleting Failed").show();
            }
        } else {
            new Alert(Alert.AlertType.INFORMATION, "Deletion Cancelled").show();
        }
    }


    @FXML
    void btnGenarateROnAction(ActionEvent event) {

    }

    @FXML
    void btnResetOnAction(ActionEvent event) {
        clearFields();
    }

    private void clearFields() {
        txtClassId.clear();
        txtTime.clear();
        txtIDuration.clear();
    }

    @FXML
    void btnSaveOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String classId = txtClassId.getText();
        String Duration = txtIDuration.getText();
        String time = txtTime.getText();

        ClassDTO classDTO = new ClassDTO(
                classId,
                time,
                Duration
        );

        boolean isSave = classBO.save(classDTO);

        if (isSave) {
            setNextId();
            loadtable();
            new Alert(Alert.AlertType.INFORMATION, "Saved Successfully").show();
        } else {
            new Alert(Alert.AlertType.ERROR, "Saving Failed").show();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {
        String classId = txtClassId.getText();
        String time = txtTime.getText();
        String Duration = txtIDuration.getText();

        ClassDTO classInfoDTO = new ClassDTO(
                classId,
                time,
                Duration
        );

        boolean isUpdate = classBO.update(classInfoDTO);
        if (isUpdate) {
            setNextId();
            loadtable();
            new Alert(Alert.AlertType.INFORMATION, "Updated Successfully").show();
        }else {
            new Alert(Alert.AlertType.ERROR, "Update Failed").show();
        }
    }

    public void tableClickOnAction(MouseEvent mouseEvent) {
        ClassDTO selectedItem = tblClassTable.getSelectionModel().getSelectedItem();

        if (selectedItem != null) {
            txtClassId.setText(selectedItem.getClassId());
            txtTime.setText(selectedItem.getTime());
            txtIDuration.setText(selectedItem.getDuration());

        }
    }
}
