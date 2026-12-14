package androidx.transition;

/** RectEvaluator.java */
class RectEvaluator implements android.animation.TypeEvaluator {
    private android.graphics.Rect mRect;

    public RectEvaluator() {}

    public RectEvaluator(android.graphics.Rect rect) {
        this.mRect = rect;
    }

    public android.graphics.Rect evaluate(float value, android.graphics.Rect rect, android.graphics.Rect rect2) {
        int value2 = rect.left;
        int value3 = rect2.left;
        int value4 = (value3 - value2);
        float value5 = (float) value4;
        float value6 = (value5 * value);
        int value7 = (int) value6;
        int value8 = (value2 + value7);
        int value9 = rect.top;
        int value10 = rect2.top;
        int value11 = (value10 - value9);
        float value12 = (float) value11;
        float value13 = (value12 * value);
        int value14 = (int) value13;
        int value15 = (value9 + value14);
        int value16 = rect.right;
        int value17 = rect2.right;
        int value18 = (value17 - value16);
        float value19 = (float) value18;
        float value20 = (value19 * value);
        int value21 = (int) value20;
        int value22 = (value16 + value21);
        int value23 = rect.bottom;
        int value24 = rect2.bottom;
        int value25 = (value24 - value23);
        float value26 = (float) value25;
        float value27 = (value26 * value);
        int value28 = (int) value27;
        int value29 = (value23 + value28);
        android.graphics.Rect rect3 = this.mRect;
        if (rect3 != null) {
            rect3.set(value8, value15, value22, value29);
            return this.mRect;
        }
        return new android.graphics.Rect(value8, value15, value22, value29);
    }

    public Object evaluate(float value, Object object, Object object2) {
        android.graphics.Rect rect = (android.graphics.Rect) object;
        android.graphics.Rect rect2 = (android.graphics.Rect) object2;
        android.graphics.Rect rect3 = this.evaluate(value, rect, rect2);
        return rect3;
    }
}
