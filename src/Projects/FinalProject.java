package Projects;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FinalProject extends JPanel implements ActionListener, KeyListener {

    // ==========================================
    // 1. متغيرات الكائن المتحرك تلقائياً (الكائن الأول: كرة حمراء)
    // ==========================================
    private int autoX = 50;
    private int autoY = 50;
    private int autoDx = 4; // سرعة الحركة الأفقية
    private int autoDy = 3; // سرعة الحركة الرأسية
    private final int autoDiameter = 35; // حجم الكرة المتحركة
    private Timer timer;

    // ==========================================
    // 2. متغيرات الكائن المتحكم به بالكيبورد (الكائن الثاني: مربع أزرق)
    // ==========================================
    private int ctrlX = 250;
    private int ctrlY = 400;
    private final int ctrlSize = 40; // حجم المربع المتحكم به

    // ==========================================
    // 3. الدالة البانية (Constructor)
    // ==========================================
    public FinalProject() {
        // تفعيل استقبال أحداث لوحة المفاتيح
        addKeyListener(this);
        setFocusable(true);

        // اللون الافتراضي الأولي لخلفية مساحة الرسم
        setBackground(Color.WHITE);

        // تشغيل مؤقت الحركة التلقائية (نبضة كل 20 ملي ثانية)
        timer = new Timer(20, this);
        timer.start();
    }

    // ==========================================
    // 4. دالة الرسم الأساسية (paintComponent)
    // ==========================================
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // ------------------------------------------
        // أ. المشهد الثابت (Static Scene)
        // ------------------------------------------
        // 1. الإطار الخارجي الكبير للوحة الرسم
        g.setColor(Color.DARK_GRAY);
        g.drawRect(15, 15, getWidth() - 30, getHeight() - 30);

        // 2. كتابة الاسم والرقم الجامعي
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString("Name: Deema Mohammed AL-Maqadma | ID: 2320230766", 35, 45);

        // 3. رسم خط متعرج (Polyline) في أعلى اللوحة
        g.setColor(Color.MAGENTA);
        int[] polyX = {40, 80, 120, 160, 200, 240};
        int[] polyY = {90, 65, 90, 65, 90, 65};
        g.drawPolyline(polyX, polyY, 6);

        // 4. رسم 3 مربعات متتالية في صف واحد باستخدام for loop
        g.setColor(new Color(40, 120, 200));
        for (int i = 0; i < 3; i++) {
            g.drawRect(50 + (i * 80), 120, 50, 50);
        }

        // 5. رسم دائرة ممتلئة ثابتة (Filled Circle)
        g.setColor(Color.ORANGE);
        g.fillOval(320, 120, 50, 50);

        // 6. رسم مثلث في أسفل اللوحة باستخدام كلاس Polygon
        g.setColor(new Color(34, 139, 34)); // لون أخضر غامق
        Polygon triangle = new Polygon();
        triangle.addPoint(120, 320); // الرأس العلوي
        triangle.addPoint(60, 420);  // الزاوية اليسرى
        triangle.addPoint(180, 420); // الزاوية اليمنى
        g.fillPolygon(triangle);

        // ------------------------------------------
        // ب. رسم الكائن المتحرك تلقائياً (Animated Bouncing Object)
        // ------------------------------------------
        g.setColor(Color.RED);
        g.fillOval(autoX, autoY, autoDiameter, autoDiameter);

        // ------------------------------------------
        // ج. رسم الكائن المتحكم به بالكيبورد (Keyboard Controlled Object)
        // ------------------------------------------
        g.setColor(Color.BLACK);
        g.fillRect(ctrlX, ctrlY, ctrlSize, ctrlSize);
        // تمييز الكائن بنص توضيحي فوقه
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 10));
        g.drawString("Player", ctrlX + 5, ctrlY + 24);
    }

    // ==========================================
    // 5. تحديث الحركة التلقائية والارتداد (Timer Action)
    // ==========================================
    @Override
    public void actionPerformed(ActionEvent e) {
        // تحديث إحداثيات الكرة التلقائية
        autoX += autoDx;
        autoY += autoDy;

        // منطق الارتداد عند ملامسة الحواف (Bounce Logic)
        if (autoX <= 15 || autoX + autoDiameter >= getWidth() - 15) {
            autoDx = -autoDx; // عكس اتجاه الحركة الأفقية
        }
        if (autoY <= 15 || autoY + autoDiameter >= getHeight() - 15) {
            autoDy = -autoDy; // عكس اتجاه الحركة الرأسية
        }

        repaint(); // إعادة رسم اللوحة
    }

    // ==========================================
    // 6. التحكم بالكيبورد بواسطة الأسهم (KeyListener)
    // ==========================================
    @Override
    public void keyPressed(KeyEvent e) {
        int speed = 15; // مقدار حركة المربع عند الضغط

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                if (ctrlY - speed >= 20) ctrlY -= speed; // للأعلى
                break;
            case KeyEvent.VK_DOWN:
                if (ctrlY + ctrlSize + speed <= getHeight() - 20) ctrlY += speed; // للأسفل
                break;
            case KeyEvent.VK_LEFT:
                if (ctrlX - speed >= 20) ctrlX -= speed; // لليسار
                break;
            case KeyEvent.VK_RIGHT:
                if (ctrlX + ctrlSize + speed <= getWidth() - 20) ctrlX += speed; // لليمين
                break;
        }

        repaint(); // تحديث فوري لموقع اللاعب
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }

    // ==========================================
    // 7. الدالة الرئيسية وتشغيل نافذة التطبيق (Main)
    // ==========================================
    public static void main(String[] args) {
        JFrame frame = new JFrame("Computer Graphics - Final Project");
        FinalProject drawingPanel = new FinalProject();

        // إنشاء زر اختيار لون الخلفية (JButton)
        JButton bgButton = new JButton("set background");
        
        // منع الزر من أخذ الـ Focus لكي لا تتوقف استجابة الكيبورد للأسهم
        bgButton.setFocusable(false);

        // ربط حدث الضغط على الزر لفتح JColorChooser
        bgButton.addActionListener(e -> {
            Color chosenColor = JColorChooser.showDialog(frame, "Select Background Color", drawingPanel.getBackground());
            if (chosenColor != null) {
                drawingPanel.setBackground(chosenColor);
            }
            drawingPanel.requestFocusInWindow(); // إعادة التركيز للوحة الرسم
        });

        // لوحة خاصة لوضع الزر في أسفل النافذة
        JPanel controlPanel = new JPanel();
        controlPanel.add(bgButton);

        // توزيع العناصر داخل الـ JFrame
        frame.setLayout(new BorderLayout());
        frame.add(drawingPanel, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);

        // إعدادات النافذة النهائية
        frame.setSize(650, 650);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // توسيط النافذة في الشاشة
        frame.setVisible(true);
    }
}