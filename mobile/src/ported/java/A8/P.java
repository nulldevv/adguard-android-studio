package A8;

/** KotlinTypeFactory.kt */
public final class P extends A8.O {
    public final A8.h0 i;
    public final java.util.List j;
    public final boolean k;
    public final t8.h l;
    public final kotlin.jvm.functions.Function1 m;

    public P(A8.h0 constructor, java.util.List arguments, boolean flag, t8.h memberScope, kotlin.jvm.functions.Function1 refinedTypeFactory) {
        super();
        kotlin.jvm.internal.p.g((Object) constructor, "constructor");
        kotlin.jvm.internal.p.g((Object) arguments, "arguments");
        kotlin.jvm.internal.p.g((Object) memberScope, "memberScope");
        kotlin.jvm.internal.p.g((Object) refinedTypeFactory, "refinedTypeFactory");
        this.i = constructor;
        this.j = arguments;
        this.k = flag;
        this.l = memberScope;
        this.m = refinedTypeFactory;
        t8.h item = this.p();
        boolean flag2 = item instanceof C8.f;
        if (!flag2) {
            return;
        }
        t8.h item2 = this.p();
        boolean flag3 = item2 instanceof C8.l;
        if (!flag3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SimpleTypeImpl should not be created for error type: ");
            t8.h item3 = this.p();
            stringBuilder.append((Object) item3);
            stringBuilder.append((char) 10);
            A8.h0 item4 = this.J0();
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
    }

    public java.util.List H0() {
        return this.j;
    }

    public A8.d0 I0() {
        A8.d0$a item = A8.d0.i;
        return item.i();
    }

    public A8.h0 J0() {
        return this.i;
    }

    public boolean K0() {
        return this.k;
    }

    public A8.G L0(B8.g item) {
        A8.O item2 = this.S0(item);
        return item2;
    }

    public A8.w0 N0(boolean flag) {
        A8.O item = this.Q0(flag);
        return item;
    }

    public A8.w0 O0(B8.g item) {
        A8.O item2 = this.S0(item);
        return item2;
    }

    public A8.w0 P0(A8.d0 item) {
        A8.O item2 = this.R0(item);
        return item2;
    }

    public A8.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            if (!flag) {
                A8.K item = new A8.K((A8.O) this);
                return item;
            }
            A8.M item2 = new A8.M((A8.O) this);
            return item2;
        }
        return this;
    }

    public A8.O R0(A8.d0 newAttributes) {
        kotlin.jvm.internal.p.g((Object) newAttributes, "newAttributes");
        boolean flag = ((H8.a) newAttributes).isEmpty();
        if (!flag) {
            A8.Q item = new A8.Q((A8.O) this, newAttributes);
            return item;
        }
        return this;
    }

    public A8.O S0(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.functions.Function1 function1 = this.m;
        Object object = function1.invoke((Object) kotlinTypeRefiner);
        A8.O item = (A8.O) object;
        if (item != null) {
            return item;
        }
        return this;
    }

    public t8.h p() {
        return this.l;
    }
}
