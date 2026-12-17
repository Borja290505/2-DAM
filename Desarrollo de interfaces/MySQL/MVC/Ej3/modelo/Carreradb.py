from modelo.conexion import conectar

def obtener_carreras():
    con = conectar()
    cursor = con.cursor()
    sql = "SELECT * FROM carreras ORDER BY id ASC"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    cursor.close()
    con.close()
    return resultado