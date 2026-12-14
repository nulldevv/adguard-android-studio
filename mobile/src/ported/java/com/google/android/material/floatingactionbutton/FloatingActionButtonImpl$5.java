package com.google.android.material.floatingactionbutton;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$5 implements android.animation.TypeEvaluator {
    android.animation.FloatEvaluator floatEvaluator;
    final com.google.android.material.floatingactionbutton.FloatingActionButtonImpl this$0;

    public FloatingActionButtonImpl$5(com.google.android.material.floatingactionbutton.FloatingActionButtonImpl floatingActionButtonImpl) {
        this.this$0 = floatingActionButtonImpl;
        android.animation.FloatEvaluator floatEvaluator = new android.animation.FloatEvaluator();
        this.floatEvaluator = floatEvaluator;
    }

    public Float evaluate(float value, Float item, Float item2) {
        android.animation.FloatEvaluator floatEvaluator2 = this.floatEvaluator;
        Float item3 = floatEvaluator2.evaluate(value, (Number) item, (Number) item2);
        float value2 = item3.floatValue();
        int value3 = (value2 == 0.10000000149011612f ? 0 : value2 < 0.10000000149011612f ? -1 : 1);
        if (value3 >= 0) {
            return Float.valueOf(value2);
        }
        return Float.valueOf(0.0f);
    }

    public Object evaluate(float value, Object object, Object object2) {
        Float item = (Float) object;
        Float item2 = (Float) object2;
        Float item3 = this.evaluate(value, item, item2);
        return item3;
    }
}
