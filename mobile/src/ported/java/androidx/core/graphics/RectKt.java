package androidx.core.graphics;

/** Rect.kt */
public final class RectKt {
    private RectKt() {}

    public static final android.graphics.Rect and(android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.graphics.Rect rect3 = new android.graphics.Rect(rect);
        rect3.intersect(rect2);
        return rect3;
    }

    public static final android.graphics.RectF and(android.graphics.RectF rectF, android.graphics.RectF rectF2) {
        android.graphics.RectF rectF3 = new android.graphics.RectF(rectF);
        rectF3.intersect(rectF2);
        return rectF3;
    }

    public static final float component1(android.graphics.RectF rectF) {
        return rectF.left;
    }

    public static final int component1(android.graphics.Rect rect) {
        return rect.left;
    }

    public static final float component2(android.graphics.RectF rectF) {
        return rectF.top;
    }

    public static final int component2(android.graphics.Rect rect) {
        return rect.top;
    }

    public static final float component3(android.graphics.RectF rectF) {
        return rectF.right;
    }

    public static final int component3(android.graphics.Rect rect) {
        return rect.right;
    }

    public static final float component4(android.graphics.RectF rectF) {
        return rectF.bottom;
    }

    public static final int component4(android.graphics.Rect rect) {
        return rect.bottom;
    }

    public static final boolean contains(android.graphics.Rect rect, android.graphics.Point point) {
        int value = point.x;
        int value2 = point.y;
        return rect.contains(value, value2);
    }

    public static final boolean contains(android.graphics.RectF rectF, android.graphics.PointF pointF) {
        float value = pointF.x;
        float value2 = pointF.y;
        return rectF.contains(value, value2);
    }

    public static final android.graphics.Rect minus(android.graphics.Rect rect, int value) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        int value2 = -value;
        rect2.offset(value2, value2);
        return rect2;
    }

    public static final android.graphics.Rect minus(android.graphics.Rect rect, android.graphics.Point point) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        int value = point.x;
        int value2 = -value;
        int value3 = point.y;
        int value4 = -value3;
        rect2.offset(value2, value4);
        return rect2;
    }

    public static final android.graphics.RectF minus(android.graphics.RectF rectF, float value) {
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        float value2 = -value;
        rectF2.offset(value2, value2);
        return rectF2;
    }

    public static final android.graphics.RectF minus(android.graphics.RectF rectF, android.graphics.PointF pointF) {
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        float value = pointF.x;
        float value2 = -value;
        float value3 = pointF.y;
        float value4 = -value3;
        rectF2.offset(value2, value4);
        return rectF2;
    }

    public static final android.graphics.Region minus(android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.graphics.Region region = new android.graphics.Region(rect);
        android.graphics.Region.Op item = android.graphics.Region.Op.DIFFERENCE;
        region.op(rect2, item);
        return region;
    }

    public static final android.graphics.Region minus(android.graphics.RectF rectF, android.graphics.RectF rectF2) {
        android.graphics.Rect rect = new android.graphics.Rect();
        rectF.roundOut(rect);
        android.graphics.Region region = new android.graphics.Region(rect);
        android.graphics.Rect rect2 = new android.graphics.Rect();
        rectF2.roundOut(rect2);
        android.graphics.Region.Op item = android.graphics.Region.Op.DIFFERENCE;
        region.op(rect2, item);
        return region;
    }

    public static final android.graphics.Rect or(android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.graphics.Rect rect3 = new android.graphics.Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    public static final android.graphics.RectF or(android.graphics.RectF rectF, android.graphics.RectF rectF2) {
        android.graphics.RectF rectF3 = new android.graphics.RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    public static final android.graphics.Rect plus(android.graphics.Rect rect, int value) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        rect2.offset(value, value);
        return rect2;
    }

    public static final android.graphics.Rect plus(android.graphics.Rect rect, android.graphics.Point point) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        int value = point.x;
        int value2 = point.y;
        rect2.offset(value, value2);
        return rect2;
    }

    public static final android.graphics.Rect plus(android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.graphics.Rect rect3 = new android.graphics.Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    public static final android.graphics.RectF plus(android.graphics.RectF rectF, float value) {
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        rectF2.offset(value, value);
        return rectF2;
    }

    public static final android.graphics.RectF plus(android.graphics.RectF rectF, android.graphics.PointF pointF) {
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        float value = pointF.x;
        float value2 = pointF.y;
        rectF2.offset(value, value2);
        return rectF2;
    }

    public static final android.graphics.RectF plus(android.graphics.RectF rectF, android.graphics.RectF rectF2) {
        android.graphics.RectF rectF3 = new android.graphics.RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    public static final android.graphics.Rect times(android.graphics.Rect rect, int value) {
        android.graphics.Rect rect2 = new android.graphics.Rect(rect);
        int value2 = rect2.top;
        int value3 = (value2 * value);
        rect2.top = value3;
        int value4 = rect2.left;
        int value5 = (value4 * value);
        rect2.left = value5;
        int value6 = rect2.right;
        int value7 = (value6 * value);
        rect2.right = value7;
        int value8 = rect2.bottom;
        int value9 = (value8 * value);
        rect2.bottom = value9;
        return rect2;
    }

    public static final android.graphics.RectF times(android.graphics.RectF rectF, float value) {
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        float value2 = rectF2.top;
        float value3 = (value2 * value);
        rectF2.top = value3;
        float value4 = rectF2.left;
        float value5 = (value4 * value);
        rectF2.left = value5;
        float value6 = rectF2.right;
        float value7 = (value6 * value);
        rectF2.right = value7;
        float value8 = rectF2.bottom;
        float value9 = (value8 * value);
        rectF2.bottom = value9;
        return rectF2;
    }

    public static final android.graphics.RectF times(android.graphics.RectF rectF, int value) {
        float value2 = (float) value;
        android.graphics.RectF rectF2 = new android.graphics.RectF(rectF);
        float value3 = rectF2.top;
        float value4 = (value3 * value2);
        rectF2.top = value4;
        float value5 = rectF2.left;
        float value6 = (value5 * value2);
        rectF2.left = value6;
        float value7 = rectF2.right;
        float value8 = (value7 * value2);
        rectF2.right = value8;
        float value9 = rectF2.bottom;
        float value10 = (value9 * value2);
        rectF2.bottom = value10;
        return rectF2;
    }

    public static final android.graphics.Rect toRect(android.graphics.RectF rectF) {
        android.graphics.Rect rect = new android.graphics.Rect();
        rectF.roundOut(rect);
        return rect;
    }

    public static final android.graphics.RectF toRectF(android.graphics.Rect rect) {
        return new android.graphics.RectF(rect);
    }

    public static final android.graphics.Region toRegion(android.graphics.Rect rect) {
        return new android.graphics.Region(rect);
    }

    public static final android.graphics.Region toRegion(android.graphics.RectF rectF) {
        android.graphics.Rect rect = new android.graphics.Rect();
        rectF.roundOut(rect);
        return new android.graphics.Region(rect);
    }

    public static final android.graphics.RectF transform(android.graphics.RectF rectF, android.graphics.Matrix matrix) {
        matrix.mapRect(rectF);
        return rectF;
    }

    public static final android.graphics.Region xor(android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.graphics.Region region = new android.graphics.Region(rect);
        android.graphics.Region.Op item = android.graphics.Region.Op.XOR;
        region.op(rect2, item);
        return region;
    }

    public static final android.graphics.Region xor(android.graphics.RectF rectF, android.graphics.RectF rectF2) {
        android.graphics.Rect rect = new android.graphics.Rect();
        rectF.roundOut(rect);
        android.graphics.Region region = new android.graphics.Region(rect);
        android.graphics.Rect rect2 = new android.graphics.Rect();
        rectF2.roundOut(rect2);
        android.graphics.Region.Op item = android.graphics.Region.Op.XOR;
        region.op(rect2, item);
        return region;
    }
}
