package lowered.L3;

/** RecyclerAdapter.kt (L3.n) */
public final class RecyclerAdapter {
    /** LL3/n$c; */
    public static Object k;
    /** LF2/a; */
    public static Object l;
    /** LM3/c; */
    public Object recyclerDataManager;
    /** LB6/a; */
    public Object updateDividers;
    /** LB6/a; */
    public Object getViewHoldersToRebind;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runOnMain;
    /** LL3/n$e; */
    public Object filter;
    /** LL3/n$c$a; */
    public Object entitiesDiffer;
    public boolean hasAnchor;
    /** LL3/n$d; */
    public Object assistant;
    /** Ljava/util/HashMap; */
    public Object entityTypes;
    /** LL3/b; */
    public Object anchorEntity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.L3.RecyclerAdapter$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L3.RecyclerAdapter$c) o0).$init(o1);
        api.L3.RecyclerAdapter.k = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.L3.RecyclerAdapter.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.L3.RecyclerAdapter.l = o0;
        return;
    }

    /** <init>(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object recyclerDataManager, Object updateDividers, Object getViewHoldersToRebind, int addAnchor, Object runOnMain) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L3.RecyclerAdapter.k;
                    o1 = api.L3.RecyclerAdapter$c.a(o0);
                    ((api.androidx.recyclerview.widget.ListAdapter) self).$init(o1);
                    ((api.L3.RecyclerAdapter) self).recyclerDataManager = recyclerDataManager;
                    ((api.L3.RecyclerAdapter) self).updateDividers = updateDividers;
                    ((api.L3.RecyclerAdapter) self).getViewHoldersToRebind = getViewHoldersToRebind;
                    ((api.L3.RecyclerAdapter) self).runOnMain = runOnMain;
                    updateDividers = api.L3.RecyclerAdapter$e.$allocate();
                    ((api.L3.RecyclerAdapter$e) updateDividers).$init(self);
                    ((api.L3.RecyclerAdapter) self).filter = updateDividers;
                    updateDividers = api.L3.RecyclerAdapter$c.a(o0);
                    ((api.L3.RecyclerAdapter) self).entitiesDiffer = updateDividers;
                    ((api.L3.RecyclerAdapter) self).hasAnchor = addAnchor;
                    updateDividers = api.L3.RecyclerAdapter$d.$allocate();
                    ((api.L3.RecyclerAdapter$d) updateDividers).$init(self);
                    ((api.L3.RecyclerAdapter) self).assistant = updateDividers;
                    updateDividers = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) updateDividers).$init();
                    ((api.L3.RecyclerAdapter) self).entityTypes = updateDividers;
                    if (addAnchor == 0) { block = 2; continue; }
                case 1:
                    updateDividers = api.L3.b.$allocate();
                    ((api.L3.b) updateDividers).$init();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    updateDividers = null;
                case 3:
                    ((api.L3.RecyclerAdapter) self).anchorEntity = updateDividers;
                    recyclerDataManager = ((api.M3.RecyclerDataManager) recyclerDataManager).e();
                    ((api.L3.RecyclerAdapter) self).submitList(recyclerDataManager);
                    return;
            }
        }
    }

    /** <init>(LM3/c;LB6/a;LB6/a;ZLp2/K;)V */
    public static void initialize$2(Object self, Object recyclerDataManager, Object updateDividers, Object getViewHoldersToRebind, int addAnchor, Object main) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o0 = "recyclerDataManager";
        api.kotlin.jvm.internal.Intrinsics.f(recyclerDataManager, o0);
        o0 = "updateDividers";
        api.kotlin.jvm.internal.Intrinsics.f(updateDividers, o0);
        o0 = "getViewHoldersToRebind";
        api.kotlin.jvm.internal.Intrinsics.f(getViewHoldersToRebind, o0);
        o0 = "main";
        api.kotlin.jvm.internal.Intrinsics.f(main, o0);
        o6 = api.L3.RecyclerAdapter$a.$allocate();
        ((api.L3.RecyclerAdapter$a) o6).$init(main);
        o1 = self;
        o2 = recyclerDataManager;
        o3 = updateDividers;
        o4 = getViewHoldersToRebind;
        i5 = addAnchor;
        ((api.L3.RecyclerAdapter) o1).$init$2(o2, o3, o4, i5, o6);
        return;
    }

    /** a(LL3/n;)V */
    public static void a(Object arg1) throws Throwable {
        api.L3.RecyclerAdapter.p(arg1);
        return;
    }

    /** b(LL3/n;)LL3/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.L3.RecyclerAdapter) arg1).anchorEntity;
        return arg1;
    }

    /** c()LL3/n$c; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.L3.RecyclerAdapter.k;
        return o0;
    }

    /** d(LL3/n;)LM3/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.L3.RecyclerAdapter) arg1).recyclerDataManager;
        return arg1;
    }

    /** p(LL3/n;)V */
    public static void p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.L3.RecyclerAdapter.l;
                case 1:
                    try {
                        o1 = ((api.L3.RecyclerAdapter) arg1).updateDividers;
                        ((api.B6.Functions$a) o1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "The error occurred while updating dividers";
                    ((api.F2.Logger) o0).error(o2, o1);
                case 4:
                    o0 = api.L3.RecyclerAdapter.l;
                case 5:
                    try {
                        ((api.L3.RecyclerAdapter) arg1).m();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o1 = "The error occurred while rebinding view holders ";
                    ((api.F2.Logger) o0).error(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** e(Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.L3.RecyclerAdapter) self).anchorEntity;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.n6.q.b1(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.L3.RecyclerAdapter) self).anchorEntity;
                    ((api.java.util.List) arg1).add(i0, o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** f(LL3/v;LL3/p;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.L3.UniversalViewHolder) arg1).getBoundEntityHolder();
        ((api.y4.WeakHolder) o0).b(arg2);
        arg2 = ((api.L3.RecyclerEntities$p) arg2).getBindViewHolder();
        o0 = ((api.L3.UniversalViewHolder) arg1).getAssistant();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = "itemView";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
        o1 = ((api.L3.RecyclerAdapter) self).assistant;
        ((api.B6.Functions$o) arg2).invoke(o0, arg1, o1);
        return;
    }

    /** g()LL3/n$d; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L3.RecyclerAdapter) self).assistant;
        return o0;
    }

    /** getItemViewType(I)I */
    public static int getItemViewType(Object self, int position) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    oA1 = api.n6.q.p0(o0, position);
                    oA1 = bridge.Runtime.cast(oA1, api.L3.RecyclerEntities$p.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    position = ((api.L3.RecyclerAdapter) self).n(oA1);
                    block = 3; continue;
                case 2:
                    position = 0;
                    oA1 = null;
                case 3:
                    return position;
            }
        }
    }

    /** h()Z */
    public static int getHasAnchor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L3.RecyclerAdapter) self).hasAnchor;
        return i0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.L3.RecyclerEntities$p.class);
                    i3 = ((api.L3.RecyclerEntities$p) o3).isVisibleForTalkBack();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.List) o1).size();
                    return i0;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object getTypesKeys(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = ((api.L3.RecyclerAdapter) self).entityTypes;
        o1 = ((api.java.util.HashMap) o0).keySet();
        o0 = "<get-keys>(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o0);
        o7 = api.L3.RecyclerAdapter$j.e;
        i8 = 31;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return o0;
    }

    /** k(LL3/v;I)V */
    public static void k(Object self, Object holder, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.f(holder, o0);
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.n6.q.p0(o0, arg2);
                    o0 = bridge.Runtime.cast(o0, api.L3.RecyclerEntities$p.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    holder = api.L3.RecyclerAdapter.l;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The recycler entity not found by position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.AsyncLoggerDecorator) holder).warn(oA2);
                    return;
                case 2:
                    ((api.L3.RecyclerAdapter) self).f(holder, o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) holder).itemView;
                    o1 = api.L3.RecyclerAdapter$f.$allocate();
                    ((api.L3.RecyclerAdapter$f) o1).$init(o0, self, holder);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA2, o1);
                    return;
            }
        }
    }

    /** l(Landroid/view/ViewGroup;I)LL3/v; */
    public static Object l(Object self, Object parent, int viewType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.f(parent, o0);
                    o0 = ((api.L3.RecyclerAdapter) self).entityTypes;
                    o1 = api.java.lang.Integer.valueOf(viewType);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    viewType = ((api.java.lang.Number) o0).intValue();
                    o0 = api.L3.UniversalViewHolder.$allocate();
                    ((api.L3.UniversalViewHolder) o0).$init(parent, viewType);
                    return o0;
                case 2:
                    parent = api.java.lang.RuntimeException.$allocate();
                    o0 = ((api.L3.RecyclerAdapter) self).getTypesKeys();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Entity type not found by its ID ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(viewType);
                    oA2 = ", current type IDs: ";
                    ((api.java.lang.StringBuilder) o1).append(oA2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) parent).$init(oA2);
                    throw (Throwable) parent;
            }
        }
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L3.RecyclerAdapter) self).getViewHoldersToRebind;
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.U7.Sequence.class);
                    o1 = api.L3.RecyclerAdapter$g.e;
                    o0 = api.U7.k.z(o0, o1);
                    o1 = api.L3.RecyclerAdapter$h.$allocate();
                    ((api.L3.RecyclerAdapter$h) o1).$init(self);
                    o0 = api.U7.k.p(o0, o1);
                    o1 = api.L3.RecyclerAdapter$i.e;
                    o0 = api.U7.k.p(o0, o1);
                    o0 = ((api.U7.Sequence) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.L3.UniversalViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o3 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                    o2 = api.n6.q.p0(o2, i3);
                    o2 = bridge.Runtime.cast(o2, api.L3.RecyclerEntities$p.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.L3.UniversalViewHolder) o1).getBoundEntityHolder();
                    o3 = ((api.y4.WeakHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.L3.RecyclerEntities$p.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (o3 == o2) { block = 1; continue; }
                case 7:
                    o4 = ((api.L3.RecyclerAdapter) self).entitiesDiffer;
                    i3 = ((api.L3.RecyclerAdapter$c$a) o4).a(o3, o2);
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    ((api.L3.RecyclerAdapter) self).f(o1, o2);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** n(LL3/p;)I */
    public static int n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.L3.RecyclerAdapter) self).entityTypes;
        iA1 = ((api.L3.RecyclerEntities$p) arg1).getItemLayoutId();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Map) o2).put(o1, arg1);
        return i0;
    }

    /** o(Ljava/util/List;)V */
    public static void o(Object self, Object entities) throws Throwable {
        Object o0 = null;
        o0 = "entities";
        api.kotlin.jvm.internal.Intrinsics.f(entities, o0);
        o0 = api.L3.m.$allocate();
        ((api.L3.m) o0).$init(self);
        ((api.L3.RecyclerAdapter) self).submitList(entities, o0);
        return;
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder.class);
        ((api.L3.RecyclerAdapter) self).k(arg1, arg2);
        return;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.L3.RecyclerAdapter) self).l(arg1, arg2);
        return arg1;
    }

    /** onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V */
    public static void onCurrentListChanged(Object self, Object previousList, Object currentList) throws Throwable {
        Object o0 = null;
        o0 = "previousList";
        api.kotlin.jvm.internal.Intrinsics.f(previousList, o0);
        o0 = "currentList";
        api.kotlin.jvm.internal.Intrinsics.f(currentList, o0);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$onCurrentListChanged(previousList, currentList);
        return;
    }

    /** submitList(Ljava/util/List;)V */
    public static void submitList(Object self, Object list) throws Throwable {
        list = ((api.L3.RecyclerAdapter) self).e(list);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(list);
        return;
    }

    /** submitList(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void submitList2(Object self, Object list, Object commitCallback) throws Throwable {
        list = ((api.L3.RecyclerAdapter) self).e(list);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(list, commitCallback);
        return;
    }
}
