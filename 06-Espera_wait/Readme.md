# Preguntes

## 1. Per què s’atura l’execució al cap d’un temps?
Arriba un moment en la que tots els fils queden en wait(), llavors el programa no pot avancar perque no hi ha ningu que els desperti.

## 2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70% (ferReserva)-30% (cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos

### 70 % reservar i 30 % cancel·lar

Hi ha més intents de reserva i l’esdeveniment tendeix a estar més ple. A la prova hi va haver 20 reserves, 15 cancel·lacions i 7 intents de cancel·lar reserves inexistents.

```java
if (random.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```text
Assistent-8 ha fet una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-4 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-2 ha cancel·lat una reserva. Places disponibles: 1
Assistent-7 ha fet una reserva. Places disponibles: 0
```

### 30 % reservar i 70 % cancel·lar

Hi ha més intents de cancel·lació. A la prova hi va haver 21 reserves, 19 cancel·lacions i 57 intents de cancel·lar reserves inexistents.

```java
if (random.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

```text
Assistent-0 ha fet una reserva. Places disponibles: 4
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-2 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
```

## 3. Per què cal la llista d’assistents?
La llista també permet saber qui té cada reserva. Per exemple, si l’Assistent-0 té una plaça i l’Assistent-9 intenta cancel·lar, el comptador tot sol no permet comprovar si l’Assistent-9 té dret a alliberar-la. La llista també permet detectar si un assistent intenta reservar més d’una vegada.
