package E6;

/** ImmutableList.kt */
public final class c extends f7.c implements java.util.RandomAccess, java.io.Serializable {
    public final java.util.ArrayList i;

    public c(java.util.List list) {
        super();
        kotlin.jvm.internal.p.g((Object) list, "list");
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list);
        this.i = arrayList;
    }

    public int a() {
        java.util.ArrayList arrayList = this.i;
        return arrayList.size();
    }

    public Object get(int value) {
        java.util.ArrayList arrayList = this.i;
        return arrayList.get(value);
    }

    public Object[] toArray() {
        java.util.ArrayList arrayList = this.i;
        Object[] array = new Object[0];
        return ((java.util.Collection) arrayList).toArray(array);
    }
}
