package lowered.N4;

/** N4.P$c$a */
public final class P$c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.recyclerview.widget.DiffUtil$ItemCallback) self).$init();
        return;
    }

    /** a(LN4/S;LN4/S;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldItem";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "newItem";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    api.N4.P.c();
                    i0 = 1;
                case 1:
                    try {
                        o1 = ((api.N4.S) arg1).c();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.N4.S) arg1).c();
                        if (arg1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return i0;
            }
        }
    }

    /** areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int areContentsTheSame(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        arg2 = bridge.Runtime.cast(arg2, api.N4.S.class);
        iA1 = ((api.N4.P$c$a) self).a(arg1, arg2);
        return iA1;
    }

    /** areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int areItemsTheSame(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        arg2 = bridge.Runtime.cast(arg2, api.N4.S.class);
        iA1 = ((api.N4.P$c$a) self).b(arg1, arg2);
        return iA1;
    }

    /** b(LN4/S;LN4/S;)Z */
    public static int b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldItem";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "newItem";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    api.N4.P.c();
                case 1:
                    try {
                        o0 = ((api.N4.S) arg1).d();
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        iA1 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.N4.S) arg1).d();
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                case 8:
                    return iA1;
            }
        }
    }
}
