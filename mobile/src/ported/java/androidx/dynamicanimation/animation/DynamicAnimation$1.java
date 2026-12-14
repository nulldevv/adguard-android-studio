package androidx.dynamicanimation.animation;

/** DynamicAnimation.java */
final class DynamicAnimation$1 extends androidx.dynamicanimation.animation.DynamicAnimation$ViewProperty {
    public DynamicAnimation$1(String text) {
        super(text, (androidx.dynamicanimation.animation.DynamicAnimation$1) null);
    }

    public float getValue(android.view.View view) {
        return view.getTranslationX();
    }

    public float getValue(Object object) {
        android.view.View view = (android.view.View) object;
        return this.getValue(view);
    }

    public void setValue(android.view.View view, float value) {
        view.setTranslationX(value);
    }

    public void setValue(Object object, float value) {
        android.view.View view = (android.view.View) object;
        this.setValue(view, value);
    }
}
