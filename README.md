# 🎨 Computer Graphics Coursework & Interactive 2D Application

[![Java](https://img.shields.io/badge/Java-SE%208%2B-orange.svg)](https://www.oracle.com/java/)
[![GUI](https://img.shields.io/badge/GUI-Java%20Swing%20%2F%20AWT-blue.svg)]()
[![University](https://img.shields.io/badge/Al--Aqsa%20University-FCIT-darkgreen.svg)]()
[![Status](https://img.shields.io/badge/Course-Completed-success.svg)]()

---

## 📌 Student & Course Information
* **Student Name:** Deema Mohammed AL-Maqadma
* **University ID:** 2320230766
* **University:** Al-Aqsa University - Faculty of Computing & Information Technology
* **Department:** Computer Science
* **Course:** Computer Graphics (Theory & Practical)
* **Instructors:** 
  * **Theory:** Dr. Riham Zeyad
  * **Practical / Lab:** Eng. Ibrahim Iyad Abd Al Jawwad

---

## 📖 Overview
This repository contains the full academic and practical portfolio for the **Computer Graphics** course. It bridges low-level mathematical rasterization algorithms with high-level graphical application development using **Java Swing** and **AWT**.

The repository covers:
1. **Theoretical Foundations & Algorithmic Implementation:** DDA line algorithm, Bresenham's integer line algorithm, Midpoint circle and ellipse generation, and 2D/3D composite geometric transformations.
2. **Interactive 2D Graphics:** Custom drawing using `JPanel` and `Graphics2D`, multi-shape scene composition, timer-based animation loops (`repaint()`), collision physics (boundary bounce), and interactive event handling (`KeyListener` and `JButton`).

---

## 📂 Repository Structure

```text
├── src/
│   ├── Assignments/
│   │   ├── Assignment1.java        # Static scene (Squares, Oval, Axes, Polygon, Polyline)
│   │   └── Assignment2.java        # Animated bouncing ball with real-time arrow key control
│   └── Project/
│       └── FinalProject.java       # Complete Interactive 2D Graphics Application
├── slides/                         # Academic Lecture Slides (PDF format)
├── screenshots/                    # Output execution captures
│   ├── image1.png                  # Assignment 1 execution screenshot
│   ├── image2.png                  # Assignment 2 execution screenshot
│   └── image3.png                  # Final Project execution screenshot
├── CHAPTERS_SUMMARY.md             # Consolidated reference notes (Chapters 1 to 5)
└── README.md                       # Main Course Documentation
```
---

## 🚀 Projects & Assignments Portfolio

### 1️⃣ Assignment 1: Basic Shapes & Structured Static Scene
* **Class:** `Assignments.Assignment1`
* **Objective:** Design an organized, coordinate-accurate graphical scene using primitive drawing methods.
* **Key Features:**
  * Master framing rectangle bounding the canvas.
  * Three consecutive outline squares systematically distributed using a `for` loop.
  * Symmetrically positioned filled oval between the second and third squares.
  * Cartesian X and Y coordinate axes.
  * Custom triangle constructed with the `Polygon` class.
  * Open zigzag contour drawn with `drawPolyline`.
  * Permanent identification text using `drawString`.

<div align="center">
  <img src="screenshots/Assignment1.jpg" alt="Assignment 1 Output" width="550"/>
  <p><em>Figure 1: Assignment 1 Output Showcase</em></p>
</div>

---

### 2️⃣ Assignment 2: Real-Time Animation & Keyboard Control
* **Class:** `Assignments.Assignment2`
* **Objective:** Combine automated timer-driven animation with interactive user control over a single graphical element.
* **Key Features:**
  * Solid circular primitive rendered via `fillOval`.
  * Automated 60fps movement loop powered by `javax.swing.Timer` and `actionPerformed`.
  * Real-time 4-wall collision detection and bouncing (`this.getWidth()` / `this.getHeight()`).
  * Direct manual velocity adjustments using keyboard arrow keys (`KeyListener`, `VK_UP`, `VK_DOWN`, `VK_LEFT`, `VK_RIGHT`).
  * Student identification header displayed in real-time.

<div align="center">
  <img src="screenshots/Assignment2a.jpg" alt="Assignment 2 Output" width="550"/>
  <img src="screenshots/Assignment2b.jpg" alt="Assignment 2 Output" width="550"/>
  <p><em>Figure 2: Assignment 2 Running Animation</em></p>
</div>

---

### 🌟 Final Project: Interactive 2D Graphics Application
* **Class:** `Project.FinalProject`
* **Objective:** A comprehensive 2D desktop application integrating static scene layout, dual dynamic objects (autonomous and player-controlled), boundary physics, and GUI widgets.
* **Key Features & Architecture:**
  1. **Rich Static Layout (10 Marks):** Outer canvas boundary, repetitive squares generated via loops, stationary filled circle, `Polygon` triangle, `Polyline` zigzag pattern, and student credentials.
  2. **Automated Bouncing Object (7 Marks):** Autonomous bouncing red sphere driven by a 20ms timer, executing edge-reflection logic against all canvas boundaries.
  3. **Player-Controlled Entity (2 Marks):** Independent black square ("Player") responsive to arrow keys with boundary clipping to avoid escaping the visible frame.
  4. **GUI Background Selector (1 Mark):** A dedicated `JButton` labeled `"set background"` hooked to `JColorChooser`. Features non-focusable configuration (`setFocusable(false)`) to prevent stealing key focus from the active player.

<div align="center">
  <img src="screenshots/FinalProjecta.jpg" alt="Final Project Application" width="620"/>
  <img src="screenshots/FinalProjectb.jpg" alt="Final Project Application" width="620"/>
  <p><em>Figure 3: Final Project Running Application</em></p>
</div>

---

## 🧠 Summary of Core Theoretical Concepts

| Topic | Primary Method / Algorithm | Key Principle |
| :--- | :--- | :--- |
| **Line Generation** | DDA Algorithm | Incremental floating-point additions of slope $m = \frac{\Delta y}{\Delta x}$, rounded to nearest integer. |
| **Line Generation** | Bresenham's Algorithm | Fast integer-only decision parameter ($p_k = 2\Delta y - \Delta x$) choosing between East and North-East pixels. |
| **Circle Generation**| Midpoint Circle Algorithm | 8-way octant symmetry testing midpoint $M$ against implicit function $x^2 + y^2 - r^2$. |
| **Ellipse Generation**| Midpoint Ellipse Algorithm| 4-way quadrant symmetry split into Region 1 ($|m| < 1$) and Region 2 ($|m| \ge 1$). |
| **Transformations** | Homogeneous Coordinates | $3\times3$ (2D) and $4\times4$ (3D) affine matrices multiplied right-to-left for composite operations. |

---

## 🛠️ Build and Execution Instructions

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or newer.
* **IDE:** NetBeans IDE (recommended) or IntelliJ IDEA.

### Execution
1. Clone the repository:
   ```bash
   git clone https://github.com/Deema-AL-Maqadma/ComputerGraphicsLap.git
   ```
2. Open the project in your IDE.
3. Locate the desired file under the `src/` directory:
* `src/Assignments/Assignment1.java`
* `src/Assignments/Assignment2.java`
* `src/Project/FinalProject.java`
4. Run the file directly (`Shift + F6` in NetBeans or the Green Play Icon in IntelliJ).
5. For the Final Project:
* Steer the player object using the **Arrow Keys**.
* Click **"set background"** to customize the canvas color dynamically.
