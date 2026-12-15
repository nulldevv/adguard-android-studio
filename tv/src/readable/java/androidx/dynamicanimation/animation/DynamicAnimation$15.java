package androidx.dynamicanimation.animation;

/** DynamicAnimation.java */
class DynamicAnimation$15 extends FloatPropertyCompat {
    final DynamicAnimation this$0;
    final FloatValueHolder val$floatValueHolder;

    public DynamicAnimation$15(DynamicAnimation this$0, String text, FloatValueHolder val$floatValueHolder) {
        super(text);
        this.this$0 = this$0;
        this.val$floatValueHolder = val$floatValueHolder;
    }

    public float getValue(Object value) {
        return this.val$floatValueHolder.getValue();
    }

    public void setValue(Object value, float amount) {
        this.val$floatValueHolder.setValue(amount);
    }
}
