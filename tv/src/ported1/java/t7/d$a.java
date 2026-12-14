package t7;

/** DescriptorRendererImpl.kt */
public final class d$a implements R6.o {
    public final t7.d a;

    public d$a(t7.d item) {
        this.a = item;
    }

    public void A(R6.k0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.J(item, descriptor, true, builder, true);
    }

    public Object a(R6.y item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.p(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object b(R6.L item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.r(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object c(R6.Q item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.s(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object d(R6.g0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.z(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object e(R6.W item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.v(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object f(R6.V item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.u(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object g(R6.Y item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.x(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object h(R6.f0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.y(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object i(R6.l item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.o(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object j(R6.e item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.n(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object k(R6.k0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.A(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object l(R6.H item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.q(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public Object m(R6.X item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.w(item, stringBuilder);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public void n(R6.e descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.A(item, descriptor, builder);
    }

    public void o(R6.l constructorDescriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) constructorDescriptor, "constructorDescriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.B(item, constructorDescriptor, builder);
    }

    public void p(R6.y descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.C(item, descriptor, builder);
    }

    public void q(R6.H descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.D(item, (R6.m) descriptor, builder, true);
    }

    public void r(R6.L descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.E(item, descriptor, builder);
    }

    public void s(R6.Q descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.F(item, descriptor, builder);
    }

    public final void t(R6.U item, StringBuilder stringBuilder, String text) {
        t7.d item2 = this.a;
        t7.l item3 = item2.k0();
        int[] array = t7.d$a$a.a;
        int value = ((Enum) item3).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            t7.d item4 = this.a;
            t7.d.z(item4, item, stringBuilder);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text);
            stringBuilder2.append(" for ");
            String text2 = stringBuilder2.toString();
            stringBuilder.append(text2);
            t7.d item5 = this.a;
            R6.V item6 = item.z0();
            kotlin.jvm.internal.p.e((Object) item6, "getCorrespondingProperty(...)");
            t7.d.G(item5, item6, stringBuilder);
            return;
        }
        if (value2 == 2) {
            this.p((R6.y) item, stringBuilder);
            return;
        }
    }

    public void u(R6.V descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.G(item, descriptor, builder);
    }

    public void v(R6.W descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        this.t((R6.U) descriptor, builder, "getter");
    }

    public void w(R6.X descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        this.t((R6.U) descriptor, builder, "setter");
    }

    public void x(R6.Y descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        q7.f item = ((R6.J) descriptor).getName();
        builder.append((Object) item);
    }

    public void y(R6.f0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.H(item, descriptor, builder);
    }

    public void z(R6.g0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) builder, "builder");
        t7.d item = this.a;
        t7.d.I(item, descriptor, builder, true);
    }
}
