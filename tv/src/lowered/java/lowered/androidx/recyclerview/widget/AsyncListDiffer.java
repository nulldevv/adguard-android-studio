package lowered.androidx.recyclerview.widget;

/** AsyncListDiffer.java (androidx.recyclerview.widget.AsyncListDiffer) */
public final class AsyncListDiffer {
    /** Ljava/util/concurrent/Executor; */
    public static Object sMainThreadExecutor;
    /** Landroidx/recyclerview/widget/AsyncDifferConfig; */
    public Object mConfig;
    /** Ljava/util/List; */
    public Object mList;
    /** Ljava/util/List; */
    public Object mListeners;
    /** Ljava/util/concurrent/Executor; */
    public Object mMainThreadExecutor;
    public int mMaxScheduledGeneration;
    /** Ljava/util/List; */
    public Object mReadOnlyList;
    /** Landroidx/recyclerview/widget/ListUpdateCallback; */
    public Object mUpdateCallback;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.AsyncListDiffer$MainThreadExecutor.$allocate();
        ((api.androidx.recyclerview.widget.AsyncListDiffer$MainThreadExecutor) o0).$init();
        api.androidx.recyclerview.widget.AsyncListDiffer.sMainThreadExecutor = o0;
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/ListUpdateCallback;Landroidx/recyclerview/widget/AsyncDifferConfig;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mListeners = o0;
                    o0 = api.java.util.Collections.emptyList();
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList = o0;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mUpdateCallback = arg1;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mConfig = arg2;
                    arg1 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) arg2).getMainThreadExecutor();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) arg2).getMainThreadExecutor();
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mMainThreadExecutor = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.recyclerview.widget.AsyncListDiffer.sMainThreadExecutor;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mMainThreadExecutor = arg1;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.AdapterListUpdateCallback.$allocate();
        ((api.androidx.recyclerview.widget.AdapterListUpdateCallback) o0).$init(arg1);
        arg1 = api.androidx.recyclerview.widget.AsyncDifferConfig$Builder.$allocate();
        ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) arg1).$init(arg2);
        arg1 = ((api.androidx.recyclerview.widget.AsyncDifferConfig$Builder) arg1).build();
        ((api.androidx.recyclerview.widget.AsyncListDiffer) self).$init(o0, arg1);
        return;
    }

    /** onCurrentListChanged(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void onCurrentListChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mListeners;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.AsyncListDiffer$ListListener.class);
                    o2 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer$ListListener) o1).onCurrentListChanged(arg1, o2);
                    block = 1; continue;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.Runnable) arg2).run();
                case 5:
                    return;
            }
        }
    }

    /** addListListener(Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;)V */
    public static void addListListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mListeners;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** getCurrentList()Ljava/util/List; */
    public static Object getCurrentList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList;
        return o0;
    }

    /** latchList(Ljava/util/List;Landroidx/recyclerview/widget/DiffUtil$DiffResult;Ljava/lang/Runnable;)V */
    public static void latchList(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList;
        ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mList = arg1;
        arg1 = api.java.util.Collections.unmodifiableList(arg1);
        ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList = arg1;
        arg1 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mUpdateCallback;
        ((api.androidx.recyclerview.widget.DiffUtil$DiffResult) arg2).dispatchUpdatesTo$2(arg1);
        ((api.androidx.recyclerview.widget.AsyncListDiffer) self).onCurrentListChanged(o0, arg3);
        return;
    }

    /** removeListListener(Landroidx/recyclerview/widget/AsyncListDiffer$ListListener;)V */
    public static void removeListListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mListeners;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** submitList(Ljava/util/List;)V */
    public static void submitList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.AsyncListDiffer) self).submitList(arg1, o0);
        return;
    }

    /** submitList(Ljava/util/List;Ljava/lang/Runnable;)V */
    public static void submitList$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mMaxScheduledGeneration;
                    i5 = i0 + 1;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mMaxScheduledGeneration = i5;
                    o3 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mList;
                    if (arg1 != o3) { block = 4; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.java.lang.Runnable) arg2).run();
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.util.List) o3).size();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mList = o2;
                    o2 = api.java.util.Collections.emptyList();
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList = o2;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mUpdateCallback;
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o2).onRemoved(i1, iA1);
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).onCurrentListChanged(o0, arg2);
                    return;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mList = arg1;
                    o2 = api.java.util.Collections.unmodifiableList(arg1);
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mReadOnlyList = o2;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mUpdateCallback;
                    iA1 = ((api.java.util.List) arg1).size();
                    ((api.androidx.recyclerview.widget.ListUpdateCallback) o2).onInserted(i1, iA1);
                    ((api.androidx.recyclerview.widget.AsyncListDiffer) self).onCurrentListChanged(o0, arg2);
                    return;
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) self).mConfig;
                    o0 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) o0).getBackgroundThreadExecutor();
                    o7 = api.androidx.recyclerview.widget.AsyncListDiffer$1.$allocate();
                    o1 = o7;
                    o2 = self;
                    o4 = arg1;
                    o6 = arg2;
                    ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o1).$init(o2, o3, o4, i5, o6);
                    ((api.java.util.concurrent.Executor) o0).execute(o7);
                    return;
            }
        }
    }
}
