package lowered.u9;

/** u9.j$a */
public final class j$a {
    public int e;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0x3f400000;
        i1 = 1;
        i2 = 16;
        ((api.java.util.LinkedHashMap) self).$init(i2, Float.intBitsToFloat(i0), i1);
        ((api.u9.j$a) self).e = arg1;
        return;
    }

    /** removeEldestEntry(Ljava/util/Map$Entry;)Z */
    public static int removeEldestEntry(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.u9.j$a) self).e;
                    if (iA1 < 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.util.AbstractMap) self).size();
                    i0 = ((api.u9.j$a) self).e;
                    if (iA1 <= i0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
