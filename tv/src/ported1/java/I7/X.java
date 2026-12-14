package I7;

/** StubTypes.kt */
public final class X extends I7.e implements M7.j {
    public final I7.h0 m;
    public final B7.h n;

    public X(J7.n originalTypeVariable, boolean flag, I7.h0 constructor) {
        super(originalTypeVariable, flag);
        kotlin.jvm.internal.p.f((Object) originalTypeVariable, "originalTypeVariable");
        kotlin.jvm.internal.p.f((Object) constructor, "constructor");
        this.m = constructor;
        O6.h item = ((I7.h0) originalTypeVariable).n();
        I7.O item2 = item.i();
        B7.h item3 = ((I7.G) item2).o();
        this.n = item3;
    }

    public I7.h0 J0() {
        return this.m;
    }

    public I7.e T0(boolean flag) {
        J7.n item = this.S0();
        I7.h0 item2 = this.J0();
        I7.X item3 = new I7.X(item, flag, item2);
        return item3;
    }

    public B7.h o() {
        return this.n;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Stub (BI): ");
        J7.n item = this.S0();
        stringBuilder.append((Object) item);
        boolean flag = this.K0();
        if (!flag) {
            stringBuilder.append("");
            return stringBuilder.toString();
        }
        stringBuilder.append("?");
        return stringBuilder.toString();
    }
}
