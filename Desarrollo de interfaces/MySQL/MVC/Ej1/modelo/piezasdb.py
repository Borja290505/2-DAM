from Ej1.modelo.conexion import conectar

def obtener_piezas():

    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM piezas JOIN tipo ON tipo.Id=piezas.tipo"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_tipos():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM tipo"
    cursor = con.cursor()
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado