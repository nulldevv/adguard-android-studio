package lowered.r3;

/** ReplaySubject.kt (r3.a) */
public final class ReplaySubject {
    public int bufferSize;
    /** Lf7/h; */
    public Object buffer;

    /** <init>(I)V */
    public static void initialize(Object self, int bufferSize) throws Throwable {
        Object o0 = null;
        ((api.r3.Subject) self).$init();
        ((api.r3.ReplaySubject) self).bufferSize = bufferSize;
        o0 = api.f7.ArrayDeque.$allocate();
        ((api.f7.ArrayDeque) o0).$init(bufferSize);
        ((api.r3.ReplaySubject) self).buffer = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object dataType, Object data) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.g(dataType, o0);
                    ((api.r3.Subject) self).$parent$a(dataType, data);
                    dataType = ((api.r3.ReplaySubject) self).buffer;
                    iA1 = ((api.f7.AbstractMutableList) dataType).size();
                    i0 = ((api.r3.ReplaySubject) self).bufferSize;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    dataType = ((api.r3.ReplaySubject) self).buffer;
                    i0 = 0;
                    o0 = null;
                    ((api.f7.AbstractMutableList) dataType).remove(i0);
                case 2:
                    dataType = ((api.r3.ReplaySubject) self).buffer;
                    ((api.f7.ArrayDeque) dataType).addLast(data);
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V */
    public static void b(Object self, Object dataType, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.g(dataType, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.r3.Subject) self).$parent$b(dataType, arg2);
                    o0 = ((api.r3.ReplaySubject) self).buffer;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    ((api.kotlin.jvm.functions.Function2) arg2).invoke(dataType, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r3.ReplaySubject) self).buffer;
        ((api.f7.ArrayDeque) o0).clear();
        return;
    }
}
