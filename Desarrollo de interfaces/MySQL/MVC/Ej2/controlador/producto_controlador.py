from PyQt6.QtWidgets import QMessageBox

from modelo.piezasdb import obtener_productos

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        # Conectar botones
        ventana.pushButton.clicked.connect(self.primero)
        ventana.pushButton_2.clicked.connect(self.ant)
        ventana.pushButton_3.clicked.connect(self.sig)
        ventana.pushButton_4.clicked.connect(self.ult)


        self.cargar_datos_db()

    def primero(self):
        self.indice=0
        self.mostrar_registros()
    
    def ant(self):
        self.indice-=1
        if self.indice>0:
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def sig(self):
        self.indice+=1
        if self.indice<len(self.resultado):
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def ult(self):
        self.indice=(len(self.resultado)-1)
        self.mostrar_registros()

    def cargar_datos_db(self):
        self.resultado = obtener_productos()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    



    def mostrar_registros(self):
        print(self.resultado[self.indice][2])
        self.v.lineEdit.setText(str(self.resultado[self.indice][0]))    
        self.v.lineEdit_2.setText(self.resultado[self.indice][1])       
        self.v.lineEdit_3.setText(str(self.resultado[self.indice][2]))  
        self.v.lineEdit_4.setText(str(self.resultado[self.indice][3]))  

        # Importe e Importe con IVA
        importe = self.resultado[self.indice][2] * self.resultado[self.indice][3]
        self.v.lineEdit_5.setText(str(importe))                         
        self.v.lineEdit_6.setText(str(round(importe * 1.21, 2)))        

        # ComboBox
        self.v.comboBox.setCurrentIndex(self.resultado[self.indice][4] - 1)    
        self.v.comboBox_2.setCurrentIndex(self.resultado[self.indice][5] - 1)  

        # CheckBox (Wifi y Bluetooth)
        self.v.checkBox.setChecked(self.resultado[self.indice][6] == 1)        
        self.v.checkBox_2.setChecked(self.resultado[self.indice][7] == 1)      

        # RadioButton (Estado: 1 = Nuevo, 0 = Reacondicionado)
        if self.resultado[self.indice][10] == 1:
            self.v.radioButton.setChecked(True)
        else:
            self.v.radioButton_2.setChecked(True)
