package a8;

/** typeEnhancement.kt */
public final class c implements K7.g {
    public final i8.c e;

    public c(i8.c fqNameToMatch) {
        kotlin.jvm.internal.p.g((Object) fqNameToMatch, "fqNameToMatch");
        this.e = fqNameToMatch;
    }

    public boolean E0(i8.c item) {
        return K7.g$b.b((K7.g) this, item);
    }

    public a8.b a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        i8.c item = this.e;
        boolean flag = kotlin.jvm.internal.p.b((Object) fqName, (Object) item);
        if (!flag) {
            return null;
        }
        a8.b item2 = a8.b.a;
        return item2;
    }

    public K7.c f(i8.c item) {
        a8.b item2 = this.a(item);
        return item2;
    }

    public boolean isEmpty() {
        return false;
    }

    public java.util.Iterator iterator() {
        java.util.List list = f7.q.m();
        return list.iterator();
    }
}
