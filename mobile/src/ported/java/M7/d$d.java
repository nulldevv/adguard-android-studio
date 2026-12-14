package M7;

/** AbstractTypeAliasDescriptor.kt */
public final class d$d implements A8.h0 {
    public final M7.d a;

    public d$d(M7.d item) {
        this.a = item;
    }

    public J7.f0 c() {
        M7.d item = this.a;
        return item;
    }

    public java.util.List getParameters() {
        M7.d item = this.a;
        return item.J0();
    }

    public G7.h o() {
        J7.f0 item = this.c();
        return q8.c.j((J7.m) item);
    }

    public java.util.Collection p() {
        J7.f0 item = this.c();
        A8.O item2 = item.a0();
        A8.h0 item3 = ((A8.G) item2).J0();
        java.util.Collection collection = item3.p();
        kotlin.jvm.internal.p.f((Object) collection, "getSupertypes(...)");
        return collection;
    }

    public A8.h0 q(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public J7.h r() {
        J7.f0 item = this.c();
        return item;
    }

    public boolean s() {
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[typealias ");
        J7.f0 item = this.c();
        i8.f item2 = ((J7.J) item).getName();
        String text = item2.d();
        stringBuilder.append(text);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
