package Q5;

/** ObjectsPool.java */
public abstract class g {
    public static final android.graphics.Rect a;
    public static final android.graphics.RectF b;
    public static final android.graphics.Paint c;

    private g() {}

    static {
        android.graphics.Rect rect = new android.graphics.Rect();
        a = rect;
        android.graphics.RectF rectF = new android.graphics.RectF();
        b = rectF;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        c = paint;
    }

    public static android.graphics.Paint a() {
        return Q5.g.c;
    }

    public static android.graphics.Rect b() {
        return Q5.g.a;
    }

    public static android.graphics.RectF c() {
        return Q5.g.b;
    }
}
