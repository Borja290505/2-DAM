from modelo.conexion import conectar

def obtener_productos():
    con = conectar()
    cursor = con.cursor()
    sql = "SELECT * FROM productos ORDER BY id ASC"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    cursor.close()
    con.close()
    return resultado