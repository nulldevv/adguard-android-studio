package U5;

/** Dip.java */
public class b {
    public final float a;

    public b(float value) {
        this.a = value;
    }

    public static U5.b a(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float value = displayMetrics.density;
        return new U5.b(value);
    }

    public int b(int value) {
        float value2 = (float) value;
        float value3 = this.a;
        float value4 = (value2 * value3);
        float value5 = (value4 + 0.5f);
        return (int) value5;
    }
}
