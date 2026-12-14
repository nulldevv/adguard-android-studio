package lowered.H6;

/** H6.g */
public final class g {
    public int e;
    public int i;
    public boolean j;
    public int k;

    /** <init>(III)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.n6.I) self).$init();
                    ((api.H6.g) self).e = arg3;
                    ((api.H6.g) self).i = arg2;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg3 <= 0) { block = 3; continue; }
                case 1:
                    if (arg1 > arg2) { block = 5; continue; }
                case 2:
                    i0 = i1;
                    block = 5; continue;
                case 3:
                    if (arg1 < arg2) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    ((api.H6.g) self).j = i0;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = arg2;
                case 8:
                    ((api.H6.g) self).k = arg1;
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H6.g) self).j;
        return i0;
    }

    /** nextInt()I */
    public static int nextInt(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H6.g) self).k;
                    i1 = ((api.H6.g) self).i;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    i1 = ((api.H6.g) self).j;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.H6.g) self).j = i1;
                    block = 5; continue;
                case 3:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
                case 4:
                    i1 = ((api.H6.g) self).e;
                    i1 = i1 + i0;
                    ((api.H6.g) self).k = i1;
                case 5:
                    return i0;
            }
        }
    }
}
