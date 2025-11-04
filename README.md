# 🧮 Tarea 5 – Java: Lectura, Escritura, Configuración y Encriptación de Ficheros

## 🎓 Objetivo General
Esta tarea trabaja tres niveles de complejidad progresiva sobre el manejo de ficheros en Java:
1. **Nivel 1** → Lectura recursiva de directorios y escritura en un fichero de texto.  
2. **Nivel 2** → Parametrización mediante un archivo de configuración.  
3. **Nivel 3** → Encriptación y desencriptación de los ficheros generados usando AES.

---

## 🧩 Nivel 1 – Lectura y escritura de directorios

### 🧠 Descripción
Implementa un programa que:
1. Solicita al usuario, por consola, el **nombre de un directorio**.  
2. Recorre ese directorio **de forma recursiva** (mostrando tanto subdirectorios como ficheros).  
3. Guarda toda la estructura en un fichero `.txt`.
4. Finalmente, serializa un objeto pedido por consola en un archivo '.ser' y lo deserializa usando flujos de bytes.

### 📂 Archivos relevantes
- `Main.java`
- `Exercise1.java`
- `Exercise2.java`
- `Exercise3.java`
- `Exercise4.java`
- `Exercise5.java`
- `e5_Person.java`

### ✨ Características principales
- Entrada por consola usando `Scanner`.
- Recorrido recursivo con `File.listFiles()`.
- Escritura del resultado en: `resources/tree.txt`.
- Incluye control de errores (directorios inexistentes, permisos, etc.).
- Usa `trim()` en la entrada del usuario para evitar espacios extra.

### 📘 Ejemplo de salida
```
D level1 - 2025-10-27 22:48:52
  D app - 2025-10-27 22:39:07
    F Main.class - 2025-10-30 11:40:42
  D model - 2025-10-29 15:04:23
    F Exercise1.class - 2025-10-30 11:40:42
    F Exercise2.class - 2025-10-30 11:40:42
    F Exercise3.class - 2025-10-30 11:40:42
    F Exercise4.class - 2025-10-30 11:40:42
    F Exercise5.class - 2025-10-30 11:40:42
    F e5_Person.class - 2025-10-30 11:40:42
```

### ▶️ Ejecución

Compilación:
```bash
javac -d bytecode src/level1/app/*.java src/level1/utils/*.java
```

Ejecución:
```bash
java -cp bytecode level1.app.Main
```

El programa mostrará las opciones y pedirá por consola el directorio de entrada a ser leído y la ruta y nombre del fichero .TXT a crear.

---

## 🧩 Nivel 2 – Parametrización con archivo de configuración

### 🧠 Descripción
Este nivel reutiliza el programa del nivel 1, pero ahora los parámetros se leen desde un fichero de configuración (`.properties`), de modo que el usuario no debe introducirlos manualmente.

### 📂 Archivos relevantes
- `Main.java`
- `ConfigurableDirectorySaver.java`
- `resources/config.properties`

### ⚙️ Ejemplo de `config.properties`
```properties
# Directory to read
source.directory=bytecode

# Output file path (relative)
target.file=resources/tree_configured.txt
```

### 📘 Ejemplo de salida
Igual que en el nivel anterior, pero los datos de entrada se leen automáticamente desde el archivo `config.properties`.
[D] level1
    [D] app
        [F] Main.class
    [D] model
        [F] Exercise1.class
        [F] Exercise2.class
        [F] Exercise3.class
        [F] Exercise4.class
        [F] Exercise5.class
        [F] e5_Person.class
[D] level2
    [D] app
        [F] Main.class
    [D] utils
        [F] ConfigurableDirectorySaver.class
[D] level3
    [D] app
        [F] Main.class
    [D] utils
        [F] Encryptor.class

### ▶️ Ejecución
Compilación:
```bash
javac -d bytecode src/level2/app/*.java src/level2/utils/*.java
```

Ejecución:
```bash
java -cp bytecode level2.app.Main
```

---

## 🧩 Nivel 3 – Encriptación y desencriptación con AES

### 🧠 Descripción
Crea una utilidad para **encriptar** y **desencriptar** los ficheros `.txt` generados en los niveles anteriores.  
Se usa el algoritmo **AES (Advanced Encryption Standard)** con modo **CBC** y relleno **PKCS5Padding**.

### 📂 Archivos relevantes
- `Encryptor.java`
- `Main.java`

### 🔐 Conceptos clave
- **AES (Advanced Encryption Standard)**: algoritmo simétrico, usa la misma clave para cifrar y descifrar.  
- **CBC (Cipher Block Chaining)**: cada bloque se cifra usando el anterior, haciendo el proceso más seguro.  
- **IV (Initialization Vector)**: valor aleatorio que se guarda al inicio del fichero cifrado.  
- **PKCS5Padding**: técnica para ajustar los datos al tamaño de bloque de 16 bytes.

### 📘 Ejemplo de código de configuración
```java
String key = "1234567890123456"; // clave de 16 bytes (AES-128)
String inputFile = "resource/tree_configured.txt";
String encryptedFile = "resources/encrypted_tree.aes";
String decryptedFile = "resources/decrypted_tree.txt";
```

### ▶️ Ejecución

Compilación:
```bash
javac -d bytecode src/level3/app/*.java src/level3/utils/*.java
```

Ejecución:
```bash
java -cp bytecode level3.app.Main
```

### 📄 Resultado esperado
1. Se genera un fichero encriptado:  
   `resources/encrypted_tree.aes`
2. Luego se desencripta y crea:  
   `resources/decrypted_tree.txt`
3. Ambos procesos muestran mensajes informativos por consola.

---

## ⚙️ Estructura de directorios sugerida

```
1.5.JavaUtils/
├─ src/
│  ├─ level1/
│  │  ├─ app/
│  │  │  └─ Main.java
│  │  └─ utils/
│  │     └─ Exercise1.java
│  │     └─ Exercise2.java
│  │     └─ Exercise3.java
│  │     └─ Exercise4.java
│  │     └─ Exercise5.java
│  │     └─ e5_Person.java
│  ├─ level2/
│  │  ├─ app/
│  │  │  └─ Main.java
│  │  └─ utils/
│  │     └─ ConfigurableDirectorySaver.java
│  ├─ level3/
│  │  ├─ app/
│  │  │  └─ Main.java
│  │  └─ utils/
│  │     └─ Encryptor.java
│  └─ resources/            # contiene ficheros de recursos (configuración y resultados)
│     └─ config.properties
│     └─ tree.txt
│     └─ tree_configured.txt
│     └─ encrypted_tree.aes
│     └─ decrypted_tree.txt
│     └─ person.ser
│
├─ bytecode/               # contiene los .class compilados
├─ .gitignore
└─ README.md
```

---

## 🧾 .gitignore

> ⚠️ En esta tarea **sí** se deben subir los `.class` dentro del directorio `bytecode/`, por lo que **no se excluyen**.

---

## 🧠 Conclusión
Esta tarea muestra cómo pasar de un código rígido y dependiente del usuario a una aplicación flexible, configurable y con una capa de seguridad real.  
Además de practicar el manejo de ficheros, introduce principios de **abstracción**, **parametrización** y **criptografía simétrica**, útiles para aplicación robusta.

---

✍️ *Autor: Carlos Alberto Garzón Bedoya  
📚 *Curso Java Backend – IT Academy*
