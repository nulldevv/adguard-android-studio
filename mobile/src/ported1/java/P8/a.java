package P8;

/** AbstractCoroutine.kt */
public abstract class a extends P8.u0 implements P8.n0, j7.d, P8.G {
    public final j7.g j;

    public a(j7.g item, boolean flag, boolean flag2) {
        super(flag2);
        if (!flag) {
            j7.g item2 = item.plus((j7.g) this);
            this.j = item2;
            return;
        }
        P8.n0$b item3 = P8.n0.d;
        j7.g$b item4 = item.get((j7.g$c) item3);
        P8.n0 item5 = (P8.n0) item4;
        this.V(item5);
        j7.g item6 = item.plus((j7.g) this);
        this.j = item6;
    }

    public String B() {
        StringBuilder stringBuilder = new StringBuilder();
        String text = P8.K.a((Object) this);
        stringBuilder.append(text);
        stringBuilder.append(" was cancelled");
        return stringBuilder.toString();
    }

    public void F0(Object object) {
        this.u(object);
    }

    public void G0(Throwable throwable, boolean flag) {

    }

    public void H0(Object object) {

    }

    public final void I0(P8.I item, Object object, kotlin.jvm.functions.Function2 function2) {
        item.invoke(function2, object, (j7.d) this);
    }

    public final void U(Throwable throwable) {
        j7.g item = this.j;
        P8.F.a(item, throwable);
    }

    public boolean f() {
        return super.f();
    }

    public String g0() {
        j7.g item = this.j;
        String text = P8.C.b(item);
        if (text != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((char) 34);
            stringBuilder.append(text);
            stringBuilder.append("\":");
            String text2 = super.g0();
            stringBuilder.append(text2);
            return stringBuilder.toString();
        }
        return super.g0();
    }

    public final j7.g getContext() {
        return this.j;
    }

    public j7.g getCoroutineContext() {
        return this.j;
    }

    public final void m0(Object object) {
        boolean flag = object instanceof P8.w;
        if (!flag) {
            this.H0(object);
            return;
        }
        P8.w item = (P8.w) object;
        Throwable throwable = item.a;
        boolean flag2 = item.a();
        this.G0(throwable, flag2);
    }

    public final void resumeWith(Object object) {
        Object object2 = P8.A.d(object, (kotlin.jvm.functions.Function1) null, 1, (Object) null);
        Object object3 = this.d0(object2);
        U8.F item = P8.v0.b;
        if (object3 != item) {
            this.F0(object3);
            return;
        }
    }
}
