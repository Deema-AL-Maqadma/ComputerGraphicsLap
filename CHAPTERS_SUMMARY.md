تعالي نرتّب كل هذه النقاط خطوة بخطوة وبأبسط طريقة ممكنة حتى تبدئي بالتطبيق وأنتِ مطمئنة تماماً:

---

### أولاً: توضيح تسليم المشروع وستركشر النت بينز (NetBeans Structure)

#### 1. كيف ترتبين الملفات داخل نفس الـ Repo على GitHub؟
نعم، **لا داعي لعمل ريبو جديد إطلاقاً**. داخل نفس المستودع، الترتيب يكون هكذا داخل مجلد `src`:
```text
src/
├── Assignments/
│   ├── Assignment1.java
│   └── Assignment2.java
└── Project/
    └── FinalProject.java
```
بهذا الشكل، كل شيء محفوظ في مكان واحد ومنظم.

#### 2. ماذا يقصد المهندس بـ "ملف مضغوط يحتوي ستركشر النت بينز"؟
النت بينز عندما ينشئ أي مشروع، يضع الكود داخل مجلد يحتوي على ملفات تشغيل خاصة بالبرنامج:
```text
اسم_المشروع/
├── nbproject/         <-- هذه ملفات إعدادات النت بينز (هي المقصودة بـ Structure)
├── build.xml          <-- ملف البناء والتشغيل
└── src/               <-- مجلد الكود البرمجي (بداخله مجلد Project وفيه FinalProject.java)
```
* **المطلوب منكِ للتسليم:**
  * إذا كان مشروعكِ الحالي في النت بينز يحتوي على الواجبات والمشروع معاً، يمكنكِ تسليم **مجلد المشروع كاملاً** بعد ضغطه كملف `.zip`.
  * أو إذا قمتِ بإنشاء مشروع جديد في النت بينز باسم `ComputerGraphics_FinalProject` ووضعتِ بداخله كود `FinalProject.java`، فإنكِ تقومين بضغط هذا المجلد بالكامل كـ `.zip`.
  * **المهم ألا ترسلي ملف `FinalProject.java` بمفرده كملف نصي**، بل ترسلين المجلد الذي يحتوي على مجلد `nbproject` بداخله.

---

### ثانياً: كيف يعمل المشروع عند الضغط على Run؟ وكيف تلتقطين لقطة الشاشة (Screenshot)؟

عندما تشغلين ملف `FinalProject.java` بالنت بينز (`Shift + F6` أو زر Play الأخضر)، هذا ما سيحدث تلقائياً:
1. **الرسم الثابت:** ستفتح نافذة أبعادها $650 \times 650$، ويظهر فيها الإطار الخارجي، اسمكِ ورقمكِ الجامعي في الأعلى، الخط المتعرج، الـ 3 مربعات، الدائرة البرتقالية، والمثلث الأخضر.
2. **الحركة التلقائية (Timer):** ستبدأ الكرة الحمراء بالحركة فوراً وتصطدم بالجدران وترتد (تتحرك بنفسها دون أي تدخل منكِ).
3. **التحكم باللاعب (Keyboard):** ستشاهدين مربعاً أسود مكتوباً عليه `Player`. اضغطي على **أسهم لوحة المفاتيح (يمين، يسار، فوق، تحت)** وسيتحرك المربع في كل الاتجاهات فوراً.
4. **تغيير الخلفية (Button):** ستجدين في أسفل النافذة زراً مكتوباً عليه `set background`، إذا ضغطتِ عليه ستفتح لكِ نافذة منبثقة لاختيار الألوان، اختاري أي لون فاتح (مثلاً أصفر هادئ أو سماوي) واضغطي OK لتتغير خلفية اللوحة بالكامل.

#### كيف تأخذين لقطة الشاشة المطلوبة للتسليم؟
المهندس في السيلبس طلب:
> *"One screenshot of the running application showing: The static scene, The animated object, The keyboard-controlled object, and Student name/ID"*

* **الخطوات للحصول على لقطة مثالية:**
  1. شغّلي البرنامج.
  2. اضغطي على أسهم الكيبورد وحرّكي المربع الأسود قليلاً عن مكانه الأصلي (ليثبت أنكِ تحكمتِ به).
  3. التقطي الشاشة (`PrtScn` أو أداة `Snipping Tool`) بينما الكرة الحمراء في منتصف الشاشة تتحرك، وتأكدي أن اسمكِ ورقمكِ الجامعي في قمة النافذة ظاهران بوضوح.
  4. احفظي الصورة باسم `final_project_screenshot.png` (أو `image3.png`).

---

### ثالثاً: ملف ملخص الشباتر الخمسة (`CHAPTERS_SUMMARY.md`)

أنشئي ملفاً جديداً في الـ Repo باسم **`CHAPTERS_SUMMARY.md`** والصقي فيه التلخيص الشامل التالي المستخرج من شروحات المهندس:

```markdown
# 📚 Computer Graphics - Comprehensive Chapters Summary (Ch 1 - Ch 5)
**Prepared for:** Computer Graphics Practical Course  
**Student:** Deema Mohammed AL-Maqadma | **ID:** 2320230766  
**Instructor:** Eng. Ibrahim Iyad Abd Al Jawwad  

---

## 📌 Chapter 1: Introduction & Basic Shapes
* **Core Architecture:**
  * `JFrame`: النافذة الرئيسية للبرنامج (الحاوية الخارجية، شريط العنوان، زر الإغلاق).
  * `JPanel`: لوحة الرسم البيضاء التي توضع داخل النافذة وتتم عليها كل العمليات.
  * `Graphics g`: كائن الرسم (القلم والأدوات التي يوفرها النظام).
  * `paintComponent(Graphics g)`: الدالة المسؤولة عن الرسم؛ تُستدعى تلقائياً عند ظهور النافذة أو تغيير حجمها أو استدعاء `repaint()`.
  * `super.paintComponent(g);`: سطر إلزامي في بداية الدالة لمسح محتوى اللوحة القديم ومنع تداخل الرسومات وتشوهها.

* **Basic Drawing Methods:**
  * Line: `g.drawLine(x1, y1, x2, y2);`
  * Rectangle Outline: `g.drawRect(x, y, width, height);`
  * Filled Rectangle: `g.fillRect(x, y, width, height);`
  * Oval/Circle Outline: `g.drawOval(x, y, width, height);` (إذا تساوى العرض والارتفاع ترسم دائرة).
  * Filled Oval/Circle: `g.fillOval(x, y, width, height);`
  * Arc: `g.drawArc(x, y, width, height, startAngle, arcAngle);` (الزوايا تقاس بالدرجات).
  * Rounded Rectangle: `g.drawRoundRect(x, y, width, height, arcWidth, arcHeight);`

---

## 📌 Chapter 2: Draw vs Fill & Coordinate System
* **Coordinate System (نظام الإحداثيات):**
  * نقطة الأصل `(0, 0)` تقع في **الزاوية العلوية اليسرى (Top-Left)**.
  * زيادة $X$: حركة نحو **اليمين**.
  * نقصان $X$: حركة نحو **اليسار**.
  * زيادة $Y$: حركة نحو **الأسفل** (عكس الرياضيات المألوفة).
  * نقصان $Y$: حركة نحو **الأعلى**.
  * في `drawRect(x, y, w, h)` و `drawOval(x, y, w, h)`: الإحداثيات `(x, y)` تمثل الركن الأيسر العلوي للمربع أو المستطيل المحيط بالشكل.

* **Draw vs Fill:**
  * `draw...()`: يرسم الإطار الخارجي فقط ويبقى الداخل مفرغاً.
  * `fill...()`: يلون الشكل بالكامل باللون الحالي.
* **Colors:**
  * نستخدم `g.setColor(Color.RED);` قبل رسم الشكل، ويبقى اللون سارياً حتى تغييره بلون آخر.

---

## 📌 Chapter 3: Patterns, Loops, Polygons & Polylines
* **Using Loops:**
  * لتكرار الأشكال بمسافات منتظمة: `الموقع = البداية + (i * المسافة)`.
* **Polygon (المضلع المغلق):**
  * مضلع مغلق يصل آخر نقطة بأول نقطة تلقائياً:
    ```java
    Polygon p = new Polygon();
    p.addPoint(x, y);
    g.drawPolygon(p); // or g.fillPolygon(p);
    ```
* **Polyline (الخط المتعرج المفتوح):**
  * سلسلة خطوط متصلة ولكنها **تبقى مفتوحة**:
    ```java
    g.drawPolyline(xPoints, yPoints, numberOfPoints);
    ```
* **Drawing Text:**
  * `g.drawString("Text Here", x, y);` حيث `(x, y)` تمثل خط الأساس الذي يبدأ منه النص.

---

## 📌 Chapter 4: Animation using Timer & repaint()
* **Animation Cycle (دورة التحريك):**
  $$\text{Timer Tick} \longrightarrow \text{actionPerformed()} \longrightarrow \text{Update (X, Y)} \longrightarrow \text{repaint()} \longrightarrow \text{paintComponent()}$$
* **Rules:**
  * نستخدم `javax.swing.Timer` حصراً، ولا نستخدم `while(true)` لأنها تجمد البرنامج.
  * لتسريع الحركة: إما نقلل زمن المؤقت (Delay بالملي ثانية) أو نزيد مقدار الخطوة (`dx`, `dy`).
* **Bounce Logic (الارتداد عند الحواف):**
  * نقارن موقع الشكل مع أبعاد اللوحة الحالية:
    * أفقياً: `if (x <= 0 || x + width >= getWidth()) dx = -dx;`
    * رأسياً: `if (y <= 0 || y + height >= getHeight()) dy = -dy;`

---

## 📌 Chapter 5: Keyboard Events (KeyListener)
* **Setup in Constructor:**
  ```java
  addKeyListener(this);
  setFocusable(true); // شرط أساسي لاستقبال ضغطات المفاتيح
  ```
* **Methods to Implement:**
  * `keyPressed(KeyEvent e)`: تُستدعى لحظة الضغط على المفتاح (وهي المناسبة لتحريك الأشكال).
  * `keyReleased(KeyEvent e)`: عند رفع الإصبع.
  * `keyTyped(KeyEvent e)`: لكتابة الأحرف العادية (لا تعمل مع الأسهم).
* **Arrow Keys Movement:**
  * `KeyEvent.VK_UP` $\rightarrow$ إنقاص $Y$ (`y -= step`).
  * `KeyEvent.VK_DOWN` $\rightarrow$ زيادة $Y$ (`y += step`).
  * `KeyEvent.VK_LEFT` $\rightarrow$ إنقاص $X$ (`x -= step`).
  * `KeyEvent.VK_RIGHT` $\rightarrow$ زيادة $X$ (`x += step`).
  * بعد تحديث الموقع في `keyPressed`، يجب استدعاء `repaint()` فوراً لعرض الحركة.
```

---

### رابعاً: ملف الـ `README.md` الرئيسي للمستودع كاملاً

أنشئي (أو استبدلي) ملف **`README.md`** في المجلد الرئيسي للـ Repo بهذا المحتوى المتكامل والشامل، مع تخصيص أماكن جاهزة لصور الأسايمنت والمشروع:

```markdown
# 🎨 Computer Graphics Course Repository

[![Java](https://img.shields.io/badge/Java-SE%208%2B-orange.svg)](https://www.oracle.com/java/)
[![Swing](https://img.shields.io/badge/GUI-Java%20Swing-blue.svg)]()
[![Status](https://img.shields.io/badge/Course-Completed-success.svg)]()

> **Course:** Computer Graphics (Theory & Practical)  
> **University:** Al-Aqsa University - Faculty of Computing & Information Technology  
> **Student Name:** Deema Mohammed AL-Maqadma  
> **Student ID:** 2320230766  
> **Instructor (Theory):** Dr. Riham Zeyad  
> **Instructor (Lab):** Eng. Ibrahim Iyad Abd Al Jawwad  

---

## 📖 About This Repository
This repository contains the complete coursework, lab exercises, assignments, and the final project for the **Computer Graphics** course. It bridges the gap between **theoretical graphics algorithms** (mathematical foundations, scan conversion, rendering pipelines) and **practical application development** using Java Swing and 2D Graphics.

---

## 📑 Course Syllabus & Core Concepts Learned

### 1. Theoretical Foundations
* **Raster vs. Random Scan Systems:** Frame buffers, scan lines, electron beam controllers, resolution, and bit depth.
* **Line Drawing Algorithms:**
  * **DDA (Digital Differential Analyzer):** Floating-point incremental calculations.
  * **Bresenham’s Line Algorithm:** Fast, integer-only decision parameters ($p_k$).
* **Circle & Ellipse Generation:**
  * **Midpoint Circle Algorithm:** 8-way symmetry and incremental updates.
  * **Midpoint Ellipse Algorithm:** 4-way symmetry, dividing the curve into Region 1 ($|m| < 1$) and Region 2 ($|m| \ge 1$).
* **2D & 3D Geometric Transformations:**
  * Translation, Scaling, Rotation, Reflection, and Shearing.
  * Homogeneous Coordinates ($3 \times 3$ for 2D, $4 \times 4$ for 3D) and composite matrix multiplications applied right-to-left.

### 2. Practical Implementation (Java Swing & AWT)
* **Basic Components:** `JFrame` (window container), `JPanel` (canvas), and `Graphics` (rendering tool).
* **Coordinate Space:** Top-left origin `(0, 0)`, X-axis extending right, and Y-axis extending downward.
* **Rendering Primitives:** Lines, rectangles, ovals, arcs, polygons, and text.
* **Event-Driven Animation:** Utilizing `javax.swing.Timer` and `repaint()` for smooth 60fps rendering without blocking the UI thread.
* **Physics & Collisions:** Boundary checking via `getWidth()` and `getHeight()` for realistic edge bouncing.
* **User Interaction:** Keyboard navigation with `KeyListener` and GUI dialogs like `JColorChooser`.

---

## 📂 Repository Structure

```text
├── src/
│   ├── Assignments/
│   │   ├── Assignment1.java         # Static scene (Squares, Oval, Polygon, Polyline)
│   │   └── Assignment2.java         # Animation with Timer, Bouncing, and Arrow-key control
│   └── Project/
│       └── FinalProject.java        # Interactive 2D Graphics Application
├── slides/                          # Theoretical Lecture Slides (PDFs)
├── screenshots/                     # Application Output Screenshots
│   ├── image1.png                   # Assignment 1 Output
│   ├── image2.png                   # Assignment 2 Output
│   └── image3.png                   # Final Project Output
├── CHAPTERS_SUMMARY.md              # Detailed notes of Chapters 1 to 5
└── README.md                        # Master Documentation
```

---

## 🚀 Projects & Assignments Showcase

### 🔹 Assignment 1: Basic Shapes & Static Scene
* **Description:** An organized graphical scene combining multiple primitives.
* **Features:**
  * Outer border frame.
  * 3 consecutive squares generated through a `for` loop.
  * Filled oval placed symmetrically between squares.
  * Cartesian X/Y coordinate axes.
  * A custom closed triangle rendered with the `Polygon` class.
  * An open zigzag line using `drawPolyline`.
  * Student Name & ID rendered via `drawString`.

<div align="center">
  <img src="screenshots/image1.png" alt="Assignment 1 Screenshot" width="550"/>
  <p><em>Figure 1: Assignment 1 Output</em></p>
</div>

---

### 🔹 Assignment 2: Animation & Keyboard Interaction
* **Description:** A dynamic application demonstrating animation and event handling simultaneously on a single object.
* **Features:**
  * Filled circle animated continuously via `javax.swing.Timer`.
  * Real-time boundary collision detection (bouncing off window edges).
  * Responsive keyboard control using `KeyListener` arrow keys (`VK_UP`, `VK_DOWN`, `VK_LEFT`, `VK_RIGHT`).
  * Student Name & ID permanently displayed.

<div align="center">
  <img src="screenshots/image2.png" alt="Assignment 2 Screenshot" width="550"/>
  <p><em>Figure 2: Assignment 2 Running Animation</em></p>
</div>

---

### 🌟 Final Project: Interactive 2D Graphics Application
* **Description:** A comprehensive, interactive desktop graphics application integrating all concepts covered throughout the semester.
* **Features & Technical Implementation:**
  1. **Well-Organized Static Scene:** Complete layout featuring bordered canvas, repetitive square patterns via loops, filled circles, polygon triangle, polyline, and student identification.
  2. **Automated Bouncing Object:** Independent red sphere animated via a 20ms `Timer` loop with robust 4-edge collision handling.
  3. **Player-Controlled Object:** An independent black square ("Player") responsive to arrow keys with boundary clipping.
  4. **Dynamic Background Chooser:** A `JButton` labeled `"set background"` integrated with `JColorChooser` allowing real-time canvas color modification without interrupting keyboard focus (`setFocusable(false)`).

<div align="center">
  <img src="screenshots/image3.png" alt="Final Project Screenshot" width="600"/>
  <p><em>Figure 3: Final Project Interactive Application</em></p>
</div>

---

## ⚙️ How to Run the Application
1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git
   ```
2. Open the project in **NetBeans IDE** or **IntelliJ IDEA**.
3. Navigate to `src/Project/FinalProject.java`.
4. Right-click the file and select **Run File** (or press `Shift + F6`).
5. Use the **Arrow Keys** to steer the player square and the **"set background"** button to modify colors!
```

---

### خامساً: خطواتكِ الآن بالترتيب:
1. ضعي ملف `FinalProject.java` داخل مجلد `src/Project/`.
2. أنشئي ملف `CHAPTERS_SUMMARY.md` والصقي محتواه.
3. أنشئي مجلداً باسم `screenshots` وضعي فيه الصور الثلاث عندما تأخذينها من اللابتوب باسم (`image1.png`, `image2.png`, `image3.png`).
4. ضعي ملف `README.md` الرئيسي في واجهة المستودع.
5. ارفعي ملفات السلايدات في مجلد باسم `slides`.

بهذا الترتيب، سيكون مستودعكِ منظماً ومهنياً ومكتملاً بنسبة 100%، وجاهزاً للتقييم بأعلى الدرجات.