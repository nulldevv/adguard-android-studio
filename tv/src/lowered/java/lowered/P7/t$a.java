package lowered.P7;

/** modifierChecks.kt (P7.t$a) */
public final class t$a {
    public int b;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "must have at least ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " value parameter";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 1;
                    if (arg1 <= i1) { block = 2; continue; }
                case 1:
                    o1 = "s";
                    block = 3; continue;
                case 2:
                    o1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                    ((api.P7.t) self).$init(o0, o1);
                    ((api.P7.t$a) self).b = arg1;
                    return;
            }
        }
    }

    /** a(LR6/y;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "functionDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.R6.CallableDescriptor) arg1).i();
                    iA1 = ((api.java.util.List) arg1).size();
                    i0 = ((api.P7.t$a) self).b;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }
}
