package X7;

/** AbstractCoroutine.kt */
public abstract class a extends X7.u0 implements X7.n0, r6.d, X7.G {
    public final r6.g j;

    public a(r6.g item, boolean flag, boolean flag2) {
        super(flag2);
        if (!flag) {
            r6.g item2 = item.plus((r6.g) this);
            this.j = item2;
            return;
        }
        X7.n0$b item3 = X7.n0.d;
        r6.g$b item4 = item.get((r6.g$c) item3);
        X7.n0 item5 = (X7.n0) item4;
        this.X(item5);
        r6.g item6 = item.plus((r6.g) this);
        this.j = item6;
    }

    public String C() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = X7.K.a((Object) this);
        stringBuilder.append(text);
        stringBuilder.append(" was cancelled");
        return stringBuilder.toString();
    }

    public void F0(Object object) {
        this.v(object);
    }

    public void G0(Throwable throwable, boolean flag) {

    }

    public void H0(Object object) {

    }

    public final void I0(X7.I item, Object object, kotlin.jvm.functions.Function2 function2) {
        item.invoke(function2, object, (r6.d) this);
    }

    public final void V(Throwable throwable) {
        r6.g item = this.j;
        X7.F.a(item, throwable);
    }

    public boolean f() {
        return super.f();
    }

    public final r6.g getContext() {
        return this.j;
    }

    public r6.g getCoroutineContext() {
        return this.j;
    }

    public String h0() {
        r6.g item = this.j;
        String text = X7.C.b(item);
        if (text != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((char) 34);
            stringBuilder.append(text);
            stringBuilder.append("\":");
            String text2 = super.h0();
            stringBuilder.append(text2);
            return stringBuilder.toString();
        }
        return super.h0();
    }

    public final void m0(Object object) {
        boolean flag = object instanceof X7.w;
        if (!flag) {
            this.H0(object);
            return;
        }
        X7.w item = (X7.w) object;
        Throwable throwable = item.a;
        boolean flag2 = item.a();
        this.G0(throwable, flag2);
    }

    public final void resumeWith(Object object) {
        Object object2 = X7.A.d(object, (kotlin.jvm.functions.Function1) null, 1, (Object) null);
        Object object3 = this.e0(object2);
        c8.F item = X7.v0.b;
        if (object3 != item) {
            this.F0(object3);
            return;
        }
    }
}
