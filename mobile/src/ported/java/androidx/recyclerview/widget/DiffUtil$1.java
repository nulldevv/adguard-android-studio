package androidx.recyclerview.widget;

/** DiffUtil.java */
final class DiffUtil$1 implements java.util.Comparator {
    public DiffUtil$1() {}

    public int compare(androidx.recyclerview.widget.DiffUtil$Snake snake, androidx.recyclerview.widget.DiffUtil$Snake snake2) {
        int value = snake.x;
        int value2 = snake2.x;
        int value3 = (value - value2);
        if (value3 != 0) {
            return value3;
        }
        int value4 = snake.y;
        int value5 = snake2.y;
        return (value4 - value5);
    }

    public int compare(Object object, Object object2) {
        androidx.recyclerview.widget.DiffUtil$Snake snake = (androidx.recyclerview.widget.DiffUtil$Snake) object;
        androidx.recyclerview.widget.DiffUtil$Snake snake2 = (androidx.recyclerview.widget.DiffUtil$Snake) object2;
        return this.compare(snake, snake2);
    }
}
