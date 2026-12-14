package lowered.androidx.core.view;

/** androidx.core.view.TreeIterator */
public final class TreeIterator {
    /** Lkotlin/jvm/functions/Function1; */
    public Object getChildIterator;
    /** Ljava/util/Iterator; */
    public Object iterator;
    /** Ljava/util/List; */
    public Object stack;

    /** <init>(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.TreeIterator) self).getChildIterator = arg2;
        arg2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg2).$init();
        ((api.androidx.core.view.TreeIterator) self).stack = arg2;
        ((api.androidx.core.view.TreeIterator) self).iterator = arg1;
        return;
    }

    /** prepareNextIterator(Ljava/lang/Object;)V */
    public static void prepareNextIterator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.TreeIterator) self).getChildIterator;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.view.TreeIterator) self).stack;
                    o1 = ((api.androidx.core.view.TreeIterator) self).iterator;
                    ((api.java.util.List) o0).add(o1);
                    ((api.androidx.core.view.TreeIterator) self).iterator = arg1;
                    block = 6; continue;
                case 3:
                    arg1 = ((api.androidx.core.view.TreeIterator) self).iterator;
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 != 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.core.view.TreeIterator) self).stack;
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.core.view.TreeIterator) self).stack;
                    arg1 = api.n6.q.x0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Iterator.class);
                    ((api.androidx.core.view.TreeIterator) self).iterator = arg1;
                    arg1 = ((api.androidx.core.view.TreeIterator) self).stack;
                    api.n6.q.L(arg1);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.TreeIterator) self).iterator;
        i0 = ((api.java.util.Iterator) o0).hasNext();
        return i0;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.TreeIterator) self).iterator;
        o0 = ((api.java.util.Iterator) o0).next();
        ((api.androidx.core.view.TreeIterator) self).prepareNextIterator(o0);
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
