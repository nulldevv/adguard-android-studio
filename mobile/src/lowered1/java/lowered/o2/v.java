package lowered.o2;

/** o2.v */
public final class v {
    /** Lo2/v; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.o2.v.$allocate();
        ((api.o2.v) o0).$init();
        api.o2.v.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lo2/v;Lcom/adguard/android/storage/Theme;)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.o2.v) arg1).c(arg2);
        return iA0;
    }

    /** b(Lo2/v;Lcom/adguard/android/storage/Theme;)I */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.o2.v) arg1).d(arg2);
        return iA0;
    }

    /** c(Lcom/adguard/android/storage/Theme;)I */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.v$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 2;
                    i1 = 1;
                    if (iA1 == i1) { block = 8; continue; }
                case 1:
                    i2 = 3;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    if (iA1 == i2) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 8; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** d(Lcom/adguard/android/storage/Theme;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o2.v$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 7; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.w4;
                    block = 8; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = api.e.l.u4;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** e(Lcom/adguard/android/storage/Theme;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "theme";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.v$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.v4;
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    iA1 = api.e.l.t4;
                    block = 9; continue;
                case 7:
                    iA1 = api.e.l.r4;
                    block = 9; continue;
                case 8:
                    iA1 = api.e.l.s4;
                case 9:
                    return iA1;
            }
        }
    }

    /** f(Lo2/z0;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.o2.z0) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.g5.k.a;
                    i2 = 0;
                    o2 = null;
                    o2 = new api.e7.n[i2];
                    o3 = api.o2.v$b.$allocate();
                    ((api.o2.v$b) o3).$init(arg1);
                    ((api.g5.k) o1).o(o0, o2, o3);
                    return;
            }
        }
    }

    /** g(Lo2/z0;Lm3/e;Lcom/adguard/android/storage/Theme;ZZ)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    o1 = arg1;
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "bus";
                    o6 = arg2;
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "theme";
                    o4 = arg3;
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o1 = ((api.o2.z0) arg1).k();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.N1.e.SlideWithLine;
                    o0 = new api.N1.e[] {(api.N1.e) o0};
                    o7 = api.f7.V.e(o0);
                    i9 = 64;
                    i10 = 0;
                    o10 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg3;
                    i3 = arg5;
                    o4 = arg3;
                    i5 = arg4;
                    o6 = arg2;
                    api.D2.c.c(o1, o2, i3, o4, i5, o6, o7, o8, i9, o10);
                case 2:
                    return;
            }
        }
    }

    /** h(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLm3/e;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "host";
                    o6 = arg1;
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "currentTheme";
                    o2 = arg2;
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "bus";
                    o9 = arg4;
                    api.kotlin.jvm.internal.p.g(o9, o0);
                    o0 = "sourceView";
                    o10 = arg5;
                    api.kotlin.jvm.internal.p.g(o10, o0);
                    o0 = "onThemeApplied";
                    o4 = arg6;
                    api.kotlin.jvm.internal.p.g(o4, o0);
                    o0 = ((api.o2.z0) arg1).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o3).$init();
                    o11 = api.o2.v$c.$allocate();
                    o1 = o11;
                    o2 = arg2;
                    o4 = arg6;
                    o5 = arg5;
                    o6 = arg1;
                    o7 = o0;
                    i8 = arg3;
                    o9 = arg4;
                    ((api.o2.v$c) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    o2 = "Choose a color theme";
                    i3 = 0;
                    o3 = null;
                    o1 = o0;
                    o4 = arg5;
                    o5 = o11;
                    api.C4.l.b(o1, o2, o3, o4, o5, i6, o7);
                    return;
            }
        }
    }
}
