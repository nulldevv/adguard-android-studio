package A8;

/** AbstractTypeConstructor.kt */
public final class g$a implements A8.h0 {
    public final B8.g a;
    public final e7.g b;
    public final A8.g c;

    public g$a(A8.g item, B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        this.c = item;
        this.a = kotlinTypeRefiner;
        e7.k item2 = e7.k.PUBLICATION;
        A8.g$a$a item3 = new A8.g$a$a(this, item);
        e7.g item4 = e7.h.a(item2, (t7.a) item3);
        this.b = item4;
    }

    public static final B8.g c(A8.g$a item) {
        return item.a;
    }

    public final java.util.List d() {
        e7.g item = this.b;
        Object object = item.getValue();
        return (java.util.List) object;
    }

    public java.util.List e() {
        return this.d();
    }

    public boolean equals(Object object) {
        A8.g item = this.c;
        return ((A8.m) item).equals(object);
    }

    public java.util.List getParameters() {
        A8.g item = this.c;
        java.util.List list = ((A8.h0) item).getParameters();
        kotlin.jvm.internal.p.f((Object) list, "getParameters(...)");
        return list;
    }

    public int hashCode() {
        A8.g item = this.c;
        return ((A8.m) item).hashCode();
    }

    public G7.h o() {
        A8.g item = this.c;
        G7.h item2 = ((A8.h0) item).o();
        kotlin.jvm.internal.p.f((Object) item2, "getBuiltIns(...)");
        return item2;
    }

    public java.util.Collection p() {
        java.util.List list = this.e();
        return list;
    }

    public A8.h0 q(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.g item = this.c;
        return item.q(kotlinTypeRefiner);
    }

    public J7.h r() {
        A8.g item = this.c;
        return ((A8.m) item).r();
    }

    public boolean s() {
        A8.g item = this.c;
        return ((A8.h0) item).s();
    }

    public String toString() {
        A8.g item = this.c;
        return item.toString();
    }
}
