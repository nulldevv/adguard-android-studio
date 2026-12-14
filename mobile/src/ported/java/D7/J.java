package D7;

/** ReflectionObjectRenderer.kt */
public final class J {
    public static final D7.J a;
    public static final l8.c b;

    static {
        D7.J item = new D7.J();
        a = item;
        l8.c item2 = l8.c.g;
        b = item2;
    }

    public J() {}

    public final void a(StringBuilder stringBuilder, J7.Y item) {
        if (item == null) {
            return;
        }
        A8.G item2 = ((J7.j0) item).getType();
        kotlin.jvm.internal.p.f((Object) item2, "getType(...)");
        String text = this.h(item2);
        stringBuilder.append(text);
        stringBuilder.append(".");
    }

    public final void b(StringBuilder stringBuilder, J7.a item) {
        J7.Y item2 = D7.N.k(item);
        J7.Y item3 = item.e0();
        this.a(stringBuilder, item2);
        if (item2 == null) {
            if (0 == 0) {
                this.a(stringBuilder, item3);
                if (0 == 0) {
                    return;
                }
                stringBuilder.append(")");
                return;
            }
            stringBuilder.append("(");
            this.a(stringBuilder, item3);
            if (0 == 0) {
                return;
            }
            stringBuilder.append(")");
            return;
        }
        if (item3 == null) {
            if (0 == 0) {
                this.a(stringBuilder, item3);
                if (0 == 0) {
                    return;
                }
                stringBuilder.append(")");
                return;
            }
            stringBuilder.append("(");
            this.a(stringBuilder, item3);
            if (0 == 0) {
                return;
            }
            stringBuilder.append(")");
            return;
        }
        if (1 == 0) {
            this.a(stringBuilder, item3);
            if (1 == 0) {
                return;
            }
            stringBuilder.append(")");
            return;
        }
        stringBuilder.append("(");
        this.a(stringBuilder, item3);
        if (1 == 0) {
            return;
        }
        stringBuilder.append(")");
    }

    public final String c(J7.a item) {
        boolean flag = item instanceof J7.V;
        if (!flag) {
            boolean flag2 = item instanceof J7.y;
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Illegal callable: ");
                stringBuilder.append((Object) item);
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text2);
                throw illegalStateException;
            }
            J7.y item2 = (J7.y) item;
            return this.d(item2);
        }
        J7.V item3 = (J7.V) item;
        String text3 = this.g(item3);
        return text3;
    }

    public final String d(J7.y descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fun ");
        D7.J item = D7.J.a;
        item.b(stringBuilder, (J7.a) descriptor);
        l8.c item2 = D7.J.b;
        i8.f item3 = ((J7.J) descriptor).getName();
        kotlin.jvm.internal.p.f((Object) item3, "getName(...)");
        String text = item2.v(item3, true);
        stringBuilder.append(text);
        java.util.List list = ((J7.a) descriptor).i();
        kotlin.jvm.internal.p.f((Object) list, "getValueParameters(...)");
        D7.J$b item4 = D7.J$b.e;
        f7.q.s0((Iterable) list, (Appendable) stringBuilder, (CharSequence) ", ", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item4, 48, (Object) null);
        stringBuilder.append(": ");
        A8.G item5 = ((J7.a) descriptor).getReturnType();
        kotlin.jvm.internal.p.d((Object) item5);
        String text2 = item.h(item5);
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text3, "toString(...)");
        return text3;
    }

    public final String e(J7.y invoke) {
        kotlin.jvm.internal.p.g((Object) invoke, "invoke");
        StringBuilder stringBuilder = new StringBuilder();
        D7.J item = D7.J.a;
        item.b(stringBuilder, (J7.a) invoke);
        java.util.List list = ((J7.a) invoke).i();
        kotlin.jvm.internal.p.f((Object) list, "getValueParameters(...)");
        D7.J$c item2 = D7.J$c.e;
        f7.q.s0((Iterable) list, (Appendable) stringBuilder, (CharSequence) ", ", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item2, 48, (Object) null);
        stringBuilder.append(" -> ");
        A8.G item3 = ((J7.a) invoke).getReturnType();
        kotlin.jvm.internal.p.d((Object) item3);
        String text = item.h(item3);
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text2, "toString(...)");
        return text2;
    }

    public final String f(D7.u parameter) {
        kotlin.jvm.internal.p.g((Object) parameter, "parameter");
        StringBuilder stringBuilder = new StringBuilder();
        A7.j$a item = parameter.j();
        int[] array = D7.J$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            stringBuilder.append("extension receiver parameter");
            stringBuilder.append(" of ");
            D7.J item2 = D7.J.a;
            D7.j item3 = parameter.s();
            J7.b item4 = item3.F();
            String text = item2.c((J7.a) item4);
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text2, "toString(...)");
            return text2;
        }
        if (value2 == 2) {
            stringBuilder.append("instance parameter");
            stringBuilder.append(" of ");
            D7.J item5 = D7.J.a;
            D7.j item6 = parameter.s();
            J7.b item7 = item6.F();
            String text3 = item5.c((J7.a) item7);
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text4, "toString(...)");
            return text4;
        }
        if (value2 == 3) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("parameter #");
            int value3 = parameter.f();
            stringBuilder2.append(value3);
            stringBuilder2.append((char) 32);
            String text5 = parameter.getName();
            stringBuilder2.append(text5);
            String text6 = stringBuilder2.toString();
            stringBuilder.append(text6);
            stringBuilder.append(" of ");
            D7.J item8 = D7.J.a;
            D7.j item9 = parameter.s();
            J7.b item10 = item9.F();
            String text7 = item8.c((J7.a) item10);
            stringBuilder.append(text7);
            String text8 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text8, "toString(...)");
            return text8;
        }
        stringBuilder.append(" of ");
        D7.J item11 = D7.J.a;
        D7.j item12 = parameter.s();
        J7.b item13 = item12.F();
        String text9 = item11.c((J7.a) item13);
        stringBuilder.append(text9);
        String text10 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text10, "toString(...)");
        return text10;
    }

    public final String g(J7.V descriptor) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        boolean flag = ((J7.l0) descriptor).c0();
        if (!flag) {
            stringBuilder.append("val ");
            D7.J item = D7.J.a;
            item.b(stringBuilder, (J7.a) descriptor);
            l8.c item2 = D7.J.b;
            i8.f item3 = ((J7.J) descriptor).getName();
            kotlin.jvm.internal.p.f((Object) item3, "getName(...)");
            String text = item2.v(item3, true);
            stringBuilder.append(text);
            stringBuilder.append(": ");
            A8.G item4 = ((J7.j0) descriptor).getType();
            kotlin.jvm.internal.p.f((Object) item4, "getType(...)");
            String text2 = item.h(item4);
            stringBuilder.append(text2);
            String text3 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text3, "toString(...)");
            return text3;
        }
        stringBuilder.append("var ");
        D7.J item5 = D7.J.a;
        item5.b(stringBuilder, (J7.a) descriptor);
        l8.c item6 = D7.J.b;
        i8.f item7 = ((J7.J) descriptor).getName();
        kotlin.jvm.internal.p.f((Object) item7, "getName(...)");
        String text4 = item6.v(item7, true);
        stringBuilder.append(text4);
        stringBuilder.append(": ");
        A8.G item8 = ((J7.j0) descriptor).getType();
        kotlin.jvm.internal.p.f((Object) item8, "getType(...)");
        String text5 = item5.h(item8);
        stringBuilder.append(text5);
        String text6 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text6, "toString(...)");
        return text6;
    }

    public final String h(A8.G type) {
        kotlin.jvm.internal.p.g((Object) type, "type");
        l8.c item = D7.J.b;
        return item.w(type);
    }
}
