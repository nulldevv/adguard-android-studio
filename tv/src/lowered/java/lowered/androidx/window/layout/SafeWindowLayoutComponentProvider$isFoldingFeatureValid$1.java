package lowered.androidx.window.layout;

/** SafeWindowLayoutComponentProvider.kt (androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1) */
public final class SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1 {
    /** Ljava/lang/ClassLoader; */
    public Object $classLoader;

    /** <init>(Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1) self).$classLoader = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE;
                    o1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1) self).$classLoader;
                    o1 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$foldingFeatureClass(o0, o1);
                    o2 = "getBounds";
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.java.lang.Class) o1).getMethod(o2, o3);
                    o4 = "getType";
                    o4 = ((api.java.lang.Class) o1).getMethod(o4, o3);
                    o5 = "getState";
                    o1 = ((api.java.lang.Class) o1).getMethod(o5, o3);
                    o3 = "getBoundsMethod";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.android.graphics.Rect.class;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o3);
                    i3 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$doesReturn(o0, o2, o3);
                    if (i3 == 0) { block = 7; continue; }
                case 1:
                    i2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$isPublic(o0, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = "getTypeMethod";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o2);
                    o2 = api.java.lang.Integer.TYPE;
                    o3 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i3 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$doesReturn(o0, o4, o3);
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    i3 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$isPublic(o0, o4);
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    o3 = "getStateMethod";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    i2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$doesReturn(o0, o1, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    i0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$isPublic(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isFoldingFeatureValid$1) self).invoke();
        return o0;
    }
}
