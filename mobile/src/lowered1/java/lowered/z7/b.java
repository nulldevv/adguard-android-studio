package lowered.z7;

/** z7.b */
public final class b {
    public int e;
    public int i;
    public boolean j;
    public int k;

    /** <init>(CCI)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.f7.p) self).$init();
                    ((api.z7.b) self).e = arg3;
                    ((api.z7.b) self).i = arg2;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg3 <= 0) { block = 3; continue; }
                case 1:
                    arg3 = api.kotlin.jvm.internal.p.i(arg1, arg2);
                    if (arg3 > 0) { block = 5; continue; }
                case 2:
                    i0 = i1;
                    block = 5; continue;
                case 3:
                    arg3 = api.kotlin.jvm.internal.p.i(arg1, arg2);
                    if (arg3 < 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    ((api.z7.b) self).j = i0;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = arg2;
                case 8:
                    ((api.z7.b) self).k = arg1;
                    return;
            }
        }
    }

    /** a()C */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z7.b) self).k;
                    i1 = ((api.z7.b) self).i;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i1 = ((api.z7.b) self).j;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.z7.b) self).j = i1;
                    block = 5; continue;
                case 3:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    i1 = ((api.z7.b) self).e;
                    i1 = i1 + i0;
                    ((api.z7.b) self).k = i1;
                case 5:
                    i0 = (char) i0;
                    return i0;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z7.b) self).j;
        return i0;
    }
}
