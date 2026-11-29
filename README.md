# Terminal Badminton Tournament Bracket Creator
* Takes in names and ratings of players, outputs a bracket for tournament play based on rating matchups


## Project Goal: 
* Create a fully functioning bracket-creating algorithm. Players' stats and previous game information are used to balance brackets.

![Project Screenshot](System%20Diagram-1.png)
## How It Works:
* Number of players, player names, and individual ratings are entered by the user
* System pairs players up with corresponding ratings and empty spots are awarded to higher ranking players for automatic advancement
* Pairings are determined by matching up two lists that are sorted with different methods 
* Brackets are always made up of an even number of players, so odd players will include empty auto advance slots
* Bracket gets printed onto terminal and system prompts user if they want to save the bracket to a file

## Demo
- **[Video Walkthrough Link](https://youtu.be/ywSUbi9N3Aw)**


## Setup and Running

Install Java JDK 25 or newer and Git (any version)

Java Install : 
macOS : brew install --cask temurin@25
Windows : winget install EclipseAdoptium.Temurin.25.JDK
Linux : sudo apt install temurin-25-jdk

**Check if both are installed with "java -version", "javac -version", and "git --version"**

Run these commands to clone the repo on your local machine, compile the program, and run it
```bash
git clone https://github.com/mahiambur/CS-193-Final-Project---Badminton-Bracket.git bracket
cd bracket/src
javac Main.java Player.java
java Main.java
```


## Roadmap 
### MVP 
- [x] Read the number of players in bracket from terminal
- [x] Create Player class that stores player specific information
- [x] Prompt user for each player's name and rating
- [x] Sort players by rating so seed 1 is strongest player
- [x] Add empty slots to create a bracket with power of two
- [x] Pair strongest players with weakest ones
- [x] Build each individual round of tournament 
- [x] Format and print bracket to terminal 
- [x] Fix the bug where tied players appeared on screen twice

### V2.0+
- [x] Prompt user if they want to save bracket to a file
- [ ] Accomodate Singles and Doubles gameplay
- [ ] Load information about players through CSV instead of manual entries

### Stretch Goals
- [ ] Keep a running record of all the games played and an internal active score for each player
- [ ] Use different colors, fonts, and styles to give more vibrance
- [ ] Display the finished bracket with a visualization library for formatting

### Documentation
- [x] Create installation and setup intructions that are clear for user
- [x] Create a roadmap of all tasks completed


### MVP Scope: 
Takes players and their stats through the terminal
Arranges a bracket based on stats
Prints the finished bracket inside the terminal

### Future Goals: 
Integrate doubles and singles player functionality
Information about players can be taken in through a CSV file instead of the terminal
Add the brackets to a file and let the user download the file

### Tech Stack: 
Java - familiar with it from using it in class
JSON file - to store internal records
Libraries and tools: Java’s built-in Arrays, ArrayLists, and the java.io library
Data Sources: N/A; users manually input information; nothing is gathered from outside
