from PyQt6.QtWidgets import QMainWindow, QMessageBox
from PyQt6.QtCore import QDate, QLocale
from modelo.Carreradb import  obtener_carreras
from vista.Carrera_ui import Ui_MainWindow as Ui_carrera

class Controller:

    def __init__(self):

        self.ventana_carreras = QMainWindow()
        self.ui_carreras = Ui_carrera()
        self.ui_carreras.setupUi(self.ventana_carreras)

        self.carreras = []
        self.indice = 0
        self.locale = QLocale(QLocale.Language.Spanish, QLocale.Country.Spain)

        # Conectar botones
        #self.ui_carreras.pushButton.clicked.connect()
        #self.ui_carreras.pushButton_2.clicked.connect()
        #self.ui_carreras.pushButton_3.clicked.connect()
        #self.ui_carreras.pushButton_4.clicked.conself
        #self.ui_carreras.pushButton_5.clicked.connect(self.agregar_nuevo)

        self.cargar_datos_db()

    def cargar_datos_db(self):
        self.carreras = obtener_carreras()
        self.indice = 0
        self.mostrar()

    def mostrar(self):
        if len(self.carreras) == 0:
            print('No hay nada')
            return
        carrera = self.carreras[self.indice]
        self.ui_carreras.lineEdit.setText(str(carrera[0]))
        self.ui_carreras.lineEdit_2.setText(str(carrera[1]))
        self.ui_carreras.lineEdit_3.setText(str(carrera[2]))
        self.ui_carreras.dateEdit.setDate(QDate.fromString(str(carrera[3]),"yyyy-MM-dd"))
        self.ui_carreras.lineEdit_4.setText(str(carrera[4]))

    def show(self):
        self.ventana_carreras.show()
    
