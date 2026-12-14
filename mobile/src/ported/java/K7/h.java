package K7;

/** AnnotationsImpl.kt */
public final class h implements K7.g {
    public final java.util.List e;

    public h(java.util.List annotations) {
        kotlin.jvm.internal.p.g((Object) annotations, "annotations");
        this.e = annotations;
    }

    public boolean E0(i8.c item) {
        return K7.g$b.b((K7.g) this, item);
    }

    public K7.c f(i8.c item) {
        return K7.g$b.a((K7.g) this, item);
    }

    public boolean isEmpty() {
        java.util.List list = this.e;
        return list.isEmpty();
    }

    public java.util.Iterator iterator() {
        java.util.List list = this.e;
        return list.iterator();
    }

    public String toString() {
        java.util.List list = this.e;
        return list.toString();
    }
}
