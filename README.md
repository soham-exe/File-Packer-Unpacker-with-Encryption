# 📦 File Packer-Unpacker (Encrypted Archiver)

![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![Type](https://img.shields.io/badge/Type-System_Programming-blue?style=for-the-badge)

## 🚀 Overview
**Packer-Unpacker** is a custom file archiving tool built in Java. It mimics the functionality of software like **WinRAR** or **Zip**, allowing users to combine multiple files into a single archive (`.pack`) and extract them back later.

Unlike standard archivers, this tool implements a **custom security layer** by encrypting file contents byte-by-byte using XOR encryption. It demonstrates core system programming concepts including **File I/O**, **Byte Stream Manipulation**, **Header Parsing**, and **Serialization**.

---

## ✨ Key Features
* **🗂️ File Packing (Archiving):** Traverses a directory and combines all valid files into a single binary file.
* **🔓 File Unpacking (Extraction):** Reads the binary archive, parses metadata, and reconstructs original files.
* **🔒 Built-in Encryption:** Secures file contents using a custom XOR algorithm (Key: `0x11`).
* **⚡ Memory Efficient:** Uses buffered reading/writing (1KB chunks) to handle large files without crashing RAM.
* **📝 Metadata Management:** Implements a custom 100-byte header system to track file names and sizes.

---

## 🏗️ Architecture & Logic

### 1. The Packed File Structure
The generated `.pack` file is a continuous stream of data. For every file added, a **Header** is written first, followed immediately by the **Encrypted Content**.

```text
[ Header (100 Bytes) ]  +  [ Encrypted Data (Variable Size) ]
           |
           v
---------------------------------------------------------------
|  File Name (Variable)  |  Space  |  File Size  |   Padding  |
---------------------------------------------------------------
```
### 2. Header Format

Each file entry starts with a fixed **100-byte header** containing:

-   **File Name:** To restore the original name upon unpacking.
    
-   **File Size:** To know exactly how many bytes to read for this file.
    
-   **Padding:** Whitespace to ensure the header is exactly 100 bytes, enabling consistent parsing.
    

### 3. Encryption Logic

The tool uses a symmetric XOR cipher.

-   **Encryption:** `Raw_Byte ^ Key (0x11) = Encrypted_Byte`
    
-   **Decryption:** `Encrypted_Byte ^ Key (0x11) = Raw_Byte`
    

----------

## 🛠️ Technology Stack

-   **Language:** Java (JDK 8+)
    
-   **APIs Used:** `java.io.File`, `FileInputStream`, `FileOutputStream`, `Scanner`
    
-   **Concepts:** Serialization, Buffer Management, Stream Processing.
    

----------

## ⚙️ Installation & Usage

### Prerequisites

-   Java Development Kit (JDK) installed.
    

### 1. Clone the Repository

Bash

```
git clone [https://github.com/soham-exe/File-Packer-Unpacker.git](https://github.com/soham-exe/File-Packer-Unpacker.git)
cd File-Packer-Unpacker

```

### 2. Compile the Code

Bash

```
javac src/Packer.java src/Unpacker.java

```

### 3. Run the Packer (To Archive)

Bash

```
java -cp src Packer

```

-   **Input:** Enter the folder path containing files (e.g., `MyData`).
    
-   **Output:** Enter the name for the archive (e.g., `backup.pack`).
    

### 4. Run the Unpacker (To Extract)

Bash

```
java -cp src Unpacker

```

-   **Input:** Enter the name of the packed file (e.g., `backup.pack`).
    
-   **Result:** Files are extracted to the current directory.
    

----------

## 📂 Project Structure

Plaintext

```
File-Packer-Unpacker/
│
├── src/
│   ├── Packer.java       // Logic for creating archives
│   └── Unpacker.java     // Logic for extracting archives
├── Example/			  // here are few .txt files that were packed then unpacked
|		├── Packed file
|		└── unpacked_files/...
├── README.md             // Documentation


```

----------

## 🚀 Future Scope

-   [ ] **Compression:** Implement Huffman Coding to reduce file size.
    
-   [ ] **GUI:** Create a Java Swing/JavaFX interface for drag-and-drop functionality.
    
-   [ ] **Password Protection:** Allow users to set their own encryption keys.
    

----------

## 👨‍💻 Author

**Soham Sachin Sonar**

-   [GitHub Profile](https://www.google.com/search?q=https://github.com/soham-exe)
    
-   [LinkedIn](https://www.google.com/search?q=https://linkedin.com/in/soham-sonar-a98400251)
    

----------

_This project is part of my System Programming portfolio._