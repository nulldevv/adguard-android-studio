package lowered.N4;

/** UniversalViewHolder.kt (N4.e0) */
public final class UniversalViewHolder {
    /** LN4/e0$b; */
    public static Object d;
    /** LC3/a; */
    public static Object e;
    /** Ljava/util/HashMap; */
    public Object viewsCache;
    /** LN4/e0$a; */
    public Object assistant;
    /** LC5/c; */
    public Object boundEntityHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N4.UniversalViewHolder$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N4.UniversalViewHolder$b) o0).$init(o1);
        api.N4.UniversalViewHolder.d = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.N4.UniversalViewHolder.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.N4.UniversalViewHolder.e = o0;
        return;
    }

    /** <init>(Landroid/view/ViewGroup;I)V */
    public static void initialize(Object self, Object parentView, int itemLayoutId) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "parentView";
        api.kotlin.jvm.internal.Intrinsics.g(parentView, o0);
        o0 = api.N4.UniversalViewHolder.d;
        parentView = api.N4.UniversalViewHolder$b.a(o0, parentView, itemLayoutId);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).$init(parentView);
        parentView = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) parentView).$init();
        ((api.N4.UniversalViewHolder) self).viewsCache = parentView;
        parentView = api.N4.UniversalViewHolder$a.$allocate();
        ((api.N4.UniversalViewHolder$a) parentView).$init(self);
        ((api.N4.UniversalViewHolder) self).assistant = parentView;
        parentView = api.C5.WeakHolder.$allocate();
        itemLayoutId = 0;
        oA2 = null;
        ((api.C5.WeakHolder) parentView).$init(oA2);
        ((api.N4.UniversalViewHolder) self).boundEntityHolder = parentView;
        return;
    }

    /** a(LN4/e0;)Ljava/util/HashMap; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.N4.UniversalViewHolder) arg1).viewsCache;
        return arg1;
    }

    /** b()LN4/e0$a; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.UniversalViewHolder) self).assistant;
        return o0;
    }

    /** c()LC5/c; */
    public static Object getBoundEntityHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.UniversalViewHolder) self).boundEntityHolder;
        return o0;
    }
}
