package androidx.core.graphics;

/** Point.kt */
public final class PointKt {
    private PointKt() {}

    public static final float component1(android.graphics.PointF pointF) {
        return pointF.x;
    }

    public static final int component1(android.graphics.Point point) {
        return point.x;
    }

    public static final float component2(android.graphics.PointF pointF) {
        return pointF.y;
    }

    public static final int component2(android.graphics.Point point) {
        return point.y;
    }

    public static final android.graphics.Point div(android.graphics.Point point, float value) {
        int value2 = point.x;
        float value3 = (float) value2;
        float value4 = (value3 / value);
        int value5 = Math.round(value4);
        int value6 = point.y;
        float value7 = (float) value6;
        float value8 = (value7 / value);
        int value9 = Math.round(value8);
        return new android.graphics.Point(value5, value9);
    }

    public static final android.graphics.PointF div(android.graphics.PointF pointF, float value) {
        float value2 = pointF.x;
        float value3 = (value2 / value);
        float value4 = pointF.y;
        float value5 = (value4 / value);
        return new android.graphics.PointF(value3, value5);
    }

    public static final android.graphics.Point minus(android.graphics.Point point, int value) {
        int value2 = point.x;
        int value3 = point.y;
        android.graphics.Point point2 = new android.graphics.Point(value2, value3);
        int value4 = -value;
        point2.offset(value4, value4);
        return point2;
    }

    public static final android.graphics.Point minus(android.graphics.Point point, android.graphics.Point point2) {
        int value = point.x;
        int value2 = point.y;
        android.graphics.Point point3 = new android.graphics.Point(value, value2);
        int value3 = point2.x;
        int value4 = -value3;
        int value5 = point2.y;
        int value6 = -value5;
        point3.offset(value4, value6);
        return point3;
    }

    public static final android.graphics.PointF minus(android.graphics.PointF pointF, float value) {
        float value2 = pointF.x;
        float value3 = pointF.y;
        android.graphics.PointF pointF2 = new android.graphics.PointF(value2, value3);
        float value4 = -value;
        pointF2.offset(value4, value4);
        return pointF2;
    }

    public static final android.graphics.PointF minus(android.graphics.PointF pointF, android.graphics.PointF pointF2) {
        float value = pointF.x;
        float value2 = pointF.y;
        android.graphics.PointF pointF3 = new android.graphics.PointF(value, value2);
        float value3 = pointF2.x;
        float value4 = -value3;
        float value5 = pointF2.y;
        float value6 = -value5;
        pointF3.offset(value4, value6);
        return pointF3;
    }

    public static final android.graphics.Point plus(android.graphics.Point point, int value) {
        int value2 = point.x;
        int value3 = point.y;
        android.graphics.Point point2 = new android.graphics.Point(value2, value3);
        point2.offset(value, value);
        return point2;
    }

    public static final android.graphics.Point plus(android.graphics.Point point, android.graphics.Point point2) {
        int value = point.x;
        int value2 = point.y;
        android.graphics.Point point3 = new android.graphics.Point(value, value2);
        int value3 = point2.x;
        int value4 = point2.y;
        point3.offset(value3, value4);
        return point3;
    }

    public static final android.graphics.PointF plus(android.graphics.PointF pointF, float value) {
        float value2 = pointF.x;
        float value3 = pointF.y;
        android.graphics.PointF pointF2 = new android.graphics.PointF(value2, value3);
        pointF2.offset(value, value);
        return pointF2;
    }

    public static final android.graphics.PointF plus(android.graphics.PointF pointF, android.graphics.PointF pointF2) {
        float value = pointF.x;
        float value2 = pointF.y;
        android.graphics.PointF pointF3 = new android.graphics.PointF(value, value2);
        float value3 = pointF2.x;
        float value4 = pointF2.y;
        pointF3.offset(value3, value4);
        return pointF3;
    }

    public static final android.graphics.Point times(android.graphics.Point point, float value) {
        int value2 = point.x;
        float value3 = (float) value2;
        float value4 = (value3 * value);
        int value5 = Math.round(value4);
        int value6 = point.y;
        float value7 = (float) value6;
        float value8 = (value7 * value);
        int value9 = Math.round(value8);
        return new android.graphics.Point(value5, value9);
    }

    public static final android.graphics.PointF times(android.graphics.PointF pointF, float value) {
        float value2 = pointF.x;
        float value3 = (value2 * value);
        float value4 = pointF.y;
        float value5 = (value4 * value);
        return new android.graphics.PointF(value3, value5);
    }

    public static final android.graphics.Point toPoint(android.graphics.PointF pointF) {
        float value = pointF.x;
        int value2 = (int) value;
        float value3 = pointF.y;
        int value4 = (int) value3;
        return new android.graphics.Point(value2, value4);
    }

    public static final android.graphics.PointF toPointF(android.graphics.Point point) {
        return new android.graphics.PointF(point);
    }

    public static final android.graphics.Point unaryMinus(android.graphics.Point point) {
        int value = point.x;
        int value2 = -value;
        int value3 = point.y;
        int value4 = -value3;
        return new android.graphics.Point(value2, value4);
    }

    public static final android.graphics.PointF unaryMinus(android.graphics.PointF pointF) {
        float value = pointF.x;
        float value2 = -value;
        float value3 = pointF.y;
        float value4 = -value3;
        return new android.graphics.PointF(value2, value4);
    }
}
