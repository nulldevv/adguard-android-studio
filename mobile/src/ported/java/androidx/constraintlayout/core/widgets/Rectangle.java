package androidx.constraintlayout.core.widgets;

/** Rectangle.java */
public class Rectangle {
    public int height;
    public int width;
    public int x;
    public int y;

    public Rectangle() {}

    public boolean contains(int value, int value2) {
        int value3 = this.x;
        if (value < value3) {
            return false;
        }
        int value4 = this.width;
        int value5 = (value3 + value4);
        if (value >= value5) {
            return false;
        }
        int value6 = this.y;
        if (value2 < value6) {
            return false;
        }
        int value7 = this.height;
        int value8 = (value6 + value7);
        if (value2 >= value8) {
            return false;
        }
        return true;
    }

    public int getCenterX() {
        int value = this.x;
        int value2 = this.width;
        int value3 = (value + value2);
        return (value3 / 2);
    }

    public int getCenterY() {
        int value = this.y;
        int value2 = this.height;
        int value3 = (value + value2);
        return (value3 / 2);
    }

    public void grow(int value, int value2) {
        int value3 = this.x;
        int value4 = (value3 - value);
        this.x = value4;
        int value5 = this.y;
        int value6 = (value5 - value2);
        this.y = value6;
        int value7 = this.width;
        int value8 = (value * 2);
        int value9 = (value7 + value8);
        this.width = value9;
        int value10 = this.height;
        int value11 = (value2 * 2);
        int value12 = (value10 + value11);
        this.height = value12;
    }

    public boolean intersects(androidx.constraintlayout.core.widgets.Rectangle rectangle) {
        int value = this.x;
        int value2 = rectangle.x;
        if (value < value2) {
            return false;
        }
        int value3 = rectangle.width;
        int value4 = (value2 + value3);
        if (value >= value4) {
            return false;
        }
        int value5 = this.y;
        int value6 = rectangle.y;
        if (value5 < value6) {
            return false;
        }
        int value7 = rectangle.height;
        int value8 = (value6 + value7);
        if (value5 >= value8) {
            return false;
        }
        return true;
    }

    public void setBounds(int value, int value2, int value3, int value4) {
        this.x = value;
        this.y = value2;
        this.width = value3;
        this.height = value4;
    }
}
