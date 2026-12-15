package lowered.androidx.activity;

/** EdgeToEdge.kt (androidx.activity.SystemBarStyle) */
public final class SystemBarStyle {
    /** Landroidx/activity/SystemBarStyle$Companion; */
    public static Object Companion;
    public int darkScrim;
    /** Lkotlin/jvm/functions/Function1; */
    public Object detectDarkMode;
    public int lightScrim;
    public int nightMode;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.activity.SystemBarStyle$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.activity.SystemBarStyle$Companion) o0).$init(o1);
        api.androidx.activity.SystemBarStyle.Companion = o0;
        return;
    }

    /** <init>(IIILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, int lightScrim, int darkScrim, int nightMode, Object detectDarkMode) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.SystemBarStyle) self).lightScrim = lightScrim;
        ((api.androidx.activity.SystemBarStyle) self).darkScrim = darkScrim;
        ((api.androidx.activity.SystemBarStyle) self).nightMode = nightMode;
        ((api.androidx.activity.SystemBarStyle) self).detectDarkMode = detectDarkMode;
        return;
    }

    /** <init>(IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.activity.SystemBarStyle) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** auto(II)Landroidx/activity/SystemBarStyle; */
    public static Object auto(int arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.activity.SystemBarStyle.Companion;
        oA0 = ((api.androidx.activity.SystemBarStyle$Companion) o0).auto(arg1, arg2);
        return oA0;
    }

    /** auto(IILkotlin/jvm/functions/Function1;)Landroidx/activity/SystemBarStyle; */
    public static Object auto$2(int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.activity.SystemBarStyle.Companion;
        oA0 = ((api.androidx.activity.SystemBarStyle$Companion) o0).auto(arg1, arg2, arg3);
        return oA0;
    }

    /** dark(I)Landroidx/activity/SystemBarStyle; */
    public static Object dark(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.activity.SystemBarStyle.Companion;
        oA0 = ((api.androidx.activity.SystemBarStyle$Companion) o0).dark(arg1);
        return oA0;
    }

    /** light(II)Landroidx/activity/SystemBarStyle; */
    public static Object light(int arg1, int arg2) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.androidx.activity.SystemBarStyle.Companion;
        oA0 = ((api.androidx.activity.SystemBarStyle$Companion) o0).light(arg1, arg2);
        return oA0;
    }

    /** getDarkScrim$activity_release()I */
    public static int getDarkScrim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.SystemBarStyle) self).darkScrim;
        return i0;
    }

    /** getDetectDarkMode$activity_release()Lkotlin/jvm/functions/Function1; */
    public static Object getDetectDarkMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.SystemBarStyle) self).detectDarkMode;
        return o0;
    }

    /** getNightMode$activity_release()I */
    public static int getNightMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.SystemBarStyle) self).nightMode;
        return i0;
    }

    /** getScrim$activity_release(Z)I */
    public static int getScrim(Object self, int isDark) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (isDark == 0) { block = 2; continue; }
                case 1:
                    isDark = ((api.androidx.activity.SystemBarStyle) self).darkScrim;
                    block = 3; continue;
                case 2:
                    isDark = ((api.androidx.activity.SystemBarStyle) self).lightScrim;
                case 3:
                    return isDark;
            }
        }
    }

    /** getScrimWithEnforcedContrast$activity_release(Z)I */
    public static int getScrimWithEnforcedContrast(Object self, int isDark) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.SystemBarStyle) self).nightMode;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    isDark = 0;
                    oA1 = null;
                    block = 5; continue;
                case 2:
                    if (isDark == 0) { block = 4; continue; }
                case 3:
                    isDark = ((api.androidx.activity.SystemBarStyle) self).darkScrim;
                    block = 5; continue;
                case 4:
                    isDark = ((api.androidx.activity.SystemBarStyle) self).lightScrim;
                case 5:
                    return isDark;
            }
        }
    }
}
