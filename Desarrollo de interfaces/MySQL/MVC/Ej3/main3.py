from PyQt6.QtWidgets import QApplication, QMainWindow
from controlador._controladorMain import Controller
from vista.ej3_ui import Ui_MainWindow


app = QApplication([])
ventana = QMainWindow()
ui = Ui_MainWindow()
ui.setupUi(ventana)
controlador = Controller(ui)
ventana.show()
app.exec()