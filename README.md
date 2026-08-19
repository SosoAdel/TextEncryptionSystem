# TextEncryptionSystem

A Java project for encrypting and decrypting text using secure keys and PIN validation.

## Project Overview

This project implements a simple encryption system using Java. It allows the user to:

- Set and change encryption keys
- Display all available keys
- Select a `SecureSentence` object
- Enter a sentence
- Encrypt a sentence using a selected key
- Decrypt an encrypted sentence
- Display the current sentence and its encryption status
- Display all `SecureSentence` objects
- Protect key-related operations with a system PIN

## Project Structure

```text
TextEncryptionSystem/
├── Project2.java
├── Key.java
├── SecureSentence.java
└── README.md
Classes

Project2.java

The main class that runs the system and provides the interactive menu.

It handles PIN setup and validation, menu choices, key selection, sentence selection, user input, and encryption/decryption operations.

Key.java

Represents an encryption key.

Each key contains:

* A unique ID
* Original characters
* Code characters
* A status indicating whether the key has been set

A key is valid when the original and code strings have the same length.

SecureSentence.java

Represents a sentence that can be encrypted or decrypted.

It stores:

* The sentence
* The key used
* Whether the sentence is currently encrypted

Main Features

PIN Validation

The system requires a 4-digit PIN that cannot start with 0. Invalid input causes the user to enter the PIN again.

Key Management

The system supports three key objects.

For example:
Original: abc
Code:     xyz
The mapping is:
a → x

b → y

c → z

Encryption

Each character in the sentence is searched for in the original key. If the character exists, it is replaced by the corresponding character in the code. Characters not included in the key remain unchanged.

Decryption

Decryption performs the reverse operation: the encrypted character is searched for in the code and the corresponding original character is restored.

Multiple SecureSentence Objects

The program creates two SecureSentence objects, and the user can select which sentence object to work with.

Java Concepts Practiced

* Classes and Objects
* Constructors
* Encapsulation
* private and public members
* Static variables
* Methods and parameters
* Return values
* Boolean validation
* if / else
* switch
* do-while loops
* for loops
* String manipulation
* charAt()
* indexOf()
* Scanner
* Object references
* Interaction between classes

Learning Goal

The goal of this project is to practice Object-Oriented Programming in Java by building a small interactive encryption and decryption system using multiple classes and objects.


Note

This is an educational encryption project intended for learning Java and Object-Oriented Programming concepts. It is not intended to provide production-level cryptographic security.
