package lowered.N8;

/** N8.p */
public final class p {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Appendable;[Ljava/lang/CharSequence;)Ljava/lang/Appendable; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    ((api.java.lang.Appendable) arg1).append(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/Appendable;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.CharSequence.class);
                    ((api.java.lang.Appendable) arg1).append(arg2);
                    block = 9; continue;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA2 = (arg2 instanceof api.java.lang.CharSequence ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.CharSequence.class);
                    ((api.java.lang.Appendable) arg1).append(arg2);
                    block = 9; continue;
                case 6:
                    iA2 = (arg2 instanceof api.java.lang.Character ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Character.class);
                    iA1 = ((api.java.lang.Character) arg2).charValue();
                    ((api.java.lang.Appendable) arg1).append(iA1);
                    block = 9; continue;
                case 8:
                    arg2 = api.java.lang.String.valueOf(arg2);
                    ((api.java.lang.Appendable) arg1).append(arg2);
                case 9:
                    return;
            }
        }
    }
}
