package P8;

/** JobSupport.kt */
public abstract class t0 extends P8.y implements P8.U, P8.i0 {
    public P8.u0 k;

    public t0() {
        super();
    }

    public P8.y0 b() {
        return null;
    }

    public void dispose() {
        P8.u0 item = this.u();
        item.r0(this);
    }

    public boolean f() {
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = P8.K.a((Object) this);
        stringBuilder.append(text);
        stringBuilder.append((char) 64);
        String text2 = P8.K.b((Object) this);
        stringBuilder.append(text2);
        stringBuilder.append("[job@");
        P8.u0 item = this.u();
        String text3 = P8.K.b((Object) item);
        stringBuilder.append(text3);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }

    public final P8.u0 u() {
        P8.u0 item = this.k;
        if (item == null) {
            kotlin.jvm.internal.p.x("job");
            return null;
        }
        return item;
    }

    public final void v(P8.u0 item) {
        this.k = item;
    }
}
