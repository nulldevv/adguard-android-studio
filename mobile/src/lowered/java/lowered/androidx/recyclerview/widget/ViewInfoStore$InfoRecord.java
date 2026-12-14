package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.ViewInfoStore$InfoRecord */
public final class ViewInfoStore$InfoRecord {
    public static final int FLAG_APPEAR = 2;
    public static final int FLAG_APPEAR_AND_DISAPPEAR = 3;
    public static final int FLAG_APPEAR_PRE_AND_POST = 14;
    public static final int FLAG_DISAPPEARED = 1;
    public static final int FLAG_POST = 8;
    public static final int FLAG_PRE = 4;
    public static final int FLAG_PRE_AND_POST = 12;
    /** Landroidx/core/util/Pools$Pool; */
    public static Object sPool;
    public int flags;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public Object postInfo;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo; */
    public Object preInfo;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.core.util.Pools$SimplePool.$allocate();
        i1 = 20;
        ((api.androidx.core.util.Pools$SimplePool) o0).$init(i1);
        api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.sPool = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** drainCache()V */
    public static void drainCache() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.sPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 0; continue;
                case 2:
                    return;
            }
        }
    }

    /** obtain()Landroidx/recyclerview/widget/ViewInfoStore$InfoRecord; */
    public static Object obtain() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.sPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.$allocate();
                    ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** recycle(Landroidx/recyclerview/widget/ViewInfoStore$InfoRecord;)V */
    public static void recycle(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).flags = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).preInfo = o0;
        ((api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord) arg1).postInfo = o0;
        o0 = api.androidx.recyclerview.widget.ViewInfoStore$InfoRecord.sPool;
        ((api.androidx.core.util.Pools$Pool) o0).release(arg1);
        return;
    }
}
