package androidx.transition;

/** ChangeImageTransform.java */
class ChangeImageTransform$2 extends android.util.Property {
    public ChangeImageTransform$2(Class type, String text) {
        super(type, text);
    }

    public android.graphics.Matrix get(android.widget.ImageView imageView) {
        return null;
    }

    public Object get(Object object) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        android.graphics.Matrix matrix = this.get(imageView);
        return matrix;
    }

    public void set(android.widget.ImageView imageView, android.graphics.Matrix matrix) {
        androidx.transition.ImageViewUtils.animateTransform(imageView, matrix);
    }

    public void set(Object object, Object object2) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        android.graphics.Matrix matrix = (android.graphics.Matrix) object2;
        this.set(imageView, matrix);
    }
}
