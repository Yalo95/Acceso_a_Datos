-- En mi caso lo he ejecutado como root, en phpmyadmin. Por eso el 3.3 aqui solo aparece en insertar.java
-- El código de abajo es lo que utilicé en phpmyadmin.


CREATE UNIQUE INDEX uq_sede_nombre ON sede (nom_sede);
CREATE UNIQUE INDEX uq_depto_sede ON departamento (id_sede, nom_depto);