package I7;

/** KotlinTypeFactory.kt */
public final class P extends I7.O {
    public final I7.h0 i;
    public final java.util.List j;
    public final boolean k;
    public final B7.h l;
    public final kotlin.jvm.functions.Function1 m;

    public P(I7.h0 constructor, java.util.List arguments, boolean flag, B7.h memberScope, kotlin.jvm.functions.Function1 refinedTypeFactory) {
        super();
        kotlin.jvm.internal.p.f((Object) constructor, "constructor");
        kotlin.jvm.internal.p.f((Object) arguments, "arguments");
        kotlin.jvm.internal.p.f((Object) memberScope, "memberScope");
        kotlin.jvm.internal.p.f((Object) refinedTypeFactory, "refinedTypeFactory");
        this.i = constructor;
        this.j = arguments;
        this.k = flag;
        this.l = memberScope;
        this.m = refinedTypeFactory;
        B7.h item = this.o();
        boolean flag2 = item instanceof K7.f;
        if (!flag2) {
            return;
        }
        B7.h item2 = this.o();
        boolean flag3 = item2 instanceof K7.l;
        if (!flag3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SimpleTypeImpl should not be created for error type: ");
            B7.h item3 = this.o();
            stringBuilder.append((Object) item3);
            stringBuilder.append((char) 10);
            I7.h0 item4 = this.J0();
            stringBuilder.append((Object) item4);
            String text = stringBuilder.toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
    }

    public java.util.List H0() {
        return this.j;
    }

    public I7.d0 I0() {
        I7.d0$a item = I7.d0.i;
        return item.i();
    }

    public I7.h0 J0() {
        return this.i;
    }

    public boolean K0() {
        return this.k;
    }

    public I7.G L0(J7.g item) {
        I7.O item2 = this.S0(item);
        return item2;
    }

    public I7.w0 N0(boolean flag) {
        I7.O item = this.Q0(flag);
        return item;
    }

    public I7.w0 O0(J7.g item) {
        I7.O item2 = this.S0(item);
        return item2;
    }

    public I7.w0 P0(I7.d0 item) {
        I7.O item2 = this.R0(item);
        return item2;
    }

    public I7.O Q0(boolean flag) {
        boolean flag2 = this.K0();
        if (flag != flag2) {
            if (!flag) {
                I7.K item = new I7.K((I7.O) this);
                return item;
            }
            I7.M item2 = new I7.M((I7.O) this);
            return item2;
        }
        return this;
    }

    public I7.O R0(I7.d0 newAttributes) {
        kotlin.jvm.internal.p.f((Object) newAttributes, "newAttributes");
        boolean flag = ((P7.a) newAttributes).isEmpty();
        if (!flag) {
            I7.Q item = new I7.Q((I7.O) this, newAttributes);
            return item;
        }
        return this;
    }

    public I7.O S0(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.functions.Function1 function1 = this.m;
        Object object = function1.invoke((Object) kotlinTypeRefiner);
        I7.O item = (I7.O) object;
        if (item != null) {
            return item;
        }
        return this;
    }

    public B7.h o() {
        return this.l;
    }
}
