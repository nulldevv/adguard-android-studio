package lowered.androidx.window.layout;

/** SafeWindowLayoutComponentProvider.kt (androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) */
public final class SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1 {
    /** Ljava/lang/ClassLoader; */
    public Object $classLoader;

    /** <init>(Ljava/lang/ClassLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) self).$classLoader = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE;
                    o1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) self).$classLoader;
                    o1 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$windowExtensionsProviderClass(o0, o1);
                    o2 = "getWindowExtensions";
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, o3);
                    o2 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) self).$classLoader;
                    o2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$windowExtensionsClass(o0, o2);
                    o3 = "getWindowExtensionsMethod";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o3 = "windowExtensionsClass";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$doesReturn$2(o0, o1, o2);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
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
        o0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$isWindowLayoutProviderValid$1) self).invoke();
        return o0;
    }
}
