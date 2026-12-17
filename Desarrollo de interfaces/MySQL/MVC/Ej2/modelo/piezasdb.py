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

def insertar_producto(nombre, precio, cantidad, cat1, cat2, wifi, bluetooth, estado):
    conexion = conectar() 
    cursor = conexion.cursor()
    
    sql = """
        INSERT INTO productos (Producto, Precio, Ventas, Categoria, Marca, Wifi, Bluetooth, Estado)
        VALUES (%s, %s, %s, %s, %s, %s, %s, %s)
    """
    valores = (nombre, precio, cantidad, cat1, cat2, wifi, bluetooth, estado)
    
    cursor.execute(sql, valores)
    conexion.commit()
    cursor.close()
    conexion.close()

