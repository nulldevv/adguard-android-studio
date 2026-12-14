package androidx.core.graphics.drawable;

/** TintAwareDrawable.java */
public interface TintAwareDrawable {
    void setTint(int value);

    void setTintList(android.content.res.ColorStateList colorStateList);

    void setTintMode(android.graphics.PorterDuff.Mode mode);
}
