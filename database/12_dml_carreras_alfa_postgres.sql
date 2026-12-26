-- Catálogo base de carreras y grupos piloto para la Fase Alfa (enero 2027).
-- Idempotente y acumulativa: aplicar después de 03_ddl_academico_postgres.sql.
-- No inserta alumnos, contraseñas ni datos personales reales.

BEGIN;

INSERT INTO carreras (codigo, nombre, activa) VALUES
  ('ARQ', 'Arquitectura', TRUE),
  ('PED', 'Pedagogía', TRUE),
  ('PSI', 'Psicología', TRUE),
  ('ITI', 'Ingeniería en Tecnologías de la Información', TRUE),
  ('TUR', 'Turismo', TRUE)
ON CONFLICT (codigo) DO UPDATE
SET nombre = EXCLUDED.nombre,
    activa = TRUE;

INSERT INTO semestres (numero, nombre, tiene_taller_semanal) VALUES
  (1, '1er semestre', TRUE),
  (5, '5to semestre', TRUE),
  (7, '7mo semestre', FALSE)
ON CONFLICT (numero) DO UPDATE
SET nombre = EXCLUDED.nombre,
    tiene_taller_semanal = EXCLUDED.tiene_taller_semanal;

INSERT INTO grupos (
  id_carrera, numero_semestre, codigo, nombre, periodo_escolar, activo
)
SELECT c.id_carrera,
       v.semestre,
       'S' || v.semestre || '-A',
       v.etiqueta,
       'ALFA-2027',
       TRUE
FROM (
  VALUES
    ('ARQ', 7, '7mo A'),
    ('PED', 5, '5to A'),
    ('ITI', 5, '5to A'),
    ('PSI', 1, '1ro A'),
    ('TUR', 5, '5to A')
) AS v(codigo_carrera, semestre, etiqueta)
JOIN carreras c ON c.codigo = v.codigo_carrera
ON CONFLICT (id_carrera, numero_semestre, codigo, periodo_escolar) DO UPDATE
SET nombre = EXCLUDED.nombre,
    activo = TRUE;

COMMIT;
