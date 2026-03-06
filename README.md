# Conversor de Monedas
<p align="center">
  <img width="200" height="200" alt="Badge-Conversor" src="https://github.com/user-attachments/assets/92dceaf9-c11c-4093-b403-5cad3ef477d3" />
</p>
<p align="center">
  <img src="https://img.shields.io/badge/Estado-Finalizado-purple">
  <img src="https://img.shields.io/badge/Fecha%20de%20lanzamiento-Marzo%202026-gold">
</p>

## Índice
- [Descripción del proyecto](#descripción-del-proyecto)
- [Características de la aplicación y demostración](#características-de-la-aplicación-y-demostración)
- [Acceso al proyecto](#acceso-al-proyecto)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Licencia](#licencia)

---

## Descripción del proyecto

Proyecto hecho para el curso de 'Practicando con Java: Challenge Conversor de Monedas' ONE G9.

## Características de la aplicación y demostración

Una aplicación de consola que sirve para convertir disntintas monedas a otras con el valor que desees.
Esta es la interfaz que verás cuando ejecutes la aplicación:

<img width="815" height="332" alt="image" src="https://github.com/user-attachments/assets/e01c24b0-1034-4f95-ae9d-21bfc65d0f1f" />

Es una interfaz simple donde lo primero que veremos será la bienvenida a la aplicación y el menú de las diferentes opciones de monedas que tenemos para poder convertir.
La aplicación nos pedirá que indiquemos la opción de la primera moneda que queramos convertir.

Para este ejemplo haremos una conversión típica, quiero saber cuantos Dólares estadounidenses (USD) son 5000 Soles peruanos (PEN).
Así que digitaremos la opción de la moneda, en este caso para Soles peruanos, sería la opción Nro 2.

<img width="770" height="342" alt="image" src="https://github.com/user-attachments/assets/22e02433-d3ff-48ba-aab9-86e1b2cfda0e" />

Una vez ingresada la primera moneda a convertir ahora deberemos ingresar el monto que queremos convertir, por lo que ingresaremos 5000.

<img width="751" height="370" alt="image" src="https://github.com/user-attachments/assets/47b19af8-7ad1-40e6-a7f7-8b0248307959" />

Una vez ingresado el monto que queramos convertir, ahora nos pedirá que indiquemos la opción de la moneda a la cuál queramos convertir, por lo tanto, ingresaré la opción 1 (USD - Dólares estadounidenses)

<img width="644" height="210" alt="image" src="https://github.com/user-attachments/assets/940eea3b-ece2-4d4f-ab4c-49be41c406f1" />

Después de indicar la opción de la moneda que queramos convertir, la aplicación nos mostrará la conversión con las divisas de ese momento.

Si queremos hacer más conversiones, podemos ingresar 'S' o 's' después de una conversión para que la aplicación se reinicie.

## Acceso al proyecto

Para acceder a la aplicación debes seguir estos pasos:

- Descarga el comprimido del proyecto y alójalo donde gustes.
- Abrimos el proyecto usando el IDE de tu preferencia. Para este caso se usará IntelliJ IDEA.
- Al abrir el proyecto debemos importar una librería que nos permitirá hacer las consultas a la API de divisas de monedas.

<img width="342" height="238" alt="image" src="https://github.com/user-attachments/assets/55ccddb8-5767-4199-b925-dfbd3ddd4071" />
<img width="410" height="180" alt="image" src="https://github.com/user-attachments/assets/94c768f8-8fd1-4354-b72d-ac2ceed4659e" />
<img width="674" height="163" alt="image" src="https://github.com/user-attachments/assets/edbdd527-9d52-4ae4-9612-8dc131838d56" />

- Una vez importada la librería, debemos ir a src>lad>com>alura>conversor_moneda
y entrar a la clase OperacionesAPI. Allí veremos una variable API_KEY, donde debemos colocar nuestra API para que la aplicación pueda consultar las divisas con ExchangeRate-API. (Si no tienes una API KEY, puedes obtener una gratuitamente creando una cuenta en su sitio web: https://www.exchangerate-api.com/)

<img width="662" height="179" alt="image" src="https://github.com/user-attachments/assets/b8a0d1c4-242b-442c-a24e-3f5b574615c9" />

Luego de colocar nuestra API KEY ya podemos ejecutar la aplicación.

EXTRA:
Si deseas convertir todas las monedas de las que dispone ExchangeRate-API en lugar de las 10 más famosas que muestra la aplicación inicialmente, entramos a la clase MenuConversor donde veremos una variable monedas de tipo List<String[]> que llama a una función 'obtenerMonedas(false)'. Para obtener todas las monedas disponibles, cambiamos el 'mostrarTodo' a 'true'.

<img width="764" height="228" alt="image" src="https://github.com/user-attachments/assets/8bffe483-79dd-486b-9c4e-e3c3503bdc89" />
<img width="829" height="228" alt="image" src="https://github.com/user-attachments/assets/48077526-2c03-46b6-96bc-2fffe6719a14" />

Una vez hecho este cambio, iniciamos o volvemos a iniciar la aplicación y veremos que ahora el listado de 10 opciones disponibles es mucho mayor, pues ahora podremos convertir todas las monedas disponibles que tiene ExchangeRate-API.

<img width="475" height="405" alt="image" src="https://github.com/user-attachments/assets/42bcea7f-acf5-400f-9f22-be676b086b29" />
<img width="421" height="222" alt="image" src="https://github.com/user-attachments/assets/00019fc8-0e5f-458f-9b0a-69f578eb21a7" />

## Tecnologías utilizadas

Para la creación de este proyecto, se usó JAVA.

## Licencia

El proyecto es libre, no cuenta con licencia.



