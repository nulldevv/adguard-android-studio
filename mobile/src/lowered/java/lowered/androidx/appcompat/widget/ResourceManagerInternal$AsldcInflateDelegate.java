package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ResourceManagerInternal$AsldcInflateDelegate */
public final class ResourceManagerInternal$AsldcInflateDelegate {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromXmlInner(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object createFromXmlInner(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.content.Context) arg1).getResources();
                        arg1 = api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat.createFromXmlInner(arg1, o0, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg2 = "AsldcInflateDelegate";
                    arg3 = "Exception while inflating <animated-selector>";
                    api.io.sentry.android.core.w0.e(arg2, arg3, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
