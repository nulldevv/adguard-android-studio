package lowered.com.google.android.material.resources;

/** com.google.android.material.resources.TextAppearance$1 */
public final class TextAppearance$1 {
    /** Lcom/google/android/material/resources/TextAppearance; */
    public Object this$0;
    /** Lcom/google/android/material/resources/TextAppearanceFontCallback; */
    public Object val$callback;

    /** <init>(Lcom/google/android/material/resources/TextAppearance;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.resources.TextAppearance$1) self).this$0 = arg1;
        ((api.com.google.android.material.resources.TextAppearance$1) self).val$callback = arg2;
        ((api.androidx.core.content.res.ResourcesCompat$FontCallback) self).$init();
        return;
    }

    /** onFontRetrievalFailed(I)V */
    public static void onFontRetrievalFailed(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.resources.TextAppearance$1) self).this$0;
        i1 = 1;
        api.com.google.android.material.resources.TextAppearance.access$102(o0, i1);
        o0 = ((api.com.google.android.material.resources.TextAppearance$1) self).val$callback;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) o0).onFontRetrievalFailed(arg1);
        return;
    }

    /** onFontRetrieved(Landroid/graphics/Typeface;)V */
    public static void onFontRetrieved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.resources.TextAppearance$1) self).this$0;
        i1 = ((api.com.google.android.material.resources.TextAppearance) o0).textStyle;
        arg1 = api.android.graphics.Typeface.create(arg1, i1);
        api.com.google.android.material.resources.TextAppearance.access$002(o0, arg1);
        arg1 = ((api.com.google.android.material.resources.TextAppearance$1) self).this$0;
        i0 = 1;
        api.com.google.android.material.resources.TextAppearance.access$102(arg1, i0);
        arg1 = ((api.com.google.android.material.resources.TextAppearance$1) self).val$callback;
        o0 = ((api.com.google.android.material.resources.TextAppearance$1) self).this$0;
        o0 = api.com.google.android.material.resources.TextAppearance.access$000(o0);
        i1 = 0;
        o1 = null;
        ((api.com.google.android.material.resources.TextAppearanceFontCallback) arg1).onFontRetrieved(o0, i1);
        return;
    }
}
