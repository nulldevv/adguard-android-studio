package lowered.androidx.core.splashscreen;

/** ThemeUtils.kt (androidx.core.splashscreen.ThemeUtils$Api31) */
public final class ThemeUtils$Api31 {
    /** Landroidx/core/splashscreen/ThemeUtils$Api31; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.splashscreen.ThemeUtils$Api31.$allocate();
        ((api.androidx.core.splashscreen.ThemeUtils$Api31) o0).$init();
        api.androidx.core.splashscreen.ThemeUtils$Api31.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyThemesSystemBarAppearance(Landroid/content/res/Resources$Theme;Landroid/view/View;)V */
    public static void applyThemesSystemBarAppearance(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "theme";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "decor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        i1 = 4;
        api.androidx.core.splashscreen.ThemeUtils$Api31.applyThemesSystemBarAppearance$default(arg1, arg2, o0, i1, o0);
        return;
    }

    /** applyThemesSystemBarAppearance(Landroid/content/res/Resources$Theme;Landroid/view/View;Landroid/util/TypedValue;)V */
    public static void applyThemesSystemBarAppearance2(Object theme, Object decor, Object tv) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "theme";
                    api.kotlin.jvm.internal.Intrinsics.g(theme, o0);
                    o0 = "decor";
                    api.kotlin.jvm.internal.Intrinsics.g(decor, o0);
                    o0 = "tv";
                    api.kotlin.jvm.internal.Intrinsics.g(tv, o0);
                    i0 = 0x10104e0;
                    i1 = 1;
                    i0 = ((api.android.content.res.Resources$Theme) theme).resolveAttribute(i0, tv, i1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) tv).data;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 8;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i2 = 0x101056c;
                    iA0 = ((api.android.content.res.Resources$Theme) theme).resolveAttribute(i2, tv, i1);
                    if (iA0 == 0) { block = 7; continue; }
                case 5:
                    iA0 = ((api.android.util.TypedValue) tv).data;
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    i0 = i0 | 16;
                case 7:
                    theme = api.androidx.core.splashscreen.p.a(decor);
                    api.kotlin.jvm.internal.Intrinsics.d(theme);
                    iA1 = 24;
                    api.androidx.core.splashscreen.q.a(theme, i0, iA1);
                    return;
            }
        }
    }

    /** applyThemesSystemBarAppearance$default(Landroid/content/res/Resources$Theme;Landroid/view/View;Landroid/util/TypedValue;ILjava/lang/Object;)V */
    public static void applyThemesSystemBarAppearance$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) arg3).$init();
                case 2:
                    api.androidx.core.splashscreen.ThemeUtils$Api31.applyThemesSystemBarAppearance(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
