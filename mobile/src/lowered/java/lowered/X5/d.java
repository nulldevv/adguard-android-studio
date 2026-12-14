package lowered.X5;

/** X5.d */
public final class d {

    /** a(I[I[Ljava/lang/String;[I)Ljava/lang/String; */
    public static Object a(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 36;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= arg1) { block = 12; continue; }
                case 2:
                    i2 = ((int[]) arg2)[i1];
                    i3 = 1;
                    if (i2 == i3) { block = 10; continue; }
                case 3:
                    i3 = 2;
                    if (i2 == i3) { block = 10; continue; }
                case 4:
                    i3 = 3;
                    if (i2 == i3) { block = 8; continue; }
                case 5:
                    i3 = 4;
                    if (i2 == i3) { block = 8; continue; }
                case 6:
                    i3 = 5;
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    o2 = ((Object[]) arg3)[i1];
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 11; continue;
                case 10:
                    i2 = 91;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    i2 = ((int[]) arg4)[i1];
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    i2 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                case 11:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 12:
                    oA0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA0;
            }
        }
    }
}
