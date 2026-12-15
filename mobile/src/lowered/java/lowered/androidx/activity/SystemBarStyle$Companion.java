package lowered.androidx.activity;

/** EdgeToEdge.kt (androidx.activity.SystemBarStyle$Companion) */
public final class SystemBarStyle$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.SystemBarStyle$Companion) self).$init();
        return;
    }

    /** auto$default(Landroidx/activity/SystemBarStyle$Companion;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/activity/SystemBarStyle; */
    public static Object auto$default(Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = api.androidx.activity.SystemBarStyle$Companion$auto$1.INSTANCE;
                case 2:
                    arg1 = ((api.androidx.activity.SystemBarStyle$Companion) arg1).auto(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** auto(II)Landroidx/activity/SystemBarStyle; */
    public static Object auto(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        oA1 = api.androidx.activity.SystemBarStyle$Companion.auto$default(o0, i1, i2, o3, i4, o5);
        return oA1;
    }

    /** auto(IILkotlin/jvm/functions/Function1;)Landroidx/activity/SystemBarStyle; */
    public static Object auto2(Object self, int lightScrim, int darkScrim, Object detectDarkMode) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = "detectDarkMode";
        api.kotlin.jvm.internal.Intrinsics.g(detectDarkMode, o0);
        o0 = api.androidx.activity.SystemBarStyle.$allocate();
        i4 = 0;
        o4 = null;
        i6 = 0;
        o6 = null;
        o1 = o0;
        i2 = lightScrim;
        i3 = darkScrim;
        o5 = detectDarkMode;
        ((api.androidx.activity.SystemBarStyle) o1).$init(i2, i3, i4, o5, o6);
        return o0;
    }

    /** dark(I)Landroidx/activity/SystemBarStyle; */
    public static Object dark(Object self, int scrim) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        o6 = api.androidx.activity.SystemBarStyle.$allocate();
        o4 = api.androidx.activity.SystemBarStyle$Companion$dark$1.INSTANCE;
        i5 = 0;
        o5 = null;
        i3 = 2;
        o0 = o6;
        i1 = scrim;
        i2 = scrim;
        ((api.androidx.activity.SystemBarStyle) o0).$init(i1, i2, i3, o4, o5);
        return o6;
    }

    /** light(II)Landroidx/activity/SystemBarStyle; */
    public static Object light(Object self, int scrim, int darkScrim) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        o6 = api.androidx.activity.SystemBarStyle.$allocate();
        o4 = api.androidx.activity.SystemBarStyle$Companion$light$1.INSTANCE;
        i5 = 0;
        o5 = null;
        i3 = 1;
        o0 = o6;
        i1 = scrim;
        i2 = darkScrim;
        ((api.androidx.activity.SystemBarStyle) o0).$init(i1, i2, i3, o4, o5);
        return o6;
    }
}
