# 🖥️ Computer Graphics - Question Bank & Exam Review (Q1 - Q25)

This repository contains a comprehensive collection of questions and step-by-step solutions covering the fundamental concepts of **Computer Graphics (Raster/Random Scan Systems, DDA, Bresenham, Midpoint Circle, and Midpoint Ellipse Algorithms)**.

---

### **Question 1**
**Which statements correctly describe frame buffers?**
- [x] **A. They store image information in raster systems**
- [ ] B. Memory requirements depend on resolution and bit depth
- [ ] C. They store only vector primitives
- [ ] D. They eliminate coordinate transformations

> **Explanation:** In raster-scan systems, picture definition is stored in a dedicated memory area called the *frame buffer*. Vector primitives are stored in a display list/vector file.

---

### **Question 2**
**For the line segment from (2,5) to (10,9), determine the first value of $p_{k+1}$ if $p_0 = 0$ and the North-East pixel is selected.**
- [ ] a. $p_{k+1} = 8$
- [ ] b. $p_{k+1} = 0$
- [ ] c. $p_{k+1} = 16$
- [x] **d. $p_{k+1} = -8$**

> **Workings:**
> * $\Delta x = 10 - 2 = 8$, $\Delta y = 9 - 5 = 4$
> * If NE pixel is selected ($p_k \ge 0$): $p_{k+1} = p_k + 2\Delta y - 2\Delta x$
> * $p_1 = 0 + 2(4) - 2(8) = 8 - 16 = \mathbf{-8}$

---

### **Question 3**
**For a line segment drawn using the DDA algorithm between the points (2,10) and (10,6), determine the pixel position generated after the second step assuming the algorithm increments along the x-axis and rounds coordinates to the nearest integer.**
- [ ] a. (5,8)
- [x] **b. (4,9)**
- [ ] c. (5,9)
- [ ] d. (4,8)

> **Workings:**
> * $m = \frac{6 - 10}{10 - 2} = \frac{-4}{8} = -0.5$
> * Initial: $(2, 10)$
> * Step 1: $x = 3$, $y = 10 - 0.5 = 9.5$
> * Step 2: $x = 4$, $y = 9.5 - 0.5 = 9.0 \implies \mathbf{(4, 9)}$

---

### **Question 4**
**A random-scan display differs fundamentally from a raster-scan display because the random-scan system:** *(Multiple Choice)*
- [x] **A. Draws only the required picture components**
- [x] **B. Stores images as line-drawing commands**
- [ ] C. Refreshes all pixels row by row
- [ ] D. Depends entirely on frame buffers

> **Explanation:** Random-scan (vector) directs the electron beam only to the parts where lines are to be drawn and stores commands in a display list/vector file.

---

### **Question 5**
**In raster graphics systems, the finite size of a pixel significantly affects line-generation algorithms because:** *(Multiple Choice)*
- [x] **A. A line must be approximated using discrete pixel centers**
- [x] **B. Multiple continuous points may map to the same pixel region**
- [ ] C. Pixels automatically preserve exact geometric continuity
- [ ] D. Rasterization eliminates sampling effects

> **Explanation:** Because pixels occupy a finite physical area on the display grid, continuous lines must be approximated by discrete pixel centers, and multiple continuous points map to the same pixel area.

---

### **Question 6**
**Which statements correctly describe scan lines in raster systems?** *(Multiple Choice)*
- [x] **A. They correspond to rows on the display surface**
- [x] **B. The beam sweeps across them sequentially**
- [ ] C. They define vector primitives only
- [ ] D. They replace pixels

> **Explanation:** A scan line is each horizontal row across the screen, and the electron beam sweeps across them sequentially from top to bottom.

---

### **Question 7**
**For the line segment from (2,2) to (10,6), determine the first plotted point after the starting point using Bresenham's algorithm.**
- [ ] a. (3,2)
- [ ] b. (4,3)
- [ ] c. (2,3)
- [x] **d. (3,3)**

> **Workings:**
> * $\Delta x = 10 - 2 = 8$, $\Delta y = 6 - 2 = 4$
> * $p_0 = 2\Delta y - \Delta x = 2(4) - 8 = 0$
> * Since $p_0 \ge 0$, select North-East: $(x_0 + 1, y_0 + 1) = \mathbf{(3, 3)}$

---

### **Question 8**
**A graphics programmer designing a raster line-drawing algorithm must convert a continuous geometric line into a discrete set of illuminated pixels because:** *(Multiple Choice)*
- [x] **A. Raster displays represent images using finite pixel positions**
- [x] **B. Continuous mathematical lines cannot be displayed directly on pixel-based devices**
- [ ] C. Vector displays require frame-buffer sampling
- [ ] D. Integer coordinates eliminate projection transformations

> **Explanation:** Pixel-based hardware is inherently discrete and cannot render infinite continuous mathematical curves directly without sampling and discretization.

---

### **Question 9**
**Which statements correctly describe graphics primitives?** *(Multiple Choice)*
- [x] **A. They represent basic building blocks of images**
- [x] **B. They may include points, curves, and polygons**
- [ ] C. They define monitor refresh rates
- [ ] D. They replace geometric transformations

> **Explanation:** Output primitives are the fundamental geometric entities (points, lines, curves, polygons) used as building blocks to construct pictures.

---

### **Question 10**
**Which statements correctly describe viewing transformations?** *(Multiple Choice)*
- [x] **A. They depend on camera position**
- [x] **B. They determine how scenes appear to viewers**
- [ ] C. They permanently alter object geometry
- [ ] D. They eliminate device coordinates

> **Explanation:** Viewing transformations map world-coordinate positions to the viewing reference frame based on the position and orientation of a hypothetical camera.

---

### **Question 11**
**For a circle with radius $r = 14$, determine the first three plotted points after the initial point using the midpoint circle algorithm.**
- [ ] a. (1,14), (2,14), (3,13)
- [x] **b. (1,14), (2,14), (3,14)**
- [ ] c. (1,14), (2,13), (3,13)
- [ ] d. (1,13), (2,13), (3,13)

> **Workings:**
> * Start: $(0, 14)$, $p_0 = 1 - r = 1 - 14 = -13$
> * $k=0: p_0 = -13 < 0 \implies \mathbf{(1, 14)}$, $p_1 = -13 + 2(1) + 1 = -10$
> * $k=1: p_1 = -10 < 0 \implies \mathbf{(2, 14)}$, $p_2 = -10 + 2(2) + 1 = -5$
> * $k=2: p_2 = -5 < 0 \implies \mathbf{(3, 14)}$

---

### **Question 12**
**Which statements correctly describe attributes in graphics systems?** *(Multiple Choice)*
- [x] **A. They determine primitive appearance**
- [x] **B. They may specify color and line style**
- [ ] C. They define object geometry only
- [ ] D. They replace transformations

> **Explanation:** Attributes are parameters that define how a primitive is rendered (e.g., color, line width, style, filling pattern).

---

### **Question 13**
**Which statements correctly describe the importance of frame-buffer memory organization?** *(Multiple Choice)*
- [x] **A. Pixel values must be accessed efficiently during refresh**
- [x] **B. Memory layout influences display performance**
- [ ] C. Raster systems avoid memory usage completely
- [ ] D. Random-scan systems depend entirely on frame buffers

> **Explanation:** Video controllers read pixels repeatedly from the frame buffer at high refresh rates (60Hz+); hence, memory architecture and access speed dictate system performance.

---

### **Question 14**
**Which statements correctly explain the purpose of normalized device coordinates?** *(Multiple Choice)*
- [x] **A. They support device-independent graphics systems**
- [x] **B. They standardize coordinate ranges before display mapping**
- [ ] C. They eliminate the need for viewing transformations
- [ ] D. They replace world coordinates permanently

> **Explanation:** Normalized coordinates map the scene to a standard range (0 to 1 or -1 to 1), making the software independent of any physical monitor's resolution.

---

### **Question 15**
**A major advantage of exploiting ellipse symmetry during rasterization is that:** *(Multiple Choice)*
- [x] **A. Only one quadrant requires direct computation**
- [x] **B. Calculated points can be reflected into symmetric positions**
- [ ] C. Midpoint testing becomes unnecessary
- [ ] D. Only one octant requires direct computation

> **Explanation:** An ellipse has 4-way quadrant symmetry; calculating points in the first quadrant allows determining the rest by sign reflection: $(x,y), (-x,y), (-x,-y), (x,-y)$.

---

### **Question 16**
**Given endpoints (2,5) and (8,11), determine the number of DDA steps.** *(Multiple Choice)*
- [x] **A. steps = 6**
- [x] **B. steps = max(|dx|,|dy|)**
- [ ] C. steps = 3
- [ ] D. steps = 11

> **Workings:**
> * $|dx| = |8 - 2| = 6$, $|dy| = |11 - 5| = 6$
> * Formula: $\text{steps} = \max(|dx|, |dy|) = \max(6, 6) = \mathbf{6}$

---

### **Question 17**
**A major advantage of defining objects first in local modeling coordinates before transforming them into world coordinates is that:** *(Multiple Choice)*
- [x] **A. Objects can be reused independently in multiple scenes**
- [x] **B. Local transformations become easier to manage**
- [ ] C. Device coordinates become unnecessary
- [ ] D. Projection operations are eliminated

> **Explanation:** Defining an object in its own coordinate system allows instancing (reusing) the same model across multiple scenes at different positions and orientations.

---

### **Question 18**
**A graphics engineer prefers the midpoint circle algorithm over explicit circle generation methods mainly because the midpoint algorithm:** *(Multiple Choice)*
- [x] **A. Exploits circle symmetry to reduce computations**
- [ ] B. Generates circles using floating-point angles only
- [ ] C. Requires trigonometric calculations at every iteration
- [x] **D. Uses incremental decision calculations instead of repeated square-root evaluations**

> **Explanation:** The midpoint circle algorithm computes only 1/8th of the circle (8-way symmetry) and uses incremental integer arithmetic instead of expensive square-root functions.

---

### **Question 19**
**Which statements correctly explain why Bresenham’s algorithm approximates ideal lines effectively?** *(Multiple Choice)*
- [x] **A. It selects pixels nearest to the theoretical line path**
- [x] **B. It minimizes visible discontinuities in rasterized output**
- [ ] C. It eliminates aliasing completely
- [ ] D. It avoids all coordinate updates

> **Explanation:** The decision parameter checks vertical deviation between candidate pixel centers and the ideal mathematical line, picking the closest pixel at each single-step increment.

---

### **Question 20**
**Which statements correctly describe similarities between DDA and Bresenham algorithms?** *(Multiple Choice)*
- [x] **A. Both incrementally generate rasterized line points**
- [x] **B. Both approximate continuous lines using discrete pixels**
- [ ] C. Both eliminate aliasing completely
- [ ] D. Both avoid scan conversion

> **Explanation:** Both are incremental scan-conversion algorithms that approximate continuous line equations into discrete grid coordinates.

---

### **Question 21**
**Which statements correctly describe coordinate representation in graphics systems?** *(Multiple Choice)*
- [x] **A. Multiple coordinate systems are commonly used**
- [x] **B. Viewing coordinates are derived from world coordinates**
- [ ] C. Device coordinates are created before world coordinates
- [ ] D. Modeling coordinates replace normalized coordinates

> **Explanation:** The pipeline transitions through Modeling $\rightarrow$ World $\rightarrow$ Viewing $\rightarrow$ Normalized $\rightarrow$ Device coordinate systems sequentially.

---

### **Question 22**
**The midpoint circle algorithm determines the next plotted pixel by:** *(Multiple Choice)*
- [ ] A. Eliminating rasterization operations
- [x] **B. Choosing between candidate pixels based on proximity to the ideal circle**
- [ ] C. Solving trigonometric equations repeatedly
- [x] **D. Evaluating the circle function at a midpoint test location**

> **Explanation:** It evaluates the implicit function $F_{circ}$ at the midpoint between candidate pixels ($E$ and $SE$) to choose whichever pixel is closest to the circle boundary.

---

### **Question 23**
**The ellipse-generating algorithm uses different update equations in different regions because:** *(Multiple Choice)*
- [x] **A. The dominant direction of movement changes**
- [x] **B. The curve slope changes continuously around the ellipse**
- [ ] C. Raster displays require multiple frame buffers
- [ ] D. Symmetry becomes invalid in Region 2

> **Explanation:** In Region 1 ($|m| < 1$), step in $x$; in Region 2 ($|m| > 1$), step in $y$. The boundary is where the curve slope equals $-1$.

---

### **Question 24**
**The midpoint circle algorithm is computationally efficient because:** *(Multiple Choice)*
- [ ] A. Floating-point trigonometric operations dominate every iteration
- [x] **B. Incremental calculations avoid repeated evaluation of the full circle equation**
- [ ] C. Recursive clipping replaces scan conversion
- [x] **D. Symmetry reduces the number of computed points**

> **Explanation:** It calculates only one octant (1/8th of the circle) via fast integer addition/subtraction, bypassing heavy polynomial evaluations.

---

### **Question 25**
**The implicit circle equation: $F(x,y)=x^2+y^2-r^2$ is useful in rasterization because:** *(Multiple Choice)*
- [x] **A. Decision calculations can be updated incrementally**
- [x] **B. The sign of $F(x,y)$ determines relative position to the circle**
- [ ] C. Trigonometric calculations become mandatory
- [ ] D. Raster displays eliminate coordinate testing

> **Explanation:** If $F(x,y) < 0$ the point is inside, if $> 0$ it is outside, and if $= 0$ it is on the boundary. This structure enables simple incremental algebraic updates for subsequent steps.