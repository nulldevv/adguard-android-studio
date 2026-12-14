package lowered.androidx.viewpager.widget;

/** androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform */
public final class PagerTitleStrip$SingleLineAllCapsTransform {
    /** Ljava/util/Locale; */
    public Object mLocale;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.text.method.SingleLineTransformationMethod) self).$init();
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
        arg1 = ((api.android.content.res.Configuration) arg1).locale;
        ((api.androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform) self).mLocale = arg1;
        return;
    }

    /** getTransformation(Ljava/lang/CharSequence;Landroid/view/View;)Ljava/lang/CharSequence; */
    public static Object getTransformation(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.text.method.ReplacementTransformationMethod) self).$parent$getTransformation(arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    arg2 = ((api.androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform) self).mLocale;
                    arg1 = ((api.java.lang.String) arg1).toUpperCase(arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }
}
