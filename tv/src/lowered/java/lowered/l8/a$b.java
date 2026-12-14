package lowered.l8;

/** l8.a$b */
public final class a$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/StringBuilder;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "%";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 3;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    block = 7; continue;
                case 3:
                    o0 = "%25";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1, i1, i0);
                    block = 7; continue;
                case 4:
                    o0 = "UTF-8";
                    o0 = api.java.nio.charset.Charset.forName(o0);
                    arg1 = ((api.java.lang.String) arg1).getBytes(o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    i2 = ((byte[]) arg1)[i1];
                    i3 = 37;
                    ((api.java.lang.StringBuilder) arg2).append$2(i3);
                    o3 = api.l8.a.a();
                    i4 = i2 >> 4;
                    i4 = i4 & 15;
                    i3 = ((char[]) o3)[i4];
                    ((api.java.lang.StringBuilder) arg2).append$2(i3);
                    o3 = api.l8.a.a();
                    i2 = i2 & 15;
                    i2 = ((char[]) o3)[i2];
                    ((api.java.lang.StringBuilder) arg2).append$2(i2);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }
}
