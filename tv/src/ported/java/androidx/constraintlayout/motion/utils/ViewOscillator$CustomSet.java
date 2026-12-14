package androidx.constraintlayout.motion.utils;

/** ViewOscillator.java */
class ViewOscillator$CustomSet extends androidx.constraintlayout.motion.utils.ViewOscillator {
    protected androidx.constraintlayout.widget.ConstraintAttribute mCustom;
    float[] value;

    public ViewOscillator$CustomSet() {
        super();
        float[] array = new float[1];
        this.value = array;
    }

    public void setCustom(Object object) {
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = (androidx.constraintlayout.widget.ConstraintAttribute) object;
        this.mCustom = constraintAttribute;
    }

    public void setProperty(android.view.View view, float value) {
        float[] array = this.value;
        float value2 = this.get(value);
        array[0] = value2;
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = this.mCustom;
        float[] array2 = this.value;
        constraintAttribute.setInterpolatedValue(view, array2);
    }
}
