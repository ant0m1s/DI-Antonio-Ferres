# Ficha de mi aplicación · Hito 0

- **Alumno/a:** Antonio Miguel Ferres Torres
- **Temática:** Anime (AnimeTeca: cada usuario guarda su colección de animes favoritos)
- **Qué gestiona:** Animes

## Campos

| # | Campo | Tipo de dato | Componente | Ejemplo de valor / opciones |
|---|-------|--------------|------------|-----------------------------|
| 1 | Título | texto | campo de texto | Naruto Shippuden |
| 2 | Estudio | texto | campo de texto | Studio Pierrot |
| 3 | Año de estreno | entero | selector numérico | 2007 (de 1960 a 2026) |
| 4 | Nº de episodios | entero | selector numérico | 500 (de 1 a 2000) |
| 5 | Mi nota | decimal | campo de texto | 8,5 (de 0 a 10) |
| 6 | Género | lista | lista desplegable | Shōnen / Shōjo / Seinen / Isekai / Mecha / Fantasía / Ciencia ficción / Deportes / Slice of life / Terror |
| 7 | Estado | opción | botones de opción | Viendo / Terminado / Pendiente |
| 8 | Lo recomiendo | sí/no | casilla | sí |

Obligatorios (marcados con `*`): Título, Género y Estado. La lista de géneros empieza por «Selecciona un género», que no se puede guardar. Estado siempre tiene una opción marcada (Viendo, por defecto).

## Pantallas

| Pantalla | Foto |
|----------|------|
| Inicio de sesión | `bocetos/1_inicio_sesion.png` |
| Ventana principal | `bocetos/2_ventana_principal.png` |
| Formulario de alta | `bocetos/3_formulario.png` |

### Ventana principal

- **Menús y sus opciones:**
  - Archivo: Cerrar sesión, Salir (`Ctrl+Q`)
  - Animes: Añadir anime… (`Ctrl+N`), Editar… (`Ctrl+E`), Eliminar, Listado (`Ctrl+L`)
  - Ayuda: Acerca de
- **Columnas de la tabla:** Título, Género, Mi nota, Estado

### Qué hace cada botón

- Inicio de sesión › **Entrar** (o tecla Intro): comprueba el usuario y la contraseña y abre la ventana principal. **Salir**: cierra la aplicación. **Mostrar contraseña** (casilla): enseña u oculta la contraseña. **Regístrate**: de momento muestra «Disponible próximamente.»
- Ventana principal › **Añadir anime…** (botón y menú): abre el formulario de alta vacío. **Listado**: quita la búsqueda y vuelve a mostrar todos los animes. **Acerca de**: muestra el nombre de la aplicación, la versión y el autor. **Cerrar sesión** (botón y menú): vuelve al inicio de sesión sin preguntar. **Salir** (botón, menú, `Ctrl+Q` y la X): pregunta antes de cerrar la aplicación.
- Ventana principal (tabla) › **Editar…** (botón y menú): abre el formulario, con el título «AnimeTeca - Editar Anime» y los datos del anime seleccionado; al guardar, sustituye al anterior. **Eliminar** (botón separado de los demás, abajo a la derecha, y menú): pide confirmación y borra el anime seleccionado. El buscador filtra la tabla por título mientras escribes, sin distinguir mayúsculas. Al pulsar una cabecera, la tabla se ordena por esa columna.
- Formulario › **Guardar** (o tecla Intro): comprueba los datos, guarda el anime y cierra el formulario. **Cancelar** (o la X): cierra sin guardar.

### Mensajes

Textos tal y como aparecen en el programa (título de la ventana del aviso entre paréntesis):

- Si falta el usuario o la contraseña (aviso «Faltan datos»): «Escribe el usuario y la contraseña.»
- Si el usuario o la contraseña están mal (error «No se puede entrar»): «El usuario o la contraseña no son correctos.» Se borra la contraseña y el cursor vuelve a ella.
- Si falta un campo obligatorio en el formulario (aviso «Revisa el formulario»): «Escribe el título para poder guardar.» / «Elige un género para poder guardar.» El cursor va al campo que falta.
- Si la nota no es un número (aviso «Revisa el formulario»): «La nota debe ser un número entre 0 y 10 (por ejemplo, 9,5)»
- Si la nota está fuera de rango (aviso «Revisa el formulario»): «La nota debe ser un número entre 0 y 10 (por ejemplo, 8,5)»
- Al pulsar «¿No tienes cuenta? Regístrate» en el inicio de sesión: «Disponible próximamente.»
- Acerca de (información «Acerca de AnimeTeca»): «AnimeTeca · Versión 0.3 (Hito 2) · Hecho por Antonio M. Ferres Torres · 2.º DAM · Desarrollo de Interfaces»
- Al salir (pregunta «Salir»): «¿Seguro que quieres salir de AnimeTeca?» con los botones [Sí] y [No].
- Contador de la ventana principal: «N animes en tu lista»
- Si se pulsa Editar sin elegir fila (información «Editar anime»): «Selecciona en la tabla el anime que quieres editar.»
- Si se pulsa Eliminar sin elegir fila (información «Eliminar anime»): «Selecciona en la tabla el anime que quieres eliminar.»
- Al eliminar (aviso «Eliminar anime»): «¿Seguro que quieres eliminar "Naruto Shippuden"? No se puede deshacer.» con los botones [Sí] y [No].
