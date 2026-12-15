package lowered.androidx.window.layout;

/** SafeWindowLayoutComponentProvider.kt (androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1) */
public final class SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1 {
    /** Ljava/lang/ClassLoader; */
    public Object $classLoader;

    /** <init>(Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1) self).$classLoader = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE;
                    o1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1) self).$classLoader;
                    o1 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$windowLayoutComponentClass(o0, o1);
                    o2 = api.android.app.Activity.class;
                    o3 = api.java.util.function.Consumer.class;
                    o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3};
                    o4 = "addWindowLayoutInfoListener";
                    o2 = ((api.java.lang.Class) o1).getMethod(o4, o2);
                    o4 = "removeWindowLayoutInfoListener";
                    o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                    o1 = ((api.java.lang.Class) o1).getMethod(o4, o3);
                    o3 = "addListenerMethod";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$isPublic(o0, o2);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = "removeListenerMethod";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$isPublic(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutComponentValid$1) self).invoke();
        return o0;
    }
}
