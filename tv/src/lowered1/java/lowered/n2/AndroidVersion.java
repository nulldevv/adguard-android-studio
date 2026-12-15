package lowered.n2;

/** AndroidVersion.kt (n2.a) */
public final class AndroidVersion {
    /** Ln2/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.n2.AndroidVersion.$allocate();
        ((api.n2.AndroidVersion) o0).$init();
        api.n2.AndroidVersion.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()I */
    public static int getCurrentCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.android.os.Build$VERSION.SDK_INT;
        return i0;
    }

    /** b()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    switch (i0) {
                        case 24: block = 14; continue;
                        case 25: block = 13; continue;
                        case 26: block = 12; continue;
                        case 27: block = 11; continue;
                        case 28: block = 10; continue;
                        case 29: block = 9; continue;
                        case 30: block = 8; continue;
                        case 31: block = 7; continue;
                        case 32: block = 6; continue;
                        case 33: block = 5; continue;
                        case 34: block = 4; continue;
                        case 35: block = 3; continue;
                        case 36: block = 2; continue;
                    }
                case 1:
                    o0 = api.android.os.Build$VERSION.RELEASE;
                    i1 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " (API ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    block = 15; continue;
                case 2:
                    o0 = "Android 16 Baklava";
                    block = 15; continue;
                case 3:
                    o0 = "Android 15 Vanilla Ice Cream";
                    block = 15; continue;
                case 4:
                    o0 = "Android 14 Upside Down Cake";
                    block = 15; continue;
                case 5:
                    o0 = "Android 13 Tiramisu";
                    block = 15; continue;
                case 6:
                    o0 = "Android 12.1 Snow Cone";
                    block = 15; continue;
                case 7:
                    o0 = "Android 12 Snow Cone";
                    block = 15; continue;
                case 8:
                    o0 = "Android 11 Red Velvet Cake";
                    block = 15; continue;
                case 9:
                    o0 = "Android 10 Quince Tart";
                    block = 15; continue;
                case 10:
                    o0 = "Android 9 Pie";
                    block = 15; continue;
                case 11:
                    o0 = "Android 8.1 Oreo";
                    block = 15; continue;
                case 12:
                    o0 = "Android 8 Oreo";
                    block = 15; continue;
                case 13:
                    o0 = "Android 7.1 Nougat";
                    block = 15; continue;
                case 14:
                    o0 = "Android 7 Nougat";
                case 15:
                    return o0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object getCurrentNameInBrackets(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.n2.AndroidVersion) self).getCurrentName();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "[";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "]";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** d()Z */
    public static int isAndroidP(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 28;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** e()Z */
    public static int isAndroidQOrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int isAndroidR(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 30;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** g()Z */
    public static int isAndroidROrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** h()Z */
    public static int isAndroidSOrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 31;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int isAndroidTOrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j()Z */
    public static int isAndroidUOrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** k()Z */
    public static int isAndroidVOrNewer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.n2.AndroidVersion) self).getCurrentCode();
                    i1 = 35;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
