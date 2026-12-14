package lowered.androidx.coordinatorlayout.widget;

/** androidx.coordinatorlayout.widget.DirectedAcyclicGraph */
public final class DirectedAcyclicGraph {
    /** Landroidx/collection/SimpleArrayMap; */
    public Object mGraph;
    /** Landroidx/core/util/Pools$Pool; */
    public Object mListPool;
    /** Ljava/util/ArrayList; */
    public Object mSortResult;
    /** Ljava/util/HashSet; */
    public Object mSortTmpMarked;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.core.util.Pools$SimplePool.$allocate();
        i1 = 10;
        ((api.androidx.core.util.Pools$SimplePool) o0).$init(i1);
        ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mListPool = o0;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortResult = o0;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortTmpMarked = o0;
        return;
    }

    /** dfs(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/HashSet;)V */
    public static void dfs(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg2).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.HashSet) arg3).contains(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    ((api.java.util.HashSet) arg3).add(arg1);
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.ArrayList) o0).get(i2);
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).dfs(o3, arg2, arg3);
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    ((api.java.util.HashSet) arg3).remove(arg1);
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    return;
                case 8:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "This graph contains cyclic dependencies";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getEmptyList()Ljava/util/ArrayList; */
    public static Object getEmptyList(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mListPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** poolList(Ljava/util/ArrayList;)V */
    public static void poolList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.util.ArrayList) arg1).clear();
        o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mListPool;
        ((api.androidx.core.util.Pools$Pool) o0).release(arg1);
        return;
    }

    /** addEdge(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void addEdge(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o0 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).getEmptyList();
                    o1 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg1, o0);
                case 4:
                    ((api.java.util.ArrayList) o0).add(arg2);
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "All nodes must be present in the graph before being added as an edge";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addNode(Ljava/lang/Object;)V */
    public static void addNode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, o1);
                case 2:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o2).valueAt(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).poolList(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    ((api.androidx.collection.SimpleArrayMap) o0).clear();
                    return;
            }
        }
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
        iA1 = ((api.androidx.collection.SimpleArrayMap) o0).containsKey(arg1);
        return iA1;
    }

    /** getIncomingEdges(Ljava/lang/Object;)Ljava/util/List; */
    public static Object getIncomingEdges(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
        arg1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** getOutgoingEdges(Ljava/lang/Object;)Ljava/util/List; */
    public static Object getOutgoingEdges(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o3 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o3 = ((api.androidx.collection.SimpleArrayMap) o3).valueAt(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    i3 = ((api.java.util.ArrayList) o3).contains(arg1);
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 6:
                    o3 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o3 = ((api.androidx.collection.SimpleArrayMap) o3).keyAt(i2);
                    ((api.java.util.ArrayList) o1).add(o3);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** getSortedList()Ljava/util/ArrayList; */
    public static Object getSortedList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortResult;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortTmpMarked;
                    ((api.java.util.HashSet) o0).clear();
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o2 = ((api.androidx.collection.SimpleArrayMap) o2).keyAt(i1);
                    o3 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortResult;
                    o4 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortTmpMarked;
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).dfs(o2, o3, o4);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mSortResult;
                    return o0;
            }
        }
    }

    /** hasOutgoingEdges(Ljava/lang/Object;)Z */
    public static int hasOutgoingEdges(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
                    o3 = ((api.androidx.collection.SimpleArrayMap) o3).valueAt(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.ArrayList) o3).contains(arg1);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) self).mGraph;
        i0 = ((api.androidx.collection.SimpleArrayMap) o0).size();
        return i0;
    }
}
