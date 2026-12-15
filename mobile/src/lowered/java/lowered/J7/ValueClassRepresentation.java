package lowered.J7;

/** ValueClassRepresentation.kt (J7.i0) */
public abstract class ValueClassRepresentation {

    /** a(Li8/f;)Z */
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
        ((api.J7.ValueClassRepresentation) self).$init();
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;)LJ7/i0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (self instanceof api.J7.InlineClassRepresentation ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.J7.InlineClassRepresentation.$allocate();
                    o1 = self;
                    o1 = bridge.Runtime.cast(o1, api.J7.InlineClassRepresentation.class);
                    o2 = ((api.J7.InlineClassRepresentation) o1).d();
                    o1 = ((api.J7.InlineClassRepresentation) o1).e();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.E8.TypeSystemContext$j.class);
                    ((api.J7.InlineClassRepresentation) o0).$init(o2, arg1);
                    block = 7; continue;
                case 2:
                    i0 = (self instanceof api.J7.MultiFieldValueClassRepresentation ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.J7.ValueClassRepresentation) self).b();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.i8.Name.class);
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.E8.TypeSystemContext$j.class);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o2);
                    o2 = api.e7.Tuples$t.a(o3, o2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 4; continue;
                case 6:
                    o0 = api.J7.MultiFieldValueClassRepresentation.$allocate();
                    ((api.J7.MultiFieldValueClassRepresentation) o0).$init(o1);
                case 7:
                    return o0;
                case 8:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }
}
