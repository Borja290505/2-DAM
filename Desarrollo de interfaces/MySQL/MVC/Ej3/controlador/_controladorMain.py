from PyQt6.QtWidgets import QMainWindow, QMessageBox, QWidget
from PyQt6.QtCore import QLocale
from modelo.Carreradb import  obtener_carreras

from vista.Carrera_ui import Ui_MainWindow as Ui_carrera
from controlador._controlador_Carrera import Controller as ControladorCarrera

class Controller:

    def __init__(self, ventana):
        self.v = ventana
        self.indice = 0
        self.locale = QLocale(QLocale.Language.Spanish, QLocale.Country.Spain)

        # Conectar botones
        #ventana.pushButton.clicked.connect()
        #ventana.pushButton_2.clicked.connect()
        #ventana.pushButton_3.clicked.connect()
        ventana.pushButton_4.clicked.connect(self.abrir_carreras)

    def abrir_carreras(self):
        self.carrera = ControladorCarrera()
        self.carrera.show()


    

