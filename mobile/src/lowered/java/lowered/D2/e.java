package lowered.D2;

/** D2.e */
public final class e {
    /** LC3/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.D2.d.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.D2.e.a = o0;
        return;
    }

    /** a(Lcom/adguard/android/storage/Theme;Lt7/a;)Ljava/lang/Integer; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "theme";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "isSystemDarkTheme";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.D2.e$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 6; continue; }
                case 2:
                    iA1 = 3;
                    if (iA0 == iA1) { block = 10; continue; }
                case 3:
                    iA1 = 4;
                    if (iA0 != iA1) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = ((api.t7.a) arg2).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = api.e.m.c;
                    block = 9; continue;
                case 8:
                    iA0 = api.e.m.e;
                case 9:
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    block = 11; continue;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                case 11:
                    return arg1;
            }
        }
    }

    /** b(Lcom/adguard/android/storage/Theme;Lt7/a;ILjava/lang/Object;)Ljava/lang/Integer; */
    public static Object b(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.D2.e$b.e;
                case 2:
                    arg1 = api.D2.e.a(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** c(Lcom/adguard/android/storage/Theme;ZLt7/a;)I */
    public static int c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "theme";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "isSystemDarkTheme";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = api.D2.e$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg3 = arg1;
                    block = 6; continue;
                case 3:
                    arg3 = ((api.t7.a) arg3).invoke();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg3).booleanValue();
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    arg3 = api.com.adguard.android.storage.Theme.Dark;
                    block = 6; continue;
                case 5:
                    arg3 = api.com.adguard.android.storage.Theme.Light;
                case 6:
                    o0 = api.com.adguard.android.storage.Theme.Light;
                    if (arg3 != o0) { block = 9; continue; }
                case 7:
                    if (arg2 != 0) { block = 9; continue; }
                case 8:
                    iA2 = api.e.m.i;
                    block = 19; continue;
                case 9:
                    if (arg3 != o0) { block = 12; continue; }
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    iA2 = api.e.m.h;
                    block = 19; continue;
                case 12:
                    o0 = api.com.adguard.android.storage.Theme.Dark;
                    if (arg3 != o0) { block = 15; continue; }
                case 13:
                    if (arg2 != 0) { block = 15; continue; }
                case 14:
                    iA2 = api.e.m.f;
                    block = 19; continue;
                case 15:
                    if (arg3 != o0) { block = 18; continue; }
                case 16:
                    if (arg2 == 0) { block = 18; continue; }
                case 17:
                    iA2 = api.e.m.g;
                    block = 19; continue;
                case 18:
                    iA2 = api.e.m.i;
                    o0 = api.D2.e.a;
                    o1 = "The theme hasn\'t been resolved, let\'s take the default one (light)";
                    ((api.C3.a) o0).j(o1);
                case 19:
                    o0 = api.D2.e.a;
                    o1 = api.D2.e$d.$allocate();
                    ((api.D2.e$d) o1).$init(arg1, arg2, iA2);
                    ((api.C3.a) o0).o(o1);
                    return iA2;
            }
        }
    }

    /** d(Lcom/adguard/android/storage/Theme;ZLt7/a;ILjava/lang/Object;)I */
    public static int d(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.D2.e$c.e;
                case 2:
                    iA0 = api.D2.e.c(arg1, arg2, arg3);
                    return iA0;
            }
        }
    }
}
