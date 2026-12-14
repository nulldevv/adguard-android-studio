package R5;

/** CubicCurveData.java */
public class a {
    public final android.graphics.PointF a;
    public final android.graphics.PointF b;
    public final android.graphics.PointF c;

    public a() {
        android.graphics.PointF pointF = new android.graphics.PointF();
        this.a = pointF;
        android.graphics.PointF pointF2 = new android.graphics.PointF();
        this.b = pointF2;
        android.graphics.PointF pointF3 = new android.graphics.PointF();
        this.c = pointF3;
    }

    public a(android.graphics.PointF pointF, android.graphics.PointF pointF2, android.graphics.PointF pointF3) {
        this.a = pointF;
        this.b = pointF2;
        this.c = pointF3;
    }

    public android.graphics.PointF a() {
        return this.a;
    }

    public android.graphics.PointF b() {
        return this.b;
    }

    public android.graphics.PointF c() {
        return this.c;
    }

    public void d(float value, float value2) {
        android.graphics.PointF pointF = this.a;
        pointF.set(value, value2);
    }

    public void e(float value, float value2) {
        android.graphics.PointF pointF = this.b;
        pointF.set(value, value2);
    }

    public void f(float value, float value2) {
        android.graphics.PointF pointF = this.c;
        pointF.set(value, value2);
    }

    public String toString() {
        android.graphics.PointF pointF = this.c;
        float value = pointF.x;
        Float item = Float.valueOf(value);
        android.graphics.PointF pointF2 = this.c;
        float value2 = pointF2.y;
        Float item2 = Float.valueOf(value2);
        android.graphics.PointF pointF3 = this.a;
        float value3 = pointF3.x;
        Float item3 = Float.valueOf(value3);
        android.graphics.PointF pointF4 = this.a;
        float value4 = pointF4.y;
        Float item4 = Float.valueOf(value4);
        android.graphics.PointF pointF5 = this.b;
        float value5 = pointF5.x;
        Float item5 = Float.valueOf(value5);
        android.graphics.PointF pointF6 = this.b;
        float value6 = pointF6.y;
        Float item6 = Float.valueOf(value6);
        Object[] array = new Object[] {item, item2, item3, item4, item5, item6};
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", array);
    }
}
