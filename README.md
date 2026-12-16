# DI-Antonio-Ferres

- **Alumno:** Antonio M. Ferres Torres
- **Temática:** AnimeTeca, aplicación de escritorio en la que los usuarios guardan su colección de animes
- **IDE:** NetBeans (proyecto Maven, Java 25)
- **Inicio de sesión:** usuario `ADMIN`, contraseña `ADMIN`

## Estado

### Hito 0

##### Boceto Aplicación
**Día 19/11:** Primer día de proyecto, he estado configurando NetBeans y haciendo los primeros bocetos de mi aplicación.

- Ficha de la aplicación: [`FICHA.md`](FICHA.md)
- Bocetos de las 3 pantallas (Excalidraw), en la carpeta [`bocetos/`](bocetos/):
  - `1_inicio_sesion.png`
  - `2_ventana_principal.png`
  - `3_formulario.png`

### Hito 1

- **Reto 1: inicio de sesión.** `VentanaInicioSesion` pide el usuario y la contraseña y los comprueba; si son correctos, abre `VentanaPrincipal`. `Aplicacion` arranca por el inicio de sesión.
  - Extras: casilla «Mostrar contraseña» y «¿No tienes cuenta? Regístrate», que muestra «Disponible próximamente».
- **Reto 2: inicio de sesión con BorderLayout, GridLayout y FlowLayout; ventana principal con BorderLayout.**
  - Inicio de sesión ordenado como en el boceto 1: título arriba, campos con su etiqueta encima, botones *Salir* y *Entrar*, y debajo «Regístrate» y «* Campo obligatorio».
  - Ventana principal con el nombre arriba, la zona de la tabla en el centro y los botones *Cerrar sesión* y *Salir* abajo a la derecha.

### Hito 2

- **Hecho.** Menú, salir con confirmación, clase de datos, formulario de alta y tabla (ver, editar, borrar y buscar).
- **Reto 3: menú, salir y clase de datos.**
  - Barra de menú: *Archivo* (Cerrar sesión, Salir `Ctrl+Q`), *Animes* (Añadir anime… `Ctrl+N`, Editar… `Ctrl+E`, Eliminar, Listado `Ctrl+L`) y *Ayuda* (Acerca de).
  - *Ayuda › Acerca de* con el nombre de la aplicación, la versión y el autor.
  - Confirmación antes de salir por los tres caminos: el botón *Salir*, *Archivo › Salir* y la X de la ventana.
  - Clase de datos `Anime` con los 8 campos de la ficha, constructor, getters, setters y `toString()`, y `PruebaAnime` para probarla.
- **Reto 4: formulario de alta.**
  - `FormularioAnime` (JDialog modal) con los 8 campos de la ficha, cada uno con su componente, agrupados en «Datos Anime» y «Valoración», como en el boceto 3. Los selectores numéricos van de 1960 a 2026 (año de estreno) y de 1 a 2000 (nº de episodios).
  - *Añadir anime…* abre el formulario y la ventana principal guarda el anime en una lista y muestra cuántos hay.
  - *Guardar* comprueba los datos: avisa si falta el título o el género y si la nota no es un número entre 0 y 10, y lleva el cursor al campo que hay que corregir.
  - *Cancelar* y la X cierran sin guardar.
- **Reto 5: la tabla (ver, borrar y editar).**
  - Tabla en la ventana principal con las columnas de la ficha: Título, Género, Mi nota y Estado. No se puede escribir en las celdas, se ordena al pulsar la cabecera y solo se elige una fila.
  - *Añadir anime…*, *Editar…* (`Ctrl+E`) y *Eliminar*, como botones y en el menú *Animes*. *Eliminar* va separado, abajo a la derecha, como en el boceto 2.
  - *Editar…* abre el mismo formulario relleno con el anime elegido y lo sustituye al guardar; *Cancelar* no cambia nada.
  - *Eliminar* pregunta antes, diciendo qué anime se va a borrar, y avisa de que no se puede deshacer.
  - Si no hay fila elegida, *Editar* y *Eliminar* avisan de qué hacer.
  - Extra: buscador por título mientras se escribe, sin distinguir mayúsculas; *Animes › Listado* quita la búsqueda.
