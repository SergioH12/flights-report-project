# ✈️ Flights & Airports CSV Processor (Scala)

## 📖 Descripción del proyecto
Esta aplicación desarrollada en **Scala** procesa un dataset en formato **CSV** con información de vuelos y aeropuertos para generar **ficheros serializados** con los siguientes criterios:

- Datos de **vuelos no retrasados** filtrados por un subconjunto de aeropuertos de origen.
- Datos de **aeropuertos de destino** cuyos vuelos sí hayan sufrido retraso.

La ejecución de la aplicación se controla mediante parámetros definidos en un fichero de configuración (`application.conf`).

---

## 📁 Archivos incluidos en el proyecto

El proyecto base incluye los siguientes recursos:

- `built.sbt` → Dependencias y configuración de compilación.
- Carpeta `project/` → Configuración interna para SBT.
- Carpeta `src/` → Código fuente de la aplicación y fichero de configuración.
- `flights.csv` → Dataset principal con datos de vuelos y aeropuertos.

---

## 🧠 Partes principales de la aplicación

El proyecto está estructurado en 4 módulos funcionales:

1. **Carga de datos**
2. **Procesamiento y filtrado**
3. **Generación de ficheros serializados**
4. **Tests unitarios**

---

## 🏗️ Estructura del código

```

src
├── main
│   ├── resources
│   │   └── reference.conf
│   └── scala
│       ├── Airport.scala
│       ├── FileUtils.scala
│       ├── FlightDate.scala
│       ├── Flight.scala
│       ├── FlightsFileReport.scala
│       ├── FlightsLoaderApp.scala
│       ├── FlightsLoaderConfig.scala
│       ├── Row.scala
│       └── Time.scala
└── test
    ├── resources
    │   └── test_data.csv
    └── scala
        └── org.ntic.flights
            ├── data
            │   ├── FlightDateTest.scala
            │   ├── FlightTest.scala
            │   ├── RowTest.scala
            │   └── TimeTest.scala
            ├── FileUtilsTest.scala
            └── TestData.scala

```

---

## ▶️ Cómo ejecutar la aplicación

1. Asegúrate de estar en la raíz del proyecto.
2. Compila el proyecto:

```sh
sbt compile
````

3. Ejecuta la aplicación:

```sh
sbt run
```

Los parámetros de entrada (como los aeropuertos a filtrar o rutas de salida) se configuran en `application.conf`.

---

## ✅ Tests

Ejecuta los tests unitarios con:

```sh
sbt test
```

Puedes añadir más tests si lo deseas en la carpeta `src/test/scala/`.

---

## 📦 Salida esperada

La aplicación generará (según configuración):

* Un fichero serializado con **vuelos no retrasados** desde ciertos aeropuertos de origen.
* Un fichero serializado con **aeropuertos de destino** que sí tuvieron vuelos retrasados.

---

## 🛠️ Tecnologías utilizadas

* Scala
* SBT
* Typesafe Config
* Manejo de CSV y serialización de objetos

---
Proyecto realizado como práctica académica de procesamiento de datos en Scala.
