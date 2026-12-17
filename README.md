# Kata 1 — Getting familiar with IntelliJ IDEA and the basic workflow

Software Engineering 2 · School of Computer Engineering · ULPGC

📹 **Explanatory video (≤ 7 min):** [video link](https://youtu.be/KmYdD27kRIk)

## Goal

The kata is about **automating the everyday use of the development environment**: creating a Java project from scratch in IntelliJ IDEA, running it, navigating it, debugging it and refactoring it, together with the basic Git and GitHub workflow.

The program itself is deliberately small. It has a domain class with private attributes, a constructor, query methods and calculated values, and a `main` that creates instances and prints the results to the console.

## The geometric figures family

The same microproject was built three times, and every repetition uses a different member of one family: **geometric figures**. All of them answer the same two questions, *what is your area?* and *what is your perimeter?*, so the scope stays the same and the repetitions can be compared.

Each figure changes the code in a small way, so no version is a copy of the previous one:

| Version | Figure | Attributes | Area | Perimeter | What is new |
|---|---|---|---|---|---|
| 1 | `Rectangle` | `width`, `height` (`int`) | `width * height` | `2 * (width + height)` | Base structure of the kata, with integer results only. |
| 2 | `Triangle` | `a`, `b`, `c` (`int`) | Heron's formula | `a + b + c` | The area is a `double` built on top of `perimeter()`, and the factory method `Triangle.equilateral(edgeSize)` creates a special case. |
| 3 | `Ellipse` | `hRadius`, `vRadius` (`double`) | `π * hRadius * vRadius` | Ramanujan's approximation | All values are `double`, the perimeter uses an approximation, and the factory method `Ellipse.circle(radius)` creates a special case. |

Going from one figure to the next changes three things: the attributes needed to describe the figure, the formulas behind the calculated values, and the special case the figure can represent.

`Ellipse` is the final version on `master`. `Rectangle` and `Triangle` remain available in the commit history.

## Requirements and dependencies

| Tool | Version |
|---|---|
| JDK | **21** |
| Maven | 3.9+ |
| IntelliJ IDEA | Project SDK set to JDK 21 |

There are no external libraries.

### JDK configuration

The `pom.xml` compiles for Java 21, so Maven must run on JDK 21 or newer. The `Java version` line of this command shows the JDK it is using:

```bash
mvn -version
```

When that line shows an older version, `JAVA_HOME` is set to a JDK 21 installation before compiling. In IntelliJ IDEA, the JDK is selected in *File → Project Structure → Project*.

## How to build and run

### From the command line

```bash
mvn clean compile
```

```bash
java -cp target/classes reivajh06.Kata1
```

Expected output:

```
Ellipse{Horizontal radius=5.0, Vertical radius=5.0}
Area: 78.53981633974483
Perimeter: 31.41592653589793

Ellipse{Horizontal radius=5.0, Vertical radius=10.0}
Area: 157.07963267948966
Perimeter: 48.44210548835644
```

### From IntelliJ IDEA

1. Open the project folder; IntelliJ detects it as a Maven project.
2. Select a JDK 21 SDK in *File → Project Structure → Project*.
3. Run `src/main/java/reivajh06/Kata1.java` with the ▶ icon next to `main`.

## Project structure

```
kata1/
├── .gitignore
├── .idea/                 # shared IntelliJ project settings
├── pom.xml
├── README.md
└── src/main/java/reivajh06/
    ├── Ellipse.java       # domain class
    └── Kata1.java         # entry point
```

The base package is `reivajh06`, the author's GitHub account name. It is used in place of `software.ulpgc` as the convention that identifies the owner of the code.

### Main classes

| Class | Responsibility |
|---|---|
| `Ellipse` | Domain class. It stores both radii in private final fields, exposes them through `hRadius()` and `vRadius()`, and calculates `area()` and `perimeter()`. `Ellipse.circle(radius)` creates an ellipse with equal radii. |
| `Kata1` | Entry point. It creates a circle and an ellipse and prints each one with its area and perimeter. It contains no calculations. |

### How the perimeter is calculated

An ellipse has no simple exact formula for its perimeter, so `perimeter()` uses Ramanujan's approximation:

```
π * (3 * (a + b) - √((3a + b) * (a + 3b)))
```

Here `a` and `b` are the two radii. When they are equal, the expression simplifies to `2 * π * r`, the perimeter of a circle.

## IntelliJ IDEA shortcuts

Shortcuts for the default Windows keymap:

| Shortcut | Purpose |
|---|---|
| `Shift` `Shift` | Search everywhere |
| `Ctrl+B` | Go to declaration |
| `Ctrl+Space` | Autocomplete |
| `Alt+Insert` | Generate constructors, getters and `toString` |
| `Ctrl+Alt+L` | Reformat code |
| `Shift+F6` | Rename using refactoring |
| `Shift+F10` | Run |
| `Shift+F9` | Debug |
| `Ctrl+F8` | Toggle a breakpoint |
| `F8` | Step over while debugging |
| `Alt+F8` | Evaluate an expression while debugging |
| `Ctrl+K` | Commit |
| `Ctrl+Shift+K` | Push |

## Git workflow

The repository is at <https://github.com/Reivajh06/kata1> and has two branches:

- `master`: main branch, containing the final version to be evaluated.
- `develop`: branch where the work is done.

Every repetition follows the same flow: commit on `develop`, integrate into `master` and push to GitHub.

```bash
git switch develop
```

```bash
git commit -m "Implement third version class: Ellipse class"
```

```bash
git switch master
```

```bash
git merge develop
```

```bash
git push origin master develop
```

## Kata repetitions

The kata was repeated three times with the same scope: domain class, `main` and execution. The small variation in each repetition is the figure, as described in [The geometric figures family](#the-geometric-figures-family). Each repetition can be identified in the commit history:

| Repetition | Tag | Commits | What was done |
|---|---|---|---|
| Setup | — | `4a6a8eb` | Project creation: `pom.xml`, `.gitignore` and IntelliJ settings. |
| 1 | [`v1.0.0`](https://github.com/Reivajh06/kata1/tree/v1.0.0) | `e72e2e0`, `0a6f446` | `Rectangle` class, then `Kata1` running and testing it. |
| 2 | [`v2.0.0`](https://github.com/Reivajh06/kata1/tree/v2.0.0) | `87eb859` | `Rectangle` replaced by `Triangle`, with `Kata1` adapted to it. |
| 3 | [`v3.0.0`](https://github.com/Reivajh06/kata1/tree/v3.0.0) | `e194563` … `HEAD` | `Triangle` replaced by `Ellipse`, with `Kata1` adapted to it. Final version on `master`. |

Any repetition can be run again by checking out its tag. For example, for `Triangle`:

```bash
git checkout v2.0.0
```

```bash
mvn clean compile
```

```bash
java -cp target/classes reivajh06.Kata1
```

## Verification

Verification was done manually by running each version and comparing its output with the values calculated from the formulas.

| Version | Input | Area | Perimeter |
|---|---|---|---|
| `Rectangle` | `10 x 20` | `200` | `60` |
| `Triangle` | Equilateral, edge `2` | `1.7320508075688772` (`√3`) | `6` |
| `Ellipse` | Circle, radius `5` | `78.53981633974483` (`25π`) | `31.41592653589793` (`10π`) |
| `Ellipse` | Radii `5` and `10` | `157.07963267948966` (`50π`) | `48.44210548835644` |

The final version was also checked from a clean clone of the public repository, in a folder other than the original one:

```bash
git clone https://github.com/Reivajh06/kata1.git
```

```bash
cd kata1
```

```bash
mvn clean compile
```

```bash
java -cp target/classes reivajh06.Kata1
```

The build finished with `BUILD SUCCESS` and the program printed the expected output shown above.

```
[INFO] BUILD SUCCESS
```

Both branches (`master` and `develop`) were checked on the remote and kept synchronized after integrating the final changes:

```bash
git ls-remote origin
```

The use of the debugger and the refactoring are shown in the [explanatory video](https://youtu.be/KmYdD27kRIkK).
