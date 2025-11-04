INSERT IGNORE INTO usuarios (id, nombre, apellido, dni, email, pass_hash, rol, estado_socio) VALUES
(1,'Ana','Sosa','30111222','ana@demo.com','hash','SOCIO','VALIDADO'),
(2,'Biblio','Tecario','100','bib@demo.com','hash','BIBLIOTECARIO','PENDIENTE'),
(3,'Admin','Root','200','admin@demo.com','hash','ADMIN','PENDIENTE');

INSERT IGNORE INTO libros (id, titulo, autor, categoria) VALUES
(1,'El Quijote','Miguel de Cervantes','Clasico'),
(2,'Clean Code','Robert C. Martin','Programacion');

INSERT IGNORE INTO ejemplares (id, id_libro, codigo, estado) VALUES
(1,1,'QUIJ-001','DISPONIBLE'),
(2,1,'QUIJ-002','DISPONIBLE'),
(3,2,'CLN-001','DISPONIBLE'),
(4,2,'CLN-002','DISPONIBLE'),
(5,2,'CLN-003','DISPONIBLE');
