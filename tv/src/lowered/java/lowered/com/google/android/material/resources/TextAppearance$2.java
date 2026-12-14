package lowered.com.google.android.material.resources;

/** com.google.android.material.resources.TextAppearance$2 */
public final class TextAppearance$2 {
    /** Lcom/google/android/material/resources/TextAppearance; */
    public Object this$0;
    /** Lcom/google/android/material/resources/TextAppearanceFontCallback; */
    public Object val$callback;
    /** Landroid/content/Context; */
    public Object val$context;
    /** Landroid/text/TextPaint; */
    public Object val$textPaint;

    /** <init>(Lcom/google/android/material/resources/TextAppearance;Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.resources.TextAppearance$2) self).this$0 = arg1;
        ((api.com.google.android.material.resources.TextAppearance$2) self).val$context = arg2;
        ((api.com.google.android.material.resources.TextAppearance$2) self).val$textPaint = arg3;
        ((api.com.google.android.material.resources.TextAppearance$2) self).val$callback = arg4;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) self).$init();
        return;
    }

    /** onFontRetrievalFailed(I)V */
    public static void onFontRetrievalFailed(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.resources.TextAppearance$2) self).val$callback;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) o0).onFontRetrievalFailed(arg1);
        return;
    }

    /** onFontRetrieved(Landroid/graphics/Typeface;Z)V */
    public static void onFontRetrieved(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.google.android.material.resources.TextAppearance$2) self).this$0;
        o1 = ((api.com.google.android.material.resources.TextAppearance$2) self).val$context;
        o2 = ((api.com.google.android.material.resources.TextAppearance$2) self).val$textPaint;
        ((api.com.google.android.material.resources.TextAppearance) o0).updateTextPaintMeasureState(o1, o2, arg1);
        o0 = ((api.com.google.android.material.resources.TextAppearance$2) self).val$callback;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) o0).onFontRetrieved(arg1, arg2);
        return;
    }
}
