package A8;

/** StubTypes.kt */
public final class X extends A8.e implements E8.j {
    public final A8.h0 m;
    public final t8.h n;

    public X(B8.n originalTypeVariable, boolean flag, A8.h0 constructor) {
        super(originalTypeVariable, flag);
        kotlin.jvm.internal.p.g((Object) originalTypeVariable, "originalTypeVariable");
        kotlin.jvm.internal.p.g((Object) constructor, "constructor");
        this.m = constructor;
        G7.h item = ((A8.h0) originalTypeVariable).o();
        A8.O item2 = item.i();
        t8.h item3 = ((A8.G) item2).p();
        this.n = item3;
    }

    public A8.h0 J0() {
        return this.m;
    }

    public A8.e T0(boolean flag) {
        B8.n item = this.S0();
        A8.h0 item2 = this.J0();
        A8.X item3 = new A8.X(item, flag, item2);
        return item3;
    }

    public t8.h p() {
        return this.n;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Stub (BI): ");
        B8.n item = this.S0();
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
