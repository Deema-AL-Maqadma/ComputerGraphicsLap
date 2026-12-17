package Assignments;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Assignment2 extends JPanel implements ActionListener, KeyListener {

    // 1. إحداثيات الدائرة وأبعادها
    private int x = 50;
    private int y = 80;
    private final int diameter = 40; // قطر الدائرة

    // 2. سرعة واتجاه الحركة التلقائية (مقدار الزيادة)
    private int dx = 3;
    private int dy = 3;

    // 3. مؤقت التحريك (Timer)
    private Timer timer;

    // الدالة البانية (Constructor) لإعداد المؤقت وأحداث لوحة المفاتيح
    public Assignment2() {
        // تفعيل استقبال أحداث لوحة المفاتيح
        addKeyListener(this);
        setFocusable(true);

        // تشغيل المؤقت (يطلق حدثاً كل 20 ملي ثانية)
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. كتابة الاسم والرقم الجامعي في الأعلى
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Name: Deema Mohammed AL-Maqadma | ID: 2320230766", 30, 40);

        // 2. رسم الدائرة الممتلئة (Filled Circle)
        g.setColor(Color.RED);
        g.fillOval(x, y, diameter, diameter);
    }

    // يتم استدعاؤها مع كل نبضة من المؤقت لتحديث الحركة التلقائية
    @Override
    public void actionPerformed(ActionEvent e) {
        // تحديث موقع الدائرة تلقائياً
        x += dx;
        y += dy;

        // فحص الارتداد عند حواف اللوحة (Bounce Logic)
        if (x <= 0 || x + diameter >= getWidth()) {
            dx = -dx; // عكس اتجاه الحركة الأفقية
        }
        if (y <= 0 || y + diameter >= getHeight()) {
            dy = -dy; // عكس اتجاه الحركة الرأسية
        }

        // إعادة الرسم في الموقع الجديد
        repaint();
    }

    // التحكم بموقع الدائرة عند الضغط على الأسهم في الكيبورد
    @Override
    public void keyPressed(KeyEvent e) {
        int step = 15; // مقدار القفزة عند الضغط على السهم

        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                y -= step; // التحرك للأعلى
                break;
            case KeyEvent.VK_DOWN:
                y += step; // التحرك للأسفل
                break;
            case KeyEvent.VK_LEFT:
                x -= step; // التحرك لليسار
                break;
            case KeyEvent.VK_RIGHT:
                x += step; // التحرك لليمين
                break;
        }

        repaint(); // إعادة الرسم فوراً بعد الضغط
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }

    public static void main(String[] args) {
        // إنشاء النافذة وتشغيل التطبيق
        JFrame frame = new JFrame("Computer Graphics - Assignment 2");
        Assignment2 panel = new Assignment2();

        frame.add(panel);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // توسيط النافذة على الشاشة
        frame.setVisible(true);
    }
}