package androidx.appcompat.text;

/** AllCapsTransformationMethod.java */
public class AllCapsTransformationMethod implements android.text.method.TransformationMethod {
    private java.util.Locale mLocale;

    public AllCapsTransformationMethod(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        android.content.res.Configuration configuration = resources.getConfiguration();
        java.util.Locale locale = configuration.locale;
        this.mLocale = locale;
    }

    public CharSequence getTransformation(CharSequence charSequence, android.view.View view) {
        if (charSequence == null) {
            return null;
        }
        String text = charSequence.toString();
        java.util.Locale locale = this.mLocale;
        String text2 = text.toUpperCase(locale);
        return text2;
    }

    public void onFocusChanged(android.view.View view, CharSequence charSequence, boolean flag, int value, android.graphics.Rect rect) {

    }
}
