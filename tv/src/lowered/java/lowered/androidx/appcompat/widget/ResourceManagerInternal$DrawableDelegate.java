package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ResourceManagerInternal$DrawableDelegate */
public final class ResourceManagerInternal$DrawableDelegate {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromXmlInner(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable; */
    public static Object createFromXmlInner(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.util.AttributeSet) arg3).getClassAttribute();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        o2 = api.androidx.appcompat.widget.ResourceManagerInternal$DrawableDelegate.class;
                        o2 = ((api.java.lang.Class) o2).getClassLoader();
                        o0 = ((api.java.lang.ClassLoader) o2).loadClass(o0);
                        o2 = api.android.graphics.drawable.Drawable.class;
                        o0 = ((api.java.lang.Class) o0).asSubclass(o2);
                        o0 = ((api.java.lang.Class) o0).getDeclaredConstructor(o1);
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
                        o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.Drawable.class);
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        api.androidx.appcompat.resources.Compatibility$Api21Impl.inflate(o0, arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    arg1 = caughtError;
                    arg2 = "DrawableDelegate";
                    arg3 = "Exception while inflating <drawable>";
                    api.io.sentry.android.core.w0.e(arg2, arg3, arg1);
                case 4:
                    return o1;
            }
        }
    }
}
