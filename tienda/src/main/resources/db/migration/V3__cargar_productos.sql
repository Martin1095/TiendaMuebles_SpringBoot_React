WITH nuevos AS (
    INSERT INTO producto (
        nombre_producto, tipo_madera,
        medida_ancho, medida_altura, medida_profundidad,
        peso, precio, descripcion, destacado
    )
    VALUES
    ('Escritorio', 'Pino', 120, 75, 60, 20, 15000,
    'Escritorio de madera para oficina o estudio.', true),

    ('Velador', 'Pino', 45, 60, 40, 8, 15000,
    'Velador para habitación.', true),

    ('Armario', 'Roble', 120, 180, 60, 50, 15000,
    'Armario para guardar ropa.', true),

    ('Cama de madera', 'Pino', 150, 100, 200, 40, 15000,
    'Cama con estructura de madera.', false),

    ('Sofá tres cuerpos', 'Pino', 200, 90, 85, 45, 25000,
    'Sofá color verde musgo.', false),

    ('Silla de comedor', 'Roble', 45, 90, 45, 5, 45000,
    'Silla amarilla.', false),

    ('Sillón', 'Pino', 80, 90, 80, 20, 12000,
    'Sillón para el living.', false),

    ('Mueble de cocina', 'Pino', 100, 85, 60, 30, 25000,
    'Mueble para almacenar utensilios de cocina.', false)

    RETURNING id_producto, nombre_producto
)
INSERT INTO imagenes (url, id_producto)
SELECT
    CASE nombre_producto
        WHEN 'Escritorio' THEN
            'https://multimuebles.cl/admin/fotos/fe85.jpg'
        WHEN 'Velador' THEN
            'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTdPZmwt3zco9p7OLps45K6mK9HoMaPJej16lUKA0FSa135ezsDoB358OAo&s=10'
        WHEN 'Armario' THEN
            'https://bosque.vtexassets.com/arquivos/ids/174118/Armario-Chile--blanco-1.jpg?v=638439633436970000'
        WHEN 'Cama de madera' THEN
            'https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?w=300'
        WHEN 'Sofá tres cuerpos' THEN
            'https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=300'
        WHEN 'Silla de comedor' THEN
            'https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=300'
        WHEN 'Sillón' THEN
            'https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?w=300'
        WHEN 'Mueble de cocina' THEN
            'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ_KWjV0WBl5iLAUc8xGj19I95gyLncnC2rOIOIWzu_YQ&s'
    END,
    id_producto
FROM nuevos;