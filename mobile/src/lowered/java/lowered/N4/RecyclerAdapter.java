package lowered.N4;

/** RecyclerAdapter.kt (N4.P) */
public final class RecyclerAdapter {
    /** LN4/P$c; */
    public static Object k;
    /** LC3/a; */
    public static Object l;
    /** LO4/c; */
    public Object recyclerDataManager;
    /** Lt7/a; */
    public Object updateDividers;
    /** Lt7/a; */
    public Object getViewHoldersToRebind;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runOnMain;
    /** LN4/P$e; */
    public Object filter;
    /** LN4/P$c$a; */
    public Object entitiesDiffer;
    public boolean hasAnchor;
    /** LN4/P$d; */
    public Object assistant;
    /** Ljava/util/HashMap; */
    public Object entityTypes;
    /** LN4/b; */
    public Object anchorEntity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.N4.RecyclerAdapter$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N4.RecyclerAdapter$c) o0).$init(o1);
        api.N4.RecyclerAdapter.k = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.N4.RecyclerAdapter.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.N4.RecyclerAdapter.l = o0;
        return;
    }

    /** <init>(LO4/c;Lt7/a;Lt7/a;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object recyclerDataManager, Object updateDividers, Object getViewHoldersToRebind, int addAnchor, Object runOnMain) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N4.RecyclerAdapter.k;
                    o1 = api.N4.RecyclerAdapter$c.a(o0);
                    ((api.androidx.recyclerview.widget.ListAdapter) self).$init(o1);
                    ((api.N4.RecyclerAdapter) self).recyclerDataManager = recyclerDataManager;
                    ((api.N4.RecyclerAdapter) self).updateDividers = updateDividers;
                    ((api.N4.RecyclerAdapter) self).getViewHoldersToRebind = getViewHoldersToRebind;
                    ((api.N4.RecyclerAdapter) self).runOnMain = runOnMain;
                    updateDividers = api.N4.RecyclerAdapter$e.$allocate();
                    ((api.N4.RecyclerAdapter$e) updateDividers).$init(self);
                    ((api.N4.RecyclerAdapter) self).filter = updateDividers;
                    updateDividers = api.N4.RecyclerAdapter$c.a(o0);
                    ((api.N4.RecyclerAdapter) self).entitiesDiffer = updateDividers;
                    ((api.N4.RecyclerAdapter) self).hasAnchor = addAnchor;
                    updateDividers = api.N4.RecyclerAdapter$d.$allocate();
                    ((api.N4.RecyclerAdapter$d) updateDividers).$init(self);
                    ((api.N4.RecyclerAdapter) self).assistant = updateDividers;
                    updateDividers = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) updateDividers).$init();
                    ((api.N4.RecyclerAdapter) self).entityTypes = updateDividers;
                    if (addAnchor == 0) { block = 2; continue; }
                case 1:
                    updateDividers = api.N4.b.$allocate();
                    ((api.N4.b) updateDividers).$init();
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    updateDividers = null;
                case 3:
                    ((api.N4.RecyclerAdapter) self).anchorEntity = updateDividers;
                    recyclerDataManager = ((api.O4.RecyclerDataManager) recyclerDataManager).h();
                    ((api.N4.RecyclerAdapter) self).submitList(recyclerDataManager);
                    return;
            }
        }
    }

    /** <init>(LO4/c;Lt7/a;Lt7/a;ZLm3/L;)V */
    public static void initialize$2(Object self, Object recyclerDataManager, Object updateDividers, Object getViewHoldersToRebind, int addAnchor, Object main) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0;
        o0 = "recyclerDataManager";
        api.kotlin.jvm.internal.Intrinsics.g(recyclerDataManager, o0);
        o0 = "updateDividers";
        api.kotlin.jvm.internal.Intrinsics.g(updateDividers, o0);
        o0 = "getViewHoldersToRebind";
        api.kotlin.jvm.internal.Intrinsics.g(getViewHoldersToRebind, o0);
        o0 = "main";
        api.kotlin.jvm.internal.Intrinsics.g(main, o0);
        o6 = api.N4.RecyclerAdapter$a.$allocate();
        ((api.N4.RecyclerAdapter$a) o6).$init(main);
        o1 = self;
        o2 = recyclerDataManager;
        o3 = updateDividers;
        o4 = getViewHoldersToRebind;
        i5 = addAnchor;
        ((api.N4.RecyclerAdapter) o1).$init(o2, o3, o4, i5, o6);
        return;
    }

    /** a(LN4/P;)V */
    public static void a(Object arg1) throws Throwable {
        api.N4.RecyclerAdapter.r(arg1);
        return;
    }

    /** b(LN4/P;)LN4/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.N4.RecyclerAdapter) arg1).anchorEntity;
        return arg1;
    }

    /** c()LN4/P$c; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.N4.RecyclerAdapter.k;
        return o0;
    }

    /** d(LN4/P;)LO4/c; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N4.RecyclerAdapter) arg1).recyclerDataManager;
        return arg1;
    }

    /** e(LN4/P;)Lkotlin/jvm/functions/Function1; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N4.RecyclerAdapter) arg1).runOnMain;
        return arg1;
    }

    /** r(LN4/P;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.N4.RecyclerAdapter.l;
                case 1:
                    try {
                        o1 = ((api.N4.RecyclerAdapter) arg1).updateDividers;
                        ((api.t7.Functions$a) o1).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "The error occurred while updating dividers";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 4:
                    o0 = api.N4.RecyclerAdapter.l;
                case 5:
                    try {
                        ((api.N4.RecyclerAdapter) arg1).o();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = caughtError;
                    o1 = "The error occurred while rebinding view holders ";
                    ((api.C3.Logger) o0).error(o1, arg1);
                case 8:
                    return;
            }
        }
    }

    /** f(Ljava/util/List;)Ljava/util/List; */
    public static Object f(Object self, Object arg1) throws Throwable {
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
                    o0 = ((api.N4.RecyclerAdapter) self).anchorEntity;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.f7.q.b1(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.N4.RecyclerAdapter) self).anchorEntity;
                    ((api.java.util.List) arg1).add(i0, o1);
                case 6:
                    return arg1;
            }
        }
    }

    /** g(LN4/e0;LN4/S;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N4.UniversalViewHolder) arg1).getBoundEntityHolder();
        ((api.C5.WeakHolder) o0).b(arg2);
        arg2 = ((api.N4.RecyclerEntities$S) arg2).getBindViewHolder();
        o0 = ((api.N4.UniversalViewHolder) arg1).getAssistant();
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        o1 = "itemView";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
        o1 = ((api.N4.RecyclerAdapter) self).assistant;
        ((api.t7.Functions$o) arg2).invoke(o0, arg1, o1);
        return;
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
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    oA1 = api.f7.q.o0(o0, position);
                    oA1 = bridge.Runtime.cast(oA1, api.N4.RecyclerEntities$S.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    position = ((api.N4.RecyclerAdapter) self).p(oA1);
                    block = 3; continue;
                case 2:
                    position = 0;
                    oA1 = null;
                case 3:
                    return position;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object query) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.N4.RecyclerAdapter.l;
        o1 = api.N4.RecyclerAdapter$f.$allocate();
        ((api.N4.RecyclerAdapter$f) o1).$init(query);
        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
        o0 = ((api.N4.RecyclerAdapter) self).filter;
        ((api.android.widget.Filter) o0).filter(query);
        return;
    }

    /** i()LN4/P$d; */
    public static Object getAssistant(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.RecyclerAdapter) self).assistant;
        return o0;
    }

    /** j()Z */
    public static int getHasAnchor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N4.RecyclerAdapter) self).hasAnchor;
        return i0;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.N4.RecyclerEntities$S.class);
                    i3 = ((api.N4.RecyclerEntities$S) o3).isVisibleForTalkBack();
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

    /** l()Ljava/lang/String; */
    public static Object getTypesKeys(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        o0 = ((api.N4.RecyclerAdapter) self).entityTypes;
        o1 = ((api.java.util.HashMap) o0).keySet();
        o0 = "<get-keys>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o7 = api.N4.RecyclerAdapter$k.e;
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
        o0 = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return o0;
    }

    /** m(LN4/e0;I)V */
    public static void m(Object self, Object holder, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(holder, o0);
                    o0 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o1 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.f7.q.o0(o0, arg2);
                    o0 = bridge.Runtime.cast(o0, api.N4.RecyclerEntities$S.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    holder = api.N4.RecyclerAdapter.l;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The recycler entity not found by position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.C3.AsyncLoggerDecorator) holder).warn(oA2);
                    return;
                case 2:
                    ((api.N4.RecyclerAdapter) self).g(holder, o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) holder).itemView;
                    o1 = api.N4.RecyclerAdapter$g.$allocate();
                    ((api.N4.RecyclerAdapter$g) o1).$init(o0, self, holder);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(oA2, o1);
                    return;
            }
        }
    }

    /** n(Landroid/view/ViewGroup;I)LN4/e0; */
    public static Object n(Object self, Object parent, int viewType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = ((api.N4.RecyclerAdapter) self).entityTypes;
                    o1 = api.java.lang.Integer.valueOf(viewType);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    viewType = ((api.java.lang.Number) o0).intValue();
                    o0 = api.N4.UniversalViewHolder.$allocate();
                    ((api.N4.UniversalViewHolder) o0).$init(parent, viewType);
                    return o0;
                case 2:
                    parent = api.java.lang.RuntimeException.$allocate();
                    o0 = ((api.N4.RecyclerAdapter) self).getTypesKeys();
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

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.RecyclerAdapter) self).getViewHoldersToRebind;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.M8.Sequence.class);
                    o1 = api.N4.RecyclerAdapter$h.e;
                    o0 = api.M8.k.z(o0, o1);
                    o1 = api.N4.RecyclerAdapter$i.$allocate();
                    ((api.N4.RecyclerAdapter$i) o1).$init(self);
                    o0 = api.M8.k.p(o0, o1);
                    o1 = api.N4.RecyclerAdapter$j.e;
                    o0 = api.M8.k.p(o0, o1);
                    o0 = ((api.M8.Sequence) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N4.UniversalViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.ListAdapter) self).getCurrentList();
                    o3 = "getCurrentList(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                    o2 = api.f7.q.o0(o2, i3);
                    o2 = bridge.Runtime.cast(o2, api.N4.RecyclerEntities$S.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o3 = ((api.N4.UniversalViewHolder) o1).getBoundEntityHolder();
                    o3 = ((api.C5.WeakHolder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.N4.RecyclerEntities$S.class);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    if (o3 == o2) { block = 1; continue; }
                case 7:
                    o4 = ((api.N4.RecyclerAdapter) self).entitiesDiffer;
                    i3 = ((api.N4.RecyclerAdapter$c$a) o4).a(o3, o2);
                    if (i3 == 0) { block = 1; continue; }
                case 8:
                    ((api.N4.RecyclerAdapter) self).g(o1, o2);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onBindViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder.class);
        ((api.N4.RecyclerAdapter) self).m(arg1, arg2);
        return;
    }

    /** onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object onCreateViewHolder(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.N4.RecyclerAdapter) self).n(arg1, arg2);
        return arg1;
    }

    /** onCurrentListChanged(Ljava/util/List;Ljava/util/List;)V */
    public static void onCurrentListChanged(Object self, Object previousList, Object currentList) throws Throwable {
        Object o0 = null;
        o0 = "previousList";
        api.kotlin.jvm.internal.Intrinsics.g(previousList, o0);
        o0 = "currentList";
        api.kotlin.jvm.internal.Intrinsics.g(currentList, o0);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$onCurrentListChanged(previousList, currentList);
        return;
    }

    /** p(LN4/S;)I */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        o1 = api.java.lang.Integer.valueOf(i0);
        o2 = ((api.N4.RecyclerAdapter) self).entityTypes;
        iA1 = ((api.N4.RecyclerEntities$S) arg1).getItemLayoutId();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.Map) o2).put(o1, arg1);
        return i0;
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object entities) throws Throwable {
        Object o0 = null;
        o0 = "entities";
        api.kotlin.jvm.internal.Intrinsics.g(entities, o0);
        o0 = api.N4.O.$allocate();
        ((api.N4.O) o0).$init(self);
        ((api.N4.RecyclerAdapter) self).submitList(entities, o0);
        return;
    }

    /** submitList(Ljava/util/List;)V */
    public static void submitList(Object self, Object list) throws Throwable {
        list = ((api.N4.RecyclerAdapter) self).f(list);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(list);
        return;
    }

    /** submitList(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void submitList2(Object self, Object list, Object commitCallback) throws Throwable {
        list = ((api.N4.RecyclerAdapter) self).f(list);
        ((api.androidx.recyclerview.widget.ListAdapter) self).$parent$submitList(list, commitCallback);
        return;
    }
}
