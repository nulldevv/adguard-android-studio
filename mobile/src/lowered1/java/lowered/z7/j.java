package lowered.z7;

/** z7.j */
public final class j {
    public long e;
    public long i;
    public boolean j;
    public long k;

    /** <init>(JJJ)V */
    public static void initialize(Object self, long arg1, long arg2, long arg3) throws Throwable {
        Object oA6 = null;
        int i0 = 0, iA5 = 0, iA6 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.f7.J) self).$init();
                    ((api.z7.j) self).e = arg3;
                    ((api.z7.j) self).i = arg2;
                    l0 = 0L;
                    iA5 = Long.compare(arg3, l0);
                    iA6 = 0;
                    oA6 = null;
                    i0 = 1;
                    if (iA5 <= 0) { block = 3; continue; }
                case 1:
                    iA5 = Long.compare(arg1, arg2);
                    if (iA5 > 0) { block = 5; continue; }
                case 2:
                    iA6 = i0;
                    block = 5; continue;
                case 3:
                    iA5 = Long.compare(arg1, arg2);
                    if (iA5 < 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    ((api.z7.j) self).j = iA6;
                    if (iA6 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = arg2;
                case 8:
                    ((api.z7.j) self).k = arg1;
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.z7.j) self).j;
        return i0;
    }

    /** nextLong()J */
    public static long nextLong(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.z7.j) self).k;
                    l2 = ((api.z7.j) self).i;
                    i2 = Long.compare(l0, l2);
                    if (i2 != 0) { block = 4; continue; }
                case 1:
                    i2 = ((api.z7.j) self).j;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.z7.j) self).j = i2;
                    block = 5; continue;
                case 3:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    l2 = ((api.z7.j) self).e;
                    l2 = l2 + l0;
                    ((api.z7.j) self).k = l2;
                case 5:
                    return l0;
            }
        }
    }
}
