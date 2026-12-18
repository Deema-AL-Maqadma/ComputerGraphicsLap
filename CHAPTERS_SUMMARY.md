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