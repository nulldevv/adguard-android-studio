package U6;

/** AbstractTypeAliasDescriptor.kt */
public final class d$d implements I7.h0 {
    public final U6.d a;

    public d$d(U6.d item) {
        this.a = item;
    }

    public R6.f0 c() {
        U6.d item = this.a;
        return item;
    }

    public java.util.List getParameters() {
        U6.d item = this.a;
        return item.J0();
    }

    public O6.h n() {
        R6.f0 item = this.c();
        return y7.c.j((R6.m) item);
    }

    public java.util.Collection o() {
        R6.f0 item = this.c();
        I7.O item2 = item.d0();
        I7.h0 item3 = ((I7.G) item2).J0();
        java.util.Collection collection = item3.o();
        kotlin.jvm.internal.p.e((Object) collection, "getSupertypes(...)");
        return collection;
    }

    public I7.h0 p(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public R6.h q() {
        R6.f0 item = this.c();
        return item;
    }

    public boolean r() {
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[typealias ");
        R6.f0 item = this.c();
        q7.f item2 = ((R6.J) item).getName();
        String text = item2.e();
        stringBuilder.append(text);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
