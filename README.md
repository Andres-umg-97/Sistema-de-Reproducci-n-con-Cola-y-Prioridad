# Sistema de Reproducción con Cola y Prioridad
Descripción
Este proyecto implementa un sistema de reproducción de canciones utilizando una estructura de datos tipo cola (Queue).

Se divide en dos módulos:
queue → Librería que contiene la implementación de QueueLinked.
queueHandler → Aplicación que utiliza la librería para simular una playlist con prioridad.

El sistema respeta:
FIFO (First In, First Out)
Prioridad sin usar PriorityQueue
Extensiones adicionales de funcionalidad

# Cómo compilar la librería (queue)

Ubicarse dentro de la carpeta del módulo queue:
cd queue
Compilar e instalar en el repositorio local de Maven:
mvn clean install
Esto generará el .jar e instalará la librería en:
C:\Users\TU_USUARIO\.m2\repository\

# Cómo instalar en local
El comando anterior (mvn clean install) ya realiza la instalación local en el repositorio de Maven (.m2), permitiendo que el módulo queueHandler pueda utilizar la dependencia.

# Cómo compilar el handler (queueHandler)

Ubicarse en la carpeta del módulo:
cd queueHandler
Compilar el proyecto:
mvn clean package
Esto generará el archivo:
target/queueHandler-1.0-SNAPSHOT.jar

# Cómo ejecutar desde consola
Desde la carpeta queueHandler, ejecutar:
java -cp target/queueHandler-1.0-SNAPSHOT.jar;RUTA_A_TU_LIBRERIA_QUEUE.jar umg.edu.gt.App
Ejemplo real:
java -cp target/queueHandler-1.0-SNAPSHOT.jar;C:\Users\Asus\.m2\repository\umg\edu\gt\data-structure\queue\queue\0.0.1-SNAPSHOT\queue-0.0.1-SNAPSHOT.jar umg.edu.gt.App

# Explicación del diseño
El sistema se diseñó separando responsabilidades:
La librería queue contiene únicamente la estructura de datos genérica.
El queueHandler contiene la lógica de negocio (playlist, prioridad, estadísticas).
Se creó una clase PriorityPlaylist que encapsula:
Dos colas internas (highPriority y normalPriority)
Control de inserción
Control de reproducción
Estadísticas acumulativas
Esto mantiene el código modular y reutilizable.

# Decisiones técnicas
No modificar la estructura base de la cola.
No utilizar PriorityQueue (restricción del ejercicio).
Implementar prioridad manual usando dos colas.
Mantener FIFO dentro de cada nivel.
Agregar estadísticas sin alterar la lógica principal.
La arquitectura respeta separación entre estructura de datos y lógica de aplicación.

# Cómo se implementó la prioridad
Se utilizaron dos colas internas:
highPriority → prioridad 1
normalPriority → prioridad 2
Reglas:
Siempre se intenta reproducir desde highPriority.
Si está vacía, se reproduce desde normalPriority.
Dentro de cada cola se respeta FIFO.
Ejemplo:
Alta:
A1, A2
Normal:
N1, N2, N3
Salida:
A1, A2, N1, N2, N3

# Cómo se manejó la simulación de duración
La duración de cada canción se simuló utilizando:
Thread.sleep(1000);
Esto permite que cada segundo de duración se represente con una pausa real de 1 segundo.
Durante la reproducción se muestra en consola:
[LOG] Playing: Song X | 3s / 10s
Esto simula el avance progresivo de la canción.

# Extensiones implementadas 
Se implementaron las siguientes mejoras:
Método addNext(Song song) para insertar una canción al frente de su nivel de prioridad.
Contador total de canciones reproducidas.
Tiempo total acumulado reproducido.
Estas extensiones agregan funcionalidad adicional sin romper el diseño original.
