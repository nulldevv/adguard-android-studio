package lowered.x8;

/** x8.T0 */
public final class T0 {

    /** a(J)V */
    public static void a(long arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    l0 = 2147483647L;
                    i0 = Long.compare(arg1, l0);
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.x8.I.$allocate();
                    ((api.x8.I) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(J)Ljava/lang/String; */
    public static Object b(long arg1) throws Throwable {
        Object o0 = null, o5 = null, o7 = null, o8 = null, o9 = null, o12 = null, oA0 = null, oA1 = null;
        int i1 = 0, i7 = 0, i11 = 0, iA0 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.x8.T0.a(arg1);
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    l1 = 60L;
                    l3 = arg1 % l1;
                    arg1 = arg1 / l1;
                    l5 = arg1 % l1;
                    arg1 = arg1 / l1;
                    l1 = 24L;
                    l7 = arg1 % l1;
                    arg1 = arg1 / l1;
                    l1 = 7L;
                    l9 = arg1 % l1;
                    arg1 = arg1 / l1;
                    l1 = 0L;
                    i11 = Long.compare(arg1, l1);
                    if (i11 <= 0) { block = 2; continue; }
                case 1:
                    o12 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o12).$init();
                    ((api.java.lang.StringBuffer) o12).append(arg1);
                    oA0 = "W";
                    ((api.java.lang.StringBuffer) o12).append(oA0);
                    oA0 = ((api.java.lang.StringBuffer) o12).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA0);
                case 2:
                    iA0 = Long.compare(l9, l1);
                    if (iA0 <= 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA1).$init();
                    ((api.java.lang.StringBuffer) oA1).append(l9);
                    o9 = "D";
                    ((api.java.lang.StringBuffer) oA1).append(o9);
                    oA1 = ((api.java.lang.StringBuffer) oA1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                case 4:
                    iA1 = Long.compare(l7, l1);
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    o9 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o9).$init();
                    ((api.java.lang.StringBuffer) o9).append(l7);
                    o7 = "H";
                    ((api.java.lang.StringBuffer) o9).append(o7);
                    o7 = ((api.java.lang.StringBuffer) o9).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o7);
                case 6:
                    i7 = Long.compare(l5, l1);
                    if (i7 <= 0) { block = 8; continue; }
                case 7:
                    o8 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o8).$init();
                    ((api.java.lang.StringBuffer) o8).append(l5);
                    o5 = "M";
                    ((api.java.lang.StringBuffer) o8).append(o5);
                    o5 = ((api.java.lang.StringBuffer) o8).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o5);
                case 8:
                    i1 = Long.compare(l3, l1);
                    if (i1 > 0) { block = 13; continue; }
                case 9:
                    if (i11 != 0) { block = 14; continue; }
                case 10:
                    if (iA0 != 0) { block = 14; continue; }
                case 11:
                    if (iA1 != 0) { block = 14; continue; }
                case 12:
                    if (i7 != 0) { block = 14; continue; }
                case 13:
                    oA0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) oA0).$init();
                    ((api.java.lang.StringBuffer) oA0).append(l3);
                    oA1 = "S";
                    ((api.java.lang.StringBuffer) oA0).append(oA1);
                    oA0 = ((api.java.lang.StringBuffer) oA0).$toString();
                    ((api.java.lang.StringBuffer) o0).append(oA0);
                case 14:
                    oA0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return oA0;
            }
        }
    }
}
