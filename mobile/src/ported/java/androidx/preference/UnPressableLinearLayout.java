package androidx.preference;

/** UnPressableLinearLayout.java */
public class UnPressableLinearLayout extends android.widget.LinearLayout {
    public UnPressableLinearLayout(android.content.Context context) {
        this(context, (android.util.AttributeSet) null);
    }

    public UnPressableLinearLayout(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void dispatchSetPressed(boolean flag) {

    }
}
