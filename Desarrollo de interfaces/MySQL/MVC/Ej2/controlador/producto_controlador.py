from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtCore import QLocale
from modelo.piezasdb import insertar_producto, obtener_productos

class Controller:

    def __init__(self, ventana):
        self.v = ventana
        self.indice = 0
        self.locale = QLocale(QLocale.Language.Spanish, QLocale.Country.Spain)

        # Conectar botones
        ventana.pushButton.clicked.connect(self.primero)
        ventana.pushButton_2.clicked.connect(self.ant)
        ventana.pushButton_3.clicked.connect(self.sig)
        ventana.pushButton_4.clicked.connect(self.ult)
        ventana.pushButton_5.clicked.connect(self.agregar_nuevo)
        ventana.pushButton_6.clicked.connect(self.guardar_registro) # Ajusta el número si es otro botón

        self.cargar_datos_db()

    def primero(self):
        self.indice = 0
        self.mostrar_registros()
    
    def ant(self):
        if self.indice > 0:
            self.indice -= 1
            self.mostrar_registros()
        else:
            QMessageBox.information(self.v, "Aviso", "Ya estás en el primer registro")

    def sig(self):
        if self.indice < len(self.resultado) - 1:
            self.indice += 1
            self.mostrar_registros()
        else:
            QMessageBox.information(self.v, "Aviso", "Ya no hay más registros")

    def ult(self):
        self.indice = len(self.resultado) - 1
        self.mostrar_registros()

    def cargar_datos_db(self):
        self.resultado = obtener_productos()
        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def mostrar_registros(self):
        registro = self.resultado[self.indice]

        self.v.lineEdit.setText(str(registro[0]))    
        self.v.lineEdit_2.setText(registro[1])  
        self.v.lineEdit_3.setText(self.locale.toString(float(registro[2]), 'f', 2)) 
        self.v.lineEdit_4.setText(self.locale.toString(int(registro[3])))  

        # Importe e Importe con IVA
        importe = float(registro[2]) * int(registro[3])
        importe_iva = importe * 1.21

        self.v.lineEdit_5.setText(self.locale.toString(importe, 'f', 2))                         
        self.v.lineEdit_6.setText(self.locale.toString(importe_iva, 'f', 2))       

        # ComboBox
        self.v.comboBox.setCurrentIndex(registro[4] - 1)    
        self.v.comboBox_2.setCurrentIndex(registro[5] - 1) 

        # CheckBox (Wifi y Bluetooth)
        self.v.checkBox.setChecked(registro[6] == 1)        
        self.v.checkBox_2.setChecked(registro[7] == 1)      

        # RadioButton (Estado: 1 = Nuevo, 0 = Reacondicionado)
        if registro[10] == 1:
            self.v.radioButton.setChecked(True)
        else:
            self.v.radioButton_2.setChecked(True)

    def agregar_nuevo(self):
        self.v.lineEdit.clear()
        self.v.lineEdit_2.clear()
        self.v.lineEdit_3.clear()
        self.v.lineEdit_4.clear()
        self.v.lineEdit_5.clear()
        self.v.lineEdit_6.clear()
        self.v.comboBox.setCurrentIndex(0)
        self.v.comboBox_2.setCurrentIndex(0)
        self.v.checkBox.setChecked(False)
        self.v.checkBox_2.setChecked(False)
        self.v.radioButton.setChecked(True)

        # Bloqueamos botones de navegación
        self.v.pushButton.setEnabled(False)   
        self.v.pushButton_2.setEnabled(False)  
        self.v.pushButton_3.setEnabled(False)  
        self.v.pushButton_4.setEnabled(False)  
        self.v.pushButton_5.setEnabled(False)

    def guardar_registro(self):
        nombre = self.v.lineEdit_2.text()
        precio = self.locale.toDouble(self.v.lineEdit_3.text())[0]
        cantidad = self.locale.toInt(self.v.lineEdit_4.text())[0]

        cat1 = self.v.comboBox.currentIndex() + 1
        cat2 = self.v.comboBox_2.currentIndex() + 1

        wifi = 1 if self.v.checkBox.isChecked() else 0
        bluetooth = 1 if self.v.checkBox_2.isChecked() else 0

        estado = 1 if self.v.radioButton.isChecked() else 0

        insertar_producto(nombre, precio, cantidad, cat1, cat2, wifi, bluetooth, estado)

        self.v.pushButton.setEnabled(True)   
        self.v.pushButton_2.setEnabled(True)  
        self.v.pushButton_3.setEnabled(True)  
        self.v.pushButton_4.setEnabled(True)  
        self.v.pushButton_5.setEnabled(True)

        self.cargar_datos_db()
