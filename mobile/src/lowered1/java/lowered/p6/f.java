package lowered.p6;

/** p6.f */
public final class f {

    /** a(Lo6/A;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p6.f$a.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = 4;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 5;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    arg1 = "HmacSha512";
                    return arg1;
                case 6:
                    o0 = api.java.security.NoSuchAlgorithmException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "hash unsupported for HMAC: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.security.NoSuchAlgorithmException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 7:
                    arg1 = "HmacSha384";
                    return arg1;
                case 8:
                    arg1 = "HmacSha256";
                    return arg1;
                case 9:
                    arg1 = "HmacSha224";
                    return arg1;
                case 10:
                    arg1 = "HmacSha1";
                    return arg1;
            }
        }
    }
}
