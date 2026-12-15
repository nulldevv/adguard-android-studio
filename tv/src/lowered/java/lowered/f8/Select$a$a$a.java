package lowered.f8;

/** Select.kt (f8.a$a) */
public final class Select$a$a$a {
    /** Ljava/lang/Object; */
    public Object clauseObject;
    /** Ljava/lang/Object; */
    public Object param;
    /** LB6/o; */
    public Object onCancellationConstructor;
    /** Ljava/lang/Object; */
    public Object disposableHandleOrSegment;
    public int indexInSegment;
    /** Lf8/a; */
    public Object f;

    /** a(Lf8/b;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1; */
    public static Object a(Object self, Object select, Object internalResult) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f8.Select$a$a$a) self).onCancellationConstructor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.f8.Select$a$a$a) self).param;
                    select = ((api.B6.Functions$o) o0).invoke(select, o1, internalResult);
                    select = bridge.Runtime.cast(select, api.kotlin.jvm.functions.Function1.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    select = null;
                case 3:
                    return select;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f8.Select$a$a$a) self).disposableHandleOrSegment;
                    o1 = ((api.f8.Select$a$a$a) self).f;
                    i2 = (o0 instanceof api.c8.ConcurrentLinkedList$C ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.c8.ConcurrentLinkedList$C.class);
                    i2 = ((api.f8.Select$a$a$a) self).indexInSegment;
                    o1 = ((api.f8.Select$a) o1).getContext();
                    ((api.c8.ConcurrentLinkedList$C) o0).o(i2, o3, o1);
                    block = 6; continue;
                case 2:
                    i1 = (o0 instanceof api.X7.Job$U ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.X7.Job$U.class);
                case 4:
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    ((api.X7.Job$U) o3).dispose();
                case 6:
                    return;
            }
        }
    }
}
