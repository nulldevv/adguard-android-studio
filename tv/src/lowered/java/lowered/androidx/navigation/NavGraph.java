package lowered.androidx.navigation;

/** NavGraph.kt (androidx.navigation.NavGraph) */
public final class NavGraph {
    /** Landroidx/navigation/NavGraph$Companion; */
    public static Object Companion;
    /** Landroidx/collection/SparseArrayCompat; */
    public Object nodes;
    public int startDestId;
    public String startDestIdName;
    public String startDestinationRoute;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavGraph$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavGraph$Companion) o0).$init(o1);
        api.androidx.navigation.NavGraph.Companion = o0;
        return;
    }

    /** <init>(Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object navGraphNavigator) throws Throwable {
        Object o0 = null;
        o0 = "navGraphNavigator";
        api.kotlin.jvm.internal.Intrinsics.f(navGraphNavigator, o0);
        ((api.androidx.navigation.NavDestination) self).$init(navGraphNavigator);
        navGraphNavigator = api.androidx.collection.SparseArrayCompat.$allocate();
        ((api.androidx.collection.SparseArrayCompat) navGraphNavigator).$init();
        ((api.androidx.navigation.NavGraph) self).nodes = navGraphNavigator;
        return;
    }

    /** findStartDestination(Landroidx/navigation/NavGraph;)Landroidx/navigation/NavDestination; */
    public static Object findStartDestination(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavGraph.Companion;
        arg1 = ((api.androidx.navigation.NavGraph$Companion) o0).findStartDestination(arg1);
        return arg1;
    }

    /** setStartDestinationId(I)V */
    public static void setStartDestinationId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) self).getId();
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavGraph) self).startDestinationRoute;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.navigation.NavGraph) self).setStartDestinationRoute(o1);
                case 3:
                    ((api.androidx.navigation.NavGraph) self).startDestId = arg1;
                    ((api.androidx.navigation.NavGraph) self).startDestIdName = o1;
                    return;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Start destination ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " cannot use the same id as the graph ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setStartDestinationRoute(Ljava/lang/String;)V */
    public static void setStartDestinationRoute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 2:
                    o0 = ((api.androidx.navigation.NavDestination) self).getRoute();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    i0 = api.V7.o.y(arg1);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).createRoute(arg1);
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 5:
                    ((api.androidx.navigation.NavGraph) self).startDestId = i0;
                    ((api.androidx.navigation.NavGraph) self).startDestinationRoute = arg1;
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot have an empty start destination route";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Start destination ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " cannot use the same route as the graph ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** addAll(Landroidx/navigation/NavGraph;)V */
    public static void addAll(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.f(other, o0);
                    other = ((api.androidx.navigation.NavGraph) other).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) other).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) other).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    ((api.java.util.Iterator) other).remove();
                    ((api.androidx.navigation.NavGraph) self).addDestination(o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** addDestination(Landroidx/navigation/NavDestination;)V */
    public static void addDestination(Object self, Object node) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "node";
                    api.kotlin.jvm.internal.Intrinsics.f(node, o0);
                    i0 = ((api.androidx.navigation.NavDestination) node).getId();
                    o1 = ((api.androidx.navigation.NavDestination) node).getRoute();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    node = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) node).$init(o0);
                    throw (Throwable) node;
                case 4:
                    o2 = ((api.androidx.navigation.NavDestination) self).getRoute();
                    o3 = "Destination ";
                    if (o2 == null) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.navigation.NavDestination) self).getRoute();
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(node);
                    node = " cannot have the same route as graph ";
                    ((api.java.lang.StringBuilder) o0).append(node);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    node = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    node = ((api.java.lang.Object) node).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(node);
                    throw (Throwable) o0;
                case 8:
                    i1 = ((api.androidx.navigation.NavDestination) self).getId();
                    if (i0 == i1) { block = 16; continue; }
                case 9:
                    o1 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o0 = ((api.androidx.collection.SparseArrayCompat) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    if (o0 != node) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    o1 = ((api.androidx.navigation.NavDestination) node).getParent();
                    if (o1 != null) { block = 15; continue; }
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.navigation.NavDestination) o0).setParent(o1);
                case 14:
                    ((api.androidx.navigation.NavDestination) node).setParent(self);
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    i1 = ((api.androidx.navigation.NavDestination) node).getId();
                    ((api.androidx.collection.SparseArrayCompat) o0).put(i1, node);
                    return;
                case 15:
                    node = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) node).$init(o0);
                    throw (Throwable) node;
                case 16:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(node);
                    node = " cannot have the same id as graph ";
                    ((api.java.lang.StringBuilder) o0).append(node);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    node = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    node = ((api.java.lang.Object) node).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(node);
                    throw (Throwable) o0;
            }
        }
    }

    /** addDestinations(Ljava/util/Collection;)V */
    public static void addDestinations(Object self, Object nodes) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "nodes";
                    api.kotlin.jvm.internal.Intrinsics.f(nodes, o0);
                    nodes = ((api.java.util.Collection) nodes).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) nodes).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) nodes).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.androidx.navigation.NavGraph) self).addDestination(o0);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** addDestinations([Landroidx/navigation/NavDestination;)V */
    public static void addDestinations2(Object self, Object nodes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "nodes";
                    api.kotlin.jvm.internal.Intrinsics.f(nodes, o0);
                    i0 = java.lang.reflect.Array.getLength(nodes);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) nodes)[i1];
                    ((api.androidx.navigation.NavGraph) self).addDestination(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavGraph) self).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.Iterator) o0).next();
                    ((api.java.util.Iterator) o0).remove();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 13; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.NavGraph ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavDestination) self).$parent$$equals(other);
                    if (i2 == 0) { block = 11; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.NavGraph) self).nodes;
                    i2 = ((api.androidx.collection.SparseArrayCompat) o2).size();
                    other = bridge.Runtime.cast(other, api.androidx.navigation.NavGraph.class);
                    o3 = ((api.androidx.navigation.NavGraph) other).nodes;
                    i3 = ((api.androidx.collection.SparseArrayCompat) o3).size();
                    if (i2 != i3) { block = 11; continue; }
                case 7:
                    i2 = ((api.androidx.navigation.NavGraph) self).getStartDestinationId();
                    i3 = ((api.androidx.navigation.NavGraph) other).getStartDestinationId();
                    if (i2 != i3) { block = 11; continue; }
                case 8:
                    o2 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o2 = api.androidx.collection.SparseArrayKt.valueIterator(o2);
                    o2 = api.U7.k.c(o2);
                    o2 = ((api.U7.Sequence) o2).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDestination.class);
                    o4 = ((api.androidx.navigation.NavGraph) other).nodes;
                    i5 = ((api.androidx.navigation.NavDestination) o3).getId();
                    o4 = ((api.androidx.collection.SparseArrayCompat) o4).get(i5);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 != 0) { block = 9; continue; }
                case 11:
                    i0 = i1;
                case 12:
                    return i0;
                case 13:
                    return i1;
            }
        }
    }

    /** findNode(I)Landroidx/navigation/NavDestination; */
    public static Object findNode(Object self, int resId) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        i0 = 1;
        oA1 = ((api.androidx.navigation.NavGraph) self).findNode(resId, i0);
        return oA1;
    }

    /** findNode(IZ)Landroidx/navigation/NavDestination; */
    public static Object findNode2(Object self, int resId, int searchParents) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o0 = ((api.androidx.collection.SparseArrayCompat) o0).get(resId);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (searchParents == 0) { block = 4; continue; }
                case 2:
                    oA2 = ((api.androidx.navigation.NavDestination) self).getParent();
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA2 = ((api.androidx.navigation.NavDestination) self).getParent();
                    api.kotlin.jvm.internal.Intrinsics.c(oA2);
                    o0 = ((api.androidx.navigation.NavGraph) oA2).findNode(resId);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** findNode(Ljava/lang/String;)Landroidx/navigation/NavDestination; */
    public static Object findNode3(Object self, Object route) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (route == null) { block = 4; continue; }
                case 1:
                    i0 = api.V7.o.y(route);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 1;
                    route = ((api.androidx.navigation.NavGraph) self).findNode(route, i0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    route = null;
                case 5:
                    return route;
            }
        }
    }

    /** findNode(Ljava/lang/String;Z)Landroidx/navigation/NavDestination; */
    public static Object findNode4(Object self, Object route, int searchParents) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "route";
                    api.kotlin.jvm.internal.Intrinsics.f(route, o0);
                    o0 = api.androidx.navigation.NavDestination.Companion;
                    o0 = ((api.androidx.navigation.NavDestination$Companion) o0).createRoute(route);
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    o1 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o0 = ((api.androidx.collection.SparseArrayCompat) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o0 = api.androidx.collection.SparseArrayKt.valueIterator(o0);
                    o0 = api.U7.k.c(o0);
                    o0 = ((api.U7.Sequence) o0).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDestination.class);
                    o3 = ((api.androidx.navigation.NavDestination) o3).matchDeepLink(route);
                    if (o3 == null) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    o0 = o2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                case 7:
                    if (o0 != null) { block = 11; continue; }
                case 8:
                    if (searchParents == 0) { block = 12; continue; }
                case 9:
                    oA2 = ((api.androidx.navigation.NavDestination) self).getParent();
                    if (oA2 == null) { block = 12; continue; }
                case 10:
                    oA2 = ((api.androidx.navigation.NavDestination) self).getParent();
                    api.kotlin.jvm.internal.Intrinsics.c(oA2);
                    o1 = ((api.androidx.navigation.NavGraph) oA2).findNode(route);
                    block = 12; continue;
                case 11:
                    o1 = o0;
                case 12:
                    return o1;
            }
        }
    }

    /** getDisplayName()Ljava/lang/String; */
    public static Object getDisplayName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) self).getId();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavDestination) self).getDisplayName();
                    block = 3; continue;
                case 2:
                    o0 = "the root navigation";
                case 3:
                    return o0;
            }
        }
    }

    /** getNodes()Landroidx/collection/SparseArrayCompat; */
    public static Object getNodes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraph) self).nodes;
        return o0;
    }

    /** getStartDestDisplayName()Ljava/lang/String; */
    public static Object getStartDestDisplayName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavGraph) self).startDestIdName;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavGraph) self).startDestinationRoute;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.navigation.NavGraph) self).startDestId;
                    o0 = api.java.lang.String.valueOf$2(i0);
                case 3:
                    ((api.androidx.navigation.NavGraph) self).startDestIdName = o0;
                case 4:
                    o0 = ((api.androidx.navigation.NavGraph) self).startDestIdName;
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }

    /** getStartDestination()I */
    public static int getStartDestination(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavGraph) self).getStartDestinationId();
        return i0;
    }

    /** getStartDestinationId()I */
    public static int getStartDestinationId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.navigation.NavGraph) self).startDestId;
        return i0;
    }

    /** getStartDestinationRoute()Ljava/lang/String; */
    public static Object getStartDestinationRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavGraph) self).startDestinationRoute;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavGraph) self).getStartDestinationId();
                    o1 = ((api.androidx.navigation.NavGraph) self).nodes;
                    i2 = ((api.androidx.collection.SparseArrayCompat) o1).size();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    i4 = ((api.androidx.collection.SparseArrayCompat) o1).keyAt(i3);
                    o5 = ((api.androidx.collection.SparseArrayCompat) o1).valueAt(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.navigation.NavDestination.class);
                    i0 = i0 * 31;
                    i0 = i0 + i4;
                    i0 = i0 * 31;
                    i4 = ((api.androidx.navigation.NavDestination) o5).$hashCode();
                    i0 = i0 + i4;
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavGraph$iterator$1.$allocate();
        ((api.androidx.navigation.NavGraph$iterator$1) o0).$init(self);
        return o0;
    }

    /** matchDeepLink(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch; */
    public static Object matchDeepLink(Object self, Object navDeepLinkRequest) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navDeepLinkRequest";
                    api.kotlin.jvm.internal.Intrinsics.f(navDeepLinkRequest, o0);
                    o0 = ((api.androidx.navigation.NavDestination) self).matchDeepLink3(navDeepLinkRequest);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) self).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.navigation.NavDestination.class);
                    o3 = ((api.androidx.navigation.NavDestination) o3).matchDeepLink2(navDeepLinkRequest);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 4:
                    navDeepLinkRequest = api.n6.q.B0(o1);
                    navDeepLinkRequest = bridge.Runtime.cast(navDeepLinkRequest, api.androidx.navigation.NavDestination$DeepLinkMatch.class);
                    navDeepLinkRequest = new api.androidx.navigation.NavDestination$DeepLinkMatch[] {(api.androidx.navigation.NavDestination$DeepLinkMatch) o0, (api.androidx.navigation.NavDestination$DeepLinkMatch) navDeepLinkRequest};
                    navDeepLinkRequest = api.n6.q.r(navDeepLinkRequest);
                    navDeepLinkRequest = api.n6.q.B0(navDeepLinkRequest);
                    navDeepLinkRequest = bridge.Runtime.cast(navDeepLinkRequest, api.androidx.navigation.NavDestination$DeepLinkMatch.class);
                    return navDeepLinkRequest;
            }
        }
    }

    /** matchDeepLinkExcludingChildren(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch; */
    public static Object matchDeepLinkExcludingChildren(Object self, Object request) throws Throwable {
        Object o0 = null;
        o0 = "request";
        api.kotlin.jvm.internal.Intrinsics.f(request, o0);
        request = ((api.androidx.navigation.NavDestination) self).matchDeepLink3(request);
        return request;
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void onInflate(Object self, Object arg1, Object attrs) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "attrs";
        api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
        ((api.androidx.navigation.NavDestination) self).onInflate2(arg1, attrs);
        o0 = ((api.android.content.Context) arg1).getResources();
        o1 = api.androidx.navigation.common.R$styleable.NavGraphNavigator;
        attrs = ((api.android.content.res.Resources) o0).obtainAttributes(attrs, o1);
        o0 = "context.resources.obtain\u2026vGraphNavigator\n        )";
        api.kotlin.jvm.internal.Intrinsics.e(attrs, o0);
        i0 = api.androidx.navigation.common.R$styleable.NavGraphNavigator_startDestination;
        i1 = 0;
        o1 = null;
        i0 = ((api.android.content.res.TypedArray) attrs).getResourceId(i0, i1);
        ((api.androidx.navigation.NavGraph) self).setStartDestinationId(i0);
        o0 = api.androidx.navigation.NavDestination.Companion;
        i1 = ((api.androidx.navigation.NavGraph) self).startDestId;
        arg1 = ((api.androidx.navigation.NavDestination$Companion) o0).getDisplayName(arg1, i1);
        ((api.androidx.navigation.NavGraph) self).startDestIdName = arg1;
        arg1 = api.m6.Unit.a;
        ((api.android.content.res.TypedArray) attrs).recycle();
        return;
    }

    /** remove(Landroidx/navigation/NavDestination;)V */
    public static void remove(Object self, Object node) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "node";
                    api.kotlin.jvm.internal.Intrinsics.f(node, o0);
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    iA1 = ((api.androidx.navigation.NavDestination) node).getId();
                    iA1 = ((api.androidx.collection.SparseArrayCompat) o0).indexOfKey(iA1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    o0 = ((api.androidx.collection.SparseArrayCompat) o0).valueAt(iA1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.NavDestination.class);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.navigation.NavDestination) o0).setParent(o1);
                    o0 = ((api.androidx.navigation.NavGraph) self).nodes;
                    ((api.androidx.collection.SparseArrayCompat) o0).removeAt(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setStartDestination(I)V */
    public static void setStartDestination(Object self, int startDestId) throws Throwable {
        ((api.androidx.navigation.NavGraph) self).setStartDestinationId(startDestId);
        return;
    }

    /** setStartDestination(Ljava/lang/String;)V */
    public static void setStartDestination2(Object self, Object startDestRoute) throws Throwable {
        Object o0 = null;
        o0 = "startDestRoute";
        api.kotlin.jvm.internal.Intrinsics.f(startDestRoute, o0);
        ((api.androidx.navigation.NavGraph) self).setStartDestinationRoute(startDestRoute);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.navigation.NavDestination) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavGraph) self).startDestinationRoute;
                    o1 = ((api.androidx.navigation.NavGraph) self).findNode(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.navigation.NavGraph) self).getStartDestinationId();
                    o1 = ((api.androidx.navigation.NavGraph) self).findNode(i1);
                case 2:
                    o2 = " startDestination=";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    if (o1 != null) { block = 8; continue; }
                case 3:
                    o1 = ((api.androidx.navigation.NavGraph) self).startDestinationRoute;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 5:
                    o1 = ((api.androidx.navigation.NavGraph) self).startDestIdName;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "0x";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.navigation.NavGraph) self).startDestId;
                    o2 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 8:
                    o2 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.androidx.navigation.NavDestination) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 9:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
