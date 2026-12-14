package I7;

/** AbstractTypeConstructor.kt */
public final class g$a implements I7.h0 {
    public final J7.g a;
    public final m6.g b;
    public final I7.g c;

    public g$a(I7.g item, J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        this.c = item;
        this.a = kotlinTypeRefiner;
        m6.k item2 = m6.k.PUBLICATION;
        I7.g$a$a item3 = new I7.g$a$a(this, item);
        m6.g item4 = m6.h.b(item2, (B6.a) item3);
        this.b = item4;
    }

    public static final J7.g c(I7.g$a item) {
        return item.a;
    }

    public final java.util.List d() {
        m6.g item = this.b;
        Object object = item.getValue();
        return (java.util.List) object;
    }

    public java.util.List e() {
        return this.d();
    }

    public boolean equals(Object object) {
        I7.g item = this.c;
        return ((I7.m) item).equals(object);
    }

    public java.util.List getParameters() {
        I7.g item = this.c;
        java.util.List list = ((I7.h0) item).getParameters();
        kotlin.jvm.internal.p.e((Object) list, "getParameters(...)");
        return list;
    }

    public int hashCode() {
        I7.g item = this.c;
        return ((I7.m) item).hashCode();
    }

    public O6.h n() {
        I7.g item = this.c;
        O6.h item2 = ((I7.h0) item).n();
        kotlin.jvm.internal.p.e((Object) item2, "getBuiltIns(...)");
        return item2;
    }

    public java.util.Collection o() {
        java.util.List list = this.e();
        return list;
    }

    public I7.h0 p(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.g item = this.c;
        return item.p(kotlinTypeRefiner);
    }

    public R6.h q() {
        I7.g item = this.c;
        return ((I7.m) item).q();
    }

    public boolean r() {
        I7.g item = this.c;
        return ((I7.h0) item).r();
    }

    public String toString() {
        I7.g item = this.c;
        return item.toString();
    }
}
