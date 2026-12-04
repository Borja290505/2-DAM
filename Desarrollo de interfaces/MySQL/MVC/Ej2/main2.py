from PyQt6.QtWidgets import QApplication, QMainWindow
from controlador.producto_controlador import Controller
from vista.Ej2_ui import Ui_MainWindow

class MainWindow(QMainWindow, Ui_MainWindow):
    def __init__(self):
        super(MainWindow,self).__init__()
        self.setupUi(self)
        self.show()

app = QApplication([])
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()