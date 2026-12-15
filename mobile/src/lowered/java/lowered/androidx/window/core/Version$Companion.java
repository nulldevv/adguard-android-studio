package lowered.androidx.window.core;

/** Version.kt (androidx.window.core.Version$Companion) */
public final class Version$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.core.Version$Companion) self).$init();
        return;
    }

    /** getCURRENT()Landroidx/window/core/Version; */
    public static Object getCURRENT(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.access$getCURRENT$cp();
        return o0;
    }

    /** getUNKNOWN()Landroidx/window/core/Version; */
    public static Object getUNKNOWN(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.access$getUNKNOWN$cp();
        return o0;
    }

    /** getVERSION_0_1()Landroidx/window/core/Version; */
    public static Object getVERSION_0_1(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.access$getVERSION_0_1$cp();
        return o0;
    }

    /** getVERSION_1_0()Landroidx/window/core/Version; */
    public static Object getVERSION_1_0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.access$getVERSION_1_0$cp();
        return o0;
    }

    /** parse(Ljava/lang/String;)Landroidx/window/core/Version; */
    public static Object parse(Object self, Object versionString) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (versionString == null) { block = 25; continue; }
                case 1:
                    i1 = api.N8.o.y(versionString);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 25; continue;
                case 3:
                    o1 = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?";
                    o1 = api.java.util.regex.Pattern.compile(o1);
                    versionString = ((api.java.util.regex.Pattern) o1).matcher(versionString);
                    i1 = ((api.java.util.regex.Matcher) versionString).matches();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    i1 = 1;
                    o1 = ((api.java.util.regex.Matcher) versionString).group(i1);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    block = 8; continue;
                case 7:
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                    i1 = 2;
                    o1 = ((api.java.util.regex.Matcher) versionString).group(i1);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = o0;
                    block = 13; continue;
                case 12:
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                case 13:
                    if (o1 != null) { block = 15; continue; }
                case 14:
                    return o0;
                case 15:
                    i4 = ((api.java.lang.Integer) o1).intValue();
                    i1 = 3;
                    o1 = ((api.java.util.regex.Matcher) versionString).group(i1);
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    o1 = o0;
                    block = 18; continue;
                case 17:
                    i1 = api.java.lang.Integer.parseInt(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                case 18:
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    return o0;
                case 20:
                    i5 = ((api.java.lang.Integer) o1).intValue();
                    i0 = 4;
                    o1 = ((api.java.util.regex.Matcher) versionString).group(i0);
                    if (o1 == null) { block = 23; continue; }
                case 21:
                    versionString = ((api.java.util.regex.Matcher) versionString).group(i0);
                case 22:
                    o6 = versionString;
                    block = 24; continue;
                case 23:
                    versionString = "";
                    block = 22; continue;
                case 24:
                    versionString = api.androidx.window.core.Version.$allocate();
                    o0 = "description";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o0);
                    i7 = 0;
                    o7 = null;
                    o2 = versionString;
                    ((api.androidx.window.core.Version) o2).$init(i3, i4, i5, o6, o7);
                    return versionString;
                case 25:
                    return o0;
            }
        }
    }
}
