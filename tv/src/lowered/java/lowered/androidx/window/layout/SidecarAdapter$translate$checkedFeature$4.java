package lowered.androidx.window.layout;

/** SidecarAdapter.kt (androidx.window.layout.SidecarAdapter$translate$checkedFeature$4) */
public final class SidecarAdapter$translate$checkedFeature$4 {
    /** Landroidx/window/layout/SidecarAdapter$translate$checkedFeature$4; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$4.$allocate();
        ((api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$4) o0).$init();
        api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$4.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** invoke(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$require";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.androidx.window.sidecar.SidecarDisplayFeature) arg1).getRect();
                    i0 = ((api.android.graphics.Rect) o0).left;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.window.sidecar.SidecarDisplayFeature) arg1).getRect();
                    iA1 = ((api.android.graphics.Rect) arg1).top;
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.window.sidecar.SidecarDisplayFeature.class);
        arg1 = ((api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$4) self).invoke(arg1);
        return arg1;
    }
}
