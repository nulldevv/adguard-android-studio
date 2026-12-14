package S6;

/** AnnotationsImpl.kt */
public final class h implements S6.g {
    public final java.util.List e;

    public h(java.util.List annotations) {
        kotlin.jvm.internal.p.f((Object) annotations, "annotations");
        this.e = annotations;
    }

    public boolean T(q7.c item) {
        return S6.g$b.b((S6.g) this, item);
    }

    public S6.c f(q7.c item) {
        return S6.g$b.a((S6.g) this, item);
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
