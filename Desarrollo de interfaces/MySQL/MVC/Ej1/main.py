from PyQt6.QtWidgets import QApplication

from Ej1.vista.ventana import MainWindow
from Ej1.controlador.piezas_controlador import Controller



app = QApplication([])
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()