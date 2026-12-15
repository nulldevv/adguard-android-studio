package lowered.L3;

/** RecyclerAdapter.kt (L3.n$c$a) */
public final class RecyclerAdapter$c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.recyclerview.widget.DiffUtil$ItemCallback) self).$init();
        return;
    }

    /** a(LL3/p;LL3/p;)Z */
    public static int a(Object self, Object oldItem, Object newItem) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldItem";
                    api.kotlin.jvm.internal.Intrinsics.f(oldItem, o0);
                    o0 = "newItem";
                    api.kotlin.jvm.internal.Intrinsics.f(newItem, o0);
                    api.L3.RecyclerAdapter.c();
                    i0 = 1;
                case 1:
                    try {
                        o1 = ((api.L3.RecyclerEntities$p) oldItem).getAreContentsTheSame();
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        if (newItem != null) { block = 4; continue; }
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
                        oldItem = ((api.L3.RecyclerEntities$p) oldItem).getAreContentsTheSame();
                        if (oldItem == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        oldItem = ((api.kotlin.jvm.functions.Function1) oldItem).invoke(newItem);
                        oldItem = bridge.Runtime.cast(oldItem, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) oldItem).booleanValue();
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
        arg1 = bridge.Runtime.cast(arg1, api.L3.RecyclerEntities$p.class);
        arg2 = bridge.Runtime.cast(arg2, api.L3.RecyclerEntities$p.class);
        iA1 = ((api.L3.RecyclerAdapter$c$a) self).a(arg1, arg2);
        return iA1;
    }

    /** areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int areItemsTheSame(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.L3.RecyclerEntities$p.class);
        arg2 = bridge.Runtime.cast(arg2, api.L3.RecyclerEntities$p.class);
        iA1 = ((api.L3.RecyclerAdapter$c$a) self).b(arg1, arg2);
        return iA1;
    }

    /** b(LL3/p;LL3/p;)Z */
    public static int b(Object self, Object oldItem, Object newItem) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "oldItem";
                    api.kotlin.jvm.internal.Intrinsics.f(oldItem, o0);
                    o0 = "newItem";
                    api.kotlin.jvm.internal.Intrinsics.f(newItem, o0);
                    api.L3.RecyclerAdapter.c();
                case 1:
                    try {
                        o0 = ((api.L3.RecyclerEntities$p) oldItem).getAreItemsTheSame();
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        if (newItem != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        iA1 = api.kotlin.jvm.internal.Intrinsics.a(oldItem, newItem);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.L3.RecyclerEntities$p) oldItem).getAreItemsTheSame();
                        if (o0 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(newItem);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(oldItem, newItem);
                case 8:
                    return iA1;
            }
        }
    }
}
