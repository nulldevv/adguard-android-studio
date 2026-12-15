package lowered.androidx.core.view;

/** ViewGroup.kt (androidx.core.view.TreeIterator) */
public final class TreeIterator {
    /** Lkotlin/jvm/functions/Function1; */
    public Object getChildIterator;
    /** Ljava/util/Iterator; */
    public Object iterator;
    /** Ljava/util/List; */
    public Object stack;

    /** <init>(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object rootIterator, Object getChildIterator) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.TreeIterator) self).getChildIterator = getChildIterator;
        getChildIterator = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) getChildIterator).$init();
        ((api.androidx.core.view.TreeIterator) self).stack = getChildIterator;
        ((api.androidx.core.view.TreeIterator) self).iterator = rootIterator;
        return;
    }

    /** prepareNextIterator(Ljava/lang/Object;)V */
    public static void prepareNextIterator(Object self, Object item) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.TreeIterator) self).getChildIterator;
                    item = ((api.kotlin.jvm.functions.Function1) o0).invoke(item);
                    item = bridge.Runtime.cast(item, api.java.util.Iterator.class);
                    if (item == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Iterator) item).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.view.TreeIterator) self).stack;
                    o1 = ((api.androidx.core.view.TreeIterator) self).iterator;
                    ((api.java.util.List) o0).add(o1);
                    ((api.androidx.core.view.TreeIterator) self).iterator = item;
                    block = 6; continue;
                case 3:
                    item = ((api.androidx.core.view.TreeIterator) self).iterator;
                    iA1 = ((api.java.util.Iterator) item).hasNext();
                    if (iA1 != 0) { block = 6; continue; }
                case 4:
                    item = ((api.androidx.core.view.TreeIterator) self).stack;
                    iA1 = ((api.java.util.Collection) item).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    item = ((api.androidx.core.view.TreeIterator) self).stack;
                    item = api.n6.q.x0(item);
                    item = bridge.Runtime.cast(item, api.java.util.Iterator.class);
                    ((api.androidx.core.view.TreeIterator) self).iterator = item;
                    item = ((api.androidx.core.view.TreeIterator) self).stack;
                    api.n6.q.L(item);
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
