# EduShape 🎮

A simple Java Swing-based game where the player guesses the correct shape displayed on the screen.
Shapes are drawn with random colors, and the player earns points by selecting or typing the correct answer.

---

## 📌 Features

* Randomly generated shapes: **Square, Circle, Diamond, Triangle**
* Each shape is drawn with a **random color**
* Two ways to play:

  * **Keyboard controls:** Press `1` for Square, `2` for Diamond, `3` for Circle, `4` for Triangle
  * **Mouse controls:** Click the corresponding button
* **Scoring system:** Gain points for correct answers, reset score on wrong answers
* **High score tracking** during gameplay
* Exit the game anytime with the **Exit button** or `ESC` key

---

## 🖥️ Preview

When the game starts:

* A random shape is shown at the top of the screen.
* The bottom panel shows multiple-choice buttons.
* Score and high score are displayed on the right.

---

## 🚀 Getting Started

### Requirements

* **Java 8 or higher**
* Any IDE (IntelliJ IDEA, Eclipse, NetBeans) or just `javac` + `java` from terminal

### Run the Game

1. Clone this repository:

   ```bash
   git clone https://github.com/yourusername/ShapeGuessingGame.git
   cd ShapeGuessingGame
   ```
2. Compile the code:

   ```bash
   javac *.java
   ```
3. Run the game:

   ```bash
   java MyGame
   ```

---

## 🎮 Controls

| Action             | Key / Button             |
| ------------------ | ------------------------ |
| Guess **Square**   | `1` or *Square button*   |
| Guess **Diamond**  | `2` or *Diamond button*  |
| Guess **Circle**   | `3` or *Circle button*   |
| Guess **Triangle** | `4` or *Triangle button* |
| Exit game          | `ESC` or *Exit button*   |

---

## 📂 Project Structure

```
├── Circle.java
├── Diamond.java
├── Square.java
├── Triangle.java
├── Shape.java
├── GameScreen.java
├── GameScreen$ButtonListener.java
├── GameScreen$KeyboardTracker.java
├── MyGame.java
```

---

## 🛠️ Notes

* Source code is **decompiled** using FernFlower (IntelliJ IDEA).
* This project is for **educational/demo purposes** (basic Swing GUI, shapes, event handling).
* You can extend it by:

  * Adding more shapes
  * Introducing a timer/levels
  * Saving high scores to a file

---

## 📜 License

This project is open source under the [MIT License](LICENSE).

---
