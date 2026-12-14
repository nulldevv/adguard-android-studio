package lowered.com.squareup.wire;

/** com.squareup.wire.q$b */
public final class q$b {
    public int e;

    /** <init>(ILkotlin/reflect/KClass;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown enum tag ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    arg2 = api.A6.a.b(arg2);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    block = 4; continue;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) self).$init(arg2);
                    ((api.com.squareup.wire.q$b) self).e = arg1;
                    return;
            }
        }
    }
}
