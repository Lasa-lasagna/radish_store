-- ==============================
-- USUARIOS
-- ==============================
CREATE TABLE usuarios (
  usuario_id BIGSERIAL PRIMARY KEY,
  email VARCHAR(100) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  nombre VARCHAR(100) NOT NULL,
  rol VARCHAR(50) NOT NULL DEFAULT 'CLIENTE',
  activo BOOLEAN NOT NULL DEFAULT TRUE,
  fecha_creacion TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion TIMESTAMPTZ
);

-- ==============================
-- MARCAS
-- ==============================
CREATE TABLE marcas (
  marca_id BIGSERIAL PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL
);

-- ==============================
-- PRODUCTOS
-- ==============================
CREATE TABLE productos (
  producto_id BIGSERIAL PRIMARY KEY,
  nombre VARCHAR(150) NOT NULL,
  descripcion TEXT,
  precio NUMERIC(10,2) NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  activo BOOLEAN NOT NULL DEFAULT TRUE,
  fecha_creacion TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
  fecha_actualizacion TIMESTAMPTZ,
  marca_id BIGINT REFERENCES marcas(marca_id)
);

-- ==============================
-- CATEGORÍAS
-- ==============================
CREATE TABLE categorias (
  categoria_id BIGSERIAL PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL
);

-- ==============================
-- PRODUCTO - CATEGORÍA (N:M)
-- ==============================
CREATE TABLE productos_categorias (
  producto_id BIGINT REFERENCES productos(producto_id),
  categoria_id BIGINT REFERENCES categorias(categoria_id),
  PRIMARY KEY (producto_id, categoria_id)
);

-- ==============================
-- IMÁGENES
-- ==============================
CREATE TABLE imagenes (
  imagen_id BIGSERIAL PRIMARY KEY,
  producto_id BIGINT REFERENCES productos(producto_id),
  url VARCHAR(255) NOT NULL,
  es_portada BOOLEAN NOT NULL DEFAULT FALSE
);

-- ==============================
-- PEDIDOS
-- ==============================
CREATE TABLE pedidos (
  pedido_id BIGSERIAL PRIMARY KEY,
  usuario_id BIGINT REFERENCES usuarios(usuario_id),
  fecha_pedido TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
  direccion_envio VARCHAR(255) NOT NULL,
  estado VARCHAR(50) NOT NULL DEFAULT 'RECIBIDO',
  total NUMERIC(10,2) NOT NULL,
  fecha_actualizacion TIMESTAMPTZ
);

-- ==============================
-- ÍTEMS DE PEDIDO
-- ==============================
CREATE TABLE items_pedidos (
  item_pedido_id BIGSERIAL PRIMARY KEY,
  pedido_id BIGINT NOT NULL REFERENCES pedidos(pedido_id),
  producto_id BIGINT NOT NULL REFERENCES productos(producto_id),
  cantidad INT NOT NULL,
  precio_unitario_al_comprar NUMERIC(10,2) NOT NULL
);

-- ==============================
-- COMENTARIOS
-- ==============================
CREATE TABLE comentarios (
  comentario_id BIGSERIAL PRIMARY KEY,
  producto_id BIGINT REFERENCES productos(producto_id),
  usuario_id BIGINT REFERENCES usuarios(usuario_id),
  contenido TEXT NOT NULL,
  calificacion INT CHECK (calificacion BETWEEN 1 AND 5),
  fecha_creacion TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP
);

-- ==============================
-- ÍNDICES RECOMENDADOS
-- ==============================
CREATE INDEX idx_usuarios_activo ON usuarios(activo);
CREATE INDEX idx_productos_nombre ON productos(nombre);
CREATE INDEX idx_productos_marca ON productos(marca_id);
CREATE INDEX idx_productos_activo ON productos(activo);
CREATE INDEX idx_prodcat_producto ON productos_categorias(producto_id);
CREATE INDEX idx_prodcat_categoria ON productos_categorias(categoria_id);
CREATE INDEX idx_imagenes_producto ON imagenes(producto_id);
CREATE INDEX idx_imagenes_portada ON imagenes(producto_id, es_portada);
CREATE INDEX idx_pedidos_usuario ON pedidos(usuario_id);
CREATE INDEX idx_pedidos_estado ON pedidos(estado);
CREATE INDEX idx_items_pedidos_pedido ON items_pedidos(pedido_id);
CREATE INDEX idx_items_pedidos_producto ON items_pedidos(producto_id);
CREATE INDEX idx_comentarios_producto ON comentarios(producto_id);
CREATE INDEX idx_comentarios_usuario ON comentarios(usuario_id);