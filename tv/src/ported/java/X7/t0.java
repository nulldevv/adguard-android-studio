package X7;

/** JobSupport.kt */
public abstract class t0 extends X7.y implements X7.U, X7.i0 {
    public X7.u0 k;

    public t0() {
        super();
    }

    public X7.y0 b() {
        return null;
    }

    public void dispose() {
        X7.u0 item = this.u();
        item.r0(this);
    }

    public boolean f() {
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = X7.K.a((Object) this);
        stringBuilder.append(text);
        stringBuilder.append((char) 64);
        String text2 = X7.K.b((Object) this);
        stringBuilder.append(text2);
        stringBuilder.append("[job@");
        X7.u0 item = this.u();
        String text3 = X7.K.b((Object) item);
        stringBuilder.append(text3);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }

    public final X7.u0 u() {
        X7.u0 item = this.k;
        if (item == null) {
            kotlin.jvm.internal.p.w("job");
            return null;
        }
        return item;
    }

    public final void v(X7.u0 item) {
        this.k = item;
    }
}
