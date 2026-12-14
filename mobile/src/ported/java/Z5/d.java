package Z5;

/** ScaleXY.java */
public class d {
    public float a;
    public float b;

    public d() {
        this(1.0f, 1.0f);
    }

    public d(float value, float value2) {
        this.a = value;
        this.b = value2;
    }

    public boolean a(float value, float value2) {
        float value3 = this.a;
        int value4 = (value3 == value ? 0 : value3 > value ? 1 : -1);
        if (value4 != 0) {
            return false;
        }
        float value5 = this.b;
        int value6 = (value5 == value2 ? 0 : value5 > value2 ? 1 : -1);
        if (value6 != 0) {
            return false;
        }
        return true;
    }

    public float b() {
        return this.a;
    }

    public float c() {
        return this.b;
    }

    public void d(float value, float value2) {
        this.a = value;
        this.b = value2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        float value = this.b();
        stringBuilder.append(value);
        stringBuilder.append("x");
        float value2 = this.c();
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }
}
