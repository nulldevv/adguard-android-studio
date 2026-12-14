package androidx.navigation;

/** NavGraph.kt */
public final class NavGraph$iterator$1 implements java.util.Iterator, u7.a {
    private int index;
    final androidx.navigation.NavGraph this$0;
    private boolean wentToNext;

    public NavGraph$iterator$1(androidx.navigation.NavGraph navGraph) {
        this.this$0 = navGraph;
        this.index = -1;
    }

    public boolean hasNext() {
        int value = this.index;
        int value2 = (value + 1);
        androidx.navigation.NavGraph navGraph = this.this$0;
        androidx.collection.SparseArrayCompat sparseArrayCompat = navGraph.getNodes();
        int value3 = sparseArrayCompat.size();
        if (value2 >= value3) {
            return false;
        }
        return true;
    }

    public androidx.navigation.NavDestination nextTyped() {
        boolean flag = this.hasNext();
        if (!flag) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        this.wentToNext = true;
        androidx.navigation.NavGraph navGraph = this.this$0;
        androidx.collection.SparseArrayCompat sparseArrayCompat = navGraph.getNodes();
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        Object object = sparseArrayCompat.valueAt(value2);
        kotlin.jvm.internal.p.f(object, "nodes.valueAt(++index)");
        return (androidx.navigation.NavDestination) object;
    }

    public Object next() {
        androidx.navigation.NavDestination navDestination = this.nextTyped();
        return navDestination;
    }

    public void remove() {
        boolean flag = this.wentToNext;
        if (!flag) {
            String text = "You must call next() before you can remove an element".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        androidx.navigation.NavGraph navGraph = this.this$0;
        androidx.collection.SparseArrayCompat sparseArrayCompat = navGraph.getNodes();
        int value = this.index;
        Object object = sparseArrayCompat.valueAt(value);
        androidx.navigation.NavDestination navDestination = (androidx.navigation.NavDestination) object;
        navDestination.setParent((androidx.navigation.NavGraph) null);
        int value2 = this.index;
        sparseArrayCompat.removeAt(value2);
        int value3 = this.index;
        int value4 = (value3 + -1);
        this.index = value4;
        this.wentToNext = false;
    }
}
