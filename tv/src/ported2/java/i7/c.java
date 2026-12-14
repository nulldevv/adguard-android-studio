package i7;

/** typeEnhancement.kt */
public final class c implements S6.g {
    public final q7.c e;

    public c(q7.c fqNameToMatch) {
        kotlin.jvm.internal.p.f((Object) fqNameToMatch, "fqNameToMatch");
        this.e = fqNameToMatch;
    }

    public boolean T(q7.c item) {
        return S6.g$b.b((S6.g) this, item);
    }

    public i7.b a(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        q7.c item = this.e;
        boolean flag = kotlin.jvm.internal.p.a((Object) fqName, (Object) item);
        if (!flag) {
            return null;
        }
        i7.b item2 = i7.b.a;
        return item2;
    }

    public S6.c f(q7.c item) {
        i7.b item2 = this.a(item);
        return item2;
    }

    public boolean isEmpty() {
        return false;
    }

    public java.util.Iterator iterator() {
        java.util.List list = n6.q.m();
        return list.iterator();
    }
}
