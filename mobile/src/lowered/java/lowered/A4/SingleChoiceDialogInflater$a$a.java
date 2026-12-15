package lowered.A4;

/** SingleChoiceDialogInflater.kt (A4.C$a$a) */
public final class SingleChoiceDialogInflater$a$a {
    /** LA4/z; */
    public Object e;
    /** Ly4/b; */
    public Object i;

    /** <init>(LA4/z;Ly4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.A4.SingleChoiceDialogInflater$a$a) self).e = arg1;
        ((api.A4.SingleChoiceDialogInflater$a$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.A4.SingleChoiceDialogInflater$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A4.SingleChoiceDialogInflater$a$a) self).e;
                    o0 = ((api.A4.ViewInfos$z) o0).getRecyclerConfig();
                    o0 = ((api.D4.Recycler$p) o0).c();
                    o1 = ((api.A4.SingleChoiceDialogInflater$a$a) self).e;
                    o2 = ((api.A4.SingleChoiceDialogInflater$a$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = api.A4.SingleChoiceDialogInflater$a$b.$allocate();
                    ((api.A4.SingleChoiceDialogInflater$a$b) o5).$init(o1, o2, o4);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
