package lowered.androidx.window.layout;

/** SafeWindowLayoutComponentProvider.kt (androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2) */
public final class SafeWindowLayoutComponentProvider$windowLayoutComponent$2 {
    /** Landroidx/window/layout/SafeWindowLayoutComponentProvider$windowLayoutComponent$2; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2.$allocate();
        ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2) o0).$init();
        api.androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke()Landroidx/window/extensions/layout/WindowLayoutComponent; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.class;
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o2 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE;
                    i0 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.access$canUseWindowLayoutComponent(o2, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    try {
                        o0 = api.androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions();
                        o1 = ((api.androidx.window.extensions.WindowExtensions) o0).getWindowLayoutComponent();
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.extensions.layout.WindowLayoutComponent.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.extensions.layout.WindowLayoutComponent.class);
                case 6:
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider$windowLayoutComponent$2) self).invoke();
        return o0;
    }
}
