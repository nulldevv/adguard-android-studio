package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatTextHelper$1 */
public final class AppCompatTextHelper$1 {
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object this$0;
    public int val$fontWeight;
    public int val$style;
    /** Ljava/lang/ref/WeakReference; */
    public Object val$textViewWeak;

    /** <init>(Landroidx/appcompat/widget/AppCompatTextHelper;IILjava/lang/ref/WeakReference;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$fontWeight = arg2;
        ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$style = arg3;
        ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$textViewWeak = arg4;
        ((api.androidx.core.content.res.ResourcesCompat$FontCallback) self).$init();
        return;
    }

    /** onFontRetrievalFailed(I)V */
    public static void onFontRetrievalFailed(Object self, int arg1) throws Throwable {
        return;
    }

    /** onFontRetrieved(Landroid/graphics/Typeface;)V */
    public static void onFontRetrieved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$fontWeight;
                    i1 = -1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$style;
                    i1 = i1 & 2;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    arg1 = api.androidx.appcompat.widget.AppCompatTextHelper$Api28Impl.create(arg1, i0, i1);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).this$0;
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper$1) self).val$textViewWeak;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).onAsyncTypefaceReceived(o1, arg1);
                    return;
            }
        }
    }
}
