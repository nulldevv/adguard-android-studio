package lowered.R6;

/** ValueClassRepresentation.kt (R6.i0) */
public abstract class ValueClassRepresentation {

    /** a(Lq7/f;)Z */
    public abstract boolean a(Object arg1);

    /** b()Ljava/util/List; */
    public abstract Object b();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.R6.ValueClassRepresentation) self).$init();
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;)LR6/i0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (self instanceof api.R6.InlineClassRepresentation ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.R6.InlineClassRepresentation.$allocate();
                    o1 = self;
                    o1 = bridge.Runtime.cast(o1, api.R6.InlineClassRepresentation.class);
                    o2 = ((api.R6.InlineClassRepresentation) o1).d();
                    o1 = ((api.R6.InlineClassRepresentation) o1).e();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.M7.TypeSystemContext$j.class);
                    ((api.R6.InlineClassRepresentation) o0).$init(o2, arg1);
                    block = 7; continue;
                case 2:
                    i0 = (self instanceof api.R6.MultiFieldValueClassRepresentation ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.R6.ValueClassRepresentation) self).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o3 = ((api.m6.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.q7.Name.class);
                    o2 = ((api.m6.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.M7.TypeSystemContext$j.class);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    o2 = api.m6.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 6:
                    o0 = api.R6.MultiFieldValueClassRepresentation.$allocate();
                    ((api.R6.MultiFieldValueClassRepresentation) o0).$init(o1);
                case 7:
                    return o0;
                case 8:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
