package lowered.T2;

/** T2.g$b$b$f */
public final class g$b$b$f {

    /** <init>(LG/h$n;Ljava/lang/Integer;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "label";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.T2.g$b$b) self).$init(arg1, iA2, arg3);
                    return;
            }
        }
    }
}
