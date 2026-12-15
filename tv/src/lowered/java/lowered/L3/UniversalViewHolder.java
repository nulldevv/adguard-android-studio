package lowered.L3;

/** UniversalViewHolder.kt (L3.v) */
public final class UniversalViewHolder {
    /** LL3/v$b; */
    public static Object d;
    /** LF2/a; */
    public static Object e;
    /** Ljava/util/HashMap; */
    public Object viewsCache;
    /** LL3/v$a; */
    public Object assistant;
    /** Ly4/c; */
    public Object boundEntityHolder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.L3.UniversalViewHolder$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L3.UniversalViewHolder$b) o0).$init(o1);
        api.L3.UniversalViewHolder.d = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.L3.UniversalViewHolder.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.L3.UniversalViewHolder.e = o0;
        return;
    }

    /** <init>(Landroid/view/ViewGroup;I)V */
    public static void initialize(Object self, Object parentView, int itemLayoutId) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = "parentView";
        api.kotlin.jvm.internal.Intrinsics.f(parentView, o0);
        o0 = api.L3.UniversalViewHolder.d;
        parentView = api.L3.UniversalViewHolder$b.a(o0, parentView, itemLayoutId);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) self).$init(parentView);
        parentView = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) parentView).$init();
        ((api.L3.UniversalViewHolder) self).viewsCache = parentView;
        parentView = api.L3.UniversalViewHolder$a.$allocate();
        ((api.L3.UniversalViewHolder$a) parentView).$init(self);
        ((api.L3.UniversalViewHolder) self).assistant = parentView;
        parentView = api.y4.WeakHolder.$allocate();
        itemLayoutId = 0;
        oA2 = null;
        ((api.y4.WeakHolder) parentView).$init(oA2);
        ((api.L3.UniversalViewHolder) self).boundEntityHolder = parentView;
        return;
    }

    /** a()LL3/v$a; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.UniversalViewHolder) self).assistant;
        return o0;
    }

    /** b()Ly4/c; */
    public static Object getBoundEntityHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.UniversalViewHolder) self).boundEntityHolder;
        return o0;
    }
}
