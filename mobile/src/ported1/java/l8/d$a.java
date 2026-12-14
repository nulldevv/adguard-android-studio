package l8;

/** DescriptorRendererImpl.kt */
public final class d$a implements J7.o {
    public final l8.d a;

    public d$a(l8.d item) {
        this.a = item;
    }

    public void A(J7.k0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.J(item, descriptor, true, builder, true);
    }

    public Object a(J7.e item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.n(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object b(J7.H item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.q(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object c(J7.l item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.o(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object d(J7.g0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.z(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object e(J7.f0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.y(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object f(J7.Y item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.x(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object g(J7.Q item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.s(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object h(J7.V item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.u(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object i(J7.L item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.r(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object j(J7.k0 item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.A(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object k(J7.X item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.w(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object l(J7.y item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.p(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object m(J7.W item, Object object) {
        StringBuilder stringBuilder = (StringBuilder) object;
        this.v(item, stringBuilder);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public void n(J7.e descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.A(item, descriptor, builder);
    }

    public void o(J7.l constructorDescriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) constructorDescriptor, "constructorDescriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.B(item, constructorDescriptor, builder);
    }

    public void p(J7.y descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.C(item, descriptor, builder);
    }

    public void q(J7.H descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.D(item, (J7.m) descriptor, builder, true);
    }

    public void r(J7.L descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.E(item, descriptor, builder);
    }

    public void s(J7.Q descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.F(item, descriptor, builder);
    }

    public final void t(J7.U item, StringBuilder stringBuilder, String text) {
        l8.d item2 = this.a;
        l8.l item3 = item2.k0();
        int[] array = l8.d$a$a.a;
        int value = ((Enum) item3).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            l8.d item4 = this.a;
            l8.d.z(item4, item, stringBuilder);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text);
            stringBuilder2.append(" for ");
            String text2 = stringBuilder2.toString();
            stringBuilder.append(text2);
            l8.d item5 = this.a;
            J7.V item6 = item.v0();
            kotlin.jvm.internal.p.f((Object) item6, "getCorrespondingProperty(...)");
            l8.d.G(item5, item6, stringBuilder);
            return;
        }
        if (value2 == 2) {
            this.p((J7.y) item, stringBuilder);
            return;
        }
    }

    public void u(J7.V descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.G(item, descriptor, builder);
    }

    public void v(J7.W descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        this.t((J7.U) descriptor, builder, "getter");
    }

    public void w(J7.X descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        this.t((J7.U) descriptor, builder, "setter");
    }

    public void x(J7.Y descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        i8.f item = ((J7.J) descriptor).getName();
        builder.append((Object) item);
    }

    public void y(J7.f0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.H(item, descriptor, builder);
    }

    public void z(J7.g0 descriptor, StringBuilder builder) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) builder, "builder");
        l8.d item = this.a;
        l8.d.I(item, descriptor, builder, true);
    }
}
