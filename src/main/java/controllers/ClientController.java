package controllers;

import dao.ClientDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.Client;

public class ClientController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtApellido;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtEmail;

    @FXML
    private TableView<Client> tablaClientes;
    @FXML
    private TableColumn<Client, Integer> colId;
    @FXML
    private TableColumn<Client, String> colNombre;
    @FXML
    private TableColumn<Client, String> colApellido;
    @FXML
    private TableColumn<Client, String> colTelefono;
    @FXML
    private TableColumn<Client, String> colEmail;


    //hacemos la lista para que se pueda ver el tableview
    private final ClientDAO clientDAO = new ClientDAO();
    private final ObservableList<Client> listaClientes = FXCollections.observableArrayList();

    private Client clienteSeleccionado;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("apellido"));
        colTelefono.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("telefono"));
        colEmail.setCellValueFactory(new javafx.scene.control.cell.PropertyValueFactory<>("email"));

        actualizarTabla();

        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                clienteSeleccionado = newSelection;
                txtNombre.setText(clienteSeleccionado.getNombre());
                txtApellido.setText(clienteSeleccionado.getApellido());
                txtTelefono.setText(clienteSeleccionado.getTelefono());
                txtEmail.setText(clienteSeleccionado.getEmail());
            }
        });
    }

    @FXML
    public void guardarCliente() {
        if (validarCampos()) {
            Client nuevoCliente = new Client();
            nuevoCliente.setNombre(txtNombre.getText());
            nuevoCliente.setApellido(txtApellido.getText());
            nuevoCliente.setTelefono(txtTelefono.getText());
            nuevoCliente.setEmail(txtEmail.getText());

            if (clientDAO.insertar(nuevoCliente)) {
                actualizarTabla();
                limpiarCampos();
            }
        }
    }

    @FXML
    public void actualizarCliente() {
        if (clienteSeleccionado != null && validarCampos()) {
            clienteSeleccionado.setNombre(txtNombre.getText());
            clienteSeleccionado.setApellido(txtApellido.getText());
            clienteSeleccionado.setTelefono(txtTelefono.getText());
            clienteSeleccionado.setEmail(txtEmail.getText());

            if (clientDAO.actualizar(clienteSeleccionado)) {
                actualizarTabla();
                limpiarCampos();
            }
        }
    }

    @FXML
    public void eliminarCliente() {
        if (clienteSeleccionado != null) {
            if (clientDAO.eliminar(clienteSeleccionado.getId())) {
                actualizarTabla();
                limpiarCampos();
            }
        }
    }

    @FXML
    public void limpiarCampos() {
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtEmail.clear();
        clienteSeleccionado = null;
        tablaClientes.getSelectionModel().clearSelection();
    }

    private void actualizarTabla() {
        listaClientes.clear();
        listaClientes.addAll(clientDAO.listar());
        tablaClientes.setItems(listaClientes);
    }

    private boolean validarCampos() {
        return !txtNombre.getText().trim().isEmpty() &&
                !txtApellido.getText().trim().isEmpty() &&
                !txtTelefono.getText().trim().isEmpty() &&
                !txtEmail.getText().trim().isEmpty();
    }
}