# Assignment 2 - Playlist

## 1. About the project

This is a simple music playlist program written in Java.
It has three main classes: Artist, Song and Playlist.
The program allows users to add, remove and move songs.
Each song has its own number of plays and likes.
The same song can be in different playlists.

### UML Class Diagram

![Class diagram](docs/classes.png)

## 2. How to run

Java 17 or newer is required.

Compile the program:

```bash
javac -d out src/*.java
```

Run Main:

```bash
java -cp out Main
```

Run tests:

```bash
java -cp out LabTests
```

### Main output

![Main output](docs/screenshots/main.png)

### Test results

All 12 tests passed.

![Test results](docs/screenshots/test.png)

## 3. Explanation

### Why can getArtist() return the original object?

All fields in Artist are private and final.
There are no setters, so we cannot change the artist
after creating it.

### Why does getSongs() return a new array?

If we return the original array, someone can change
the playlist directly without using its methods.
Returning a copy protects the original array.

### Why is Playlist and Song an aggregation?

A song can exist without a playlist.
For example, I added the same song to Study and Night.
When I removed it from Study, it was still in Night.

### Bug and solution

During testing, the duration format depended on the
system language. Using Locale.ROOT fixed this problem
and made the output consistent.

## 4. AI usage

I used ChatGPT to help UML diagram and README.