package L6;

/** ReflectionObjectRenderer.kt */
public final class J {
    public static final L6.J a;
    public static final t7.c b;

    static {
        L6.J item = new L6.J();
        a = item;
        t7.c item2 = t7.c.g;
        b = item2;
    }

    public J() {}

    public final void a(StringBuilder stringBuilder, R6.Y item) {
        if (item == null) {
            return;
        }
        I7.G item2 = ((R6.j0) item).getType();
        kotlin.jvm.internal.p.e((Object) item2, "getType(...)");
        String text = this.h(item2);
        stringBuilder.append(text);
        stringBuilder.append(".");
    }

    public final void b(StringBuilder stringBuilder, R6.a item) {
        R6.Y item2 = L6.N.k(item);
        R6.Y item3 = item.h0();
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

    public final String c(R6.a item) {
        boolean flag = item instanceof R6.V;
        if (!flag) {
            boolean flag2 = item instanceof R6.y;
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Illegal callable: ");
                stringBuilder.append((Object) item);
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text2);
                throw illegalStateException;
            }
            R6.y item2 = (R6.y) item;
            return this.d(item2);
        }
        R6.V item3 = (R6.V) item;
        String text3 = this.g(item3);
        return text3;
    }

    public final String d(R6.y descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fun ");
        L6.J item = L6.J.a;
        item.b(stringBuilder, (R6.a) descriptor);
        t7.c item2 = L6.J.b;
        q7.f item3 = ((R6.J) descriptor).getName();
        kotlin.jvm.internal.p.e((Object) item3, "getName(...)");
        String text = item2.v(item3, true);
        stringBuilder.append(text);
        java.util.List list = ((R6.a) descriptor).i();
        kotlin.jvm.internal.p.e((Object) list, "getValueParameters(...)");
        L6.J$b item4 = L6.J$b.e;
        n6.q.t0((Iterable) list, (Appendable) stringBuilder, (CharSequence) ", ", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item4, 48, (Object) null);
        stringBuilder.append(": ");
        I7.G item5 = ((R6.a) descriptor).getReturnType();
        kotlin.jvm.internal.p.c((Object) item5);
        String text2 = item.h(item5);
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text3, "toString(...)");
        return text3;
    }

    public final String e(R6.y invoke) {
        kotlin.jvm.internal.p.f((Object) invoke, "invoke");
        StringBuilder stringBuilder = new StringBuilder();
        L6.J item = L6.J.a;
        item.b(stringBuilder, (R6.a) invoke);
        java.util.List list = ((R6.a) invoke).i();
        kotlin.jvm.internal.p.e((Object) list, "getValueParameters(...)");
        L6.J$c item2 = L6.J$c.e;
        n6.q.t0((Iterable) list, (Appendable) stringBuilder, (CharSequence) ", ", (CharSequence) "(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item2, 48, (Object) null);
        stringBuilder.append(" -> ");
        I7.G item3 = ((R6.a) invoke).getReturnType();
        kotlin.jvm.internal.p.c((Object) item3);
        String text = item.h(item3);
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text2, "toString(...)");
        return text2;
    }

    public final String f(L6.u parameter) {
        kotlin.jvm.internal.p.f((Object) parameter, "parameter");
        StringBuilder stringBuilder = new StringBuilder();
        I6.j$a item = parameter.j();
        int[] array = L6.J$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            stringBuilder.append("extension receiver parameter");
            stringBuilder.append(" of ");
            L6.J item2 = L6.J.a;
            L6.j item3 = parameter.t();
            R6.b item4 = item3.F();
            String text = item2.c((R6.a) item4);
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text2, "toString(...)");
            return text2;
        }
        if (value2 == 2) {
            stringBuilder.append("instance parameter");
            stringBuilder.append(" of ");
            L6.J item5 = L6.J.a;
            L6.j item6 = parameter.t();
            R6.b item7 = item6.F();
            String text3 = item5.c((R6.a) item7);
            stringBuilder.append(text3);
            String text4 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text4, "toString(...)");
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
            L6.J item8 = L6.J.a;
            L6.j item9 = parameter.t();
            R6.b item10 = item9.F();
            String text7 = item8.c((R6.a) item10);
            stringBuilder.append(text7);
            String text8 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text8, "toString(...)");
            return text8;
        }
        stringBuilder.append(" of ");
        L6.J item11 = L6.J.a;
        L6.j item12 = parameter.t();
        R6.b item13 = item12.F();
        String text9 = item11.c((R6.a) item13);
        stringBuilder.append(text9);
        String text10 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text10, "toString(...)");
        return text10;
    }

    public final String g(R6.V descriptor) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        StringBuilder stringBuilder = new StringBuilder();
        boolean flag = ((R6.l0) descriptor).f0();
        if (!flag) {
            stringBuilder.append("val ");
            L6.J item = L6.J.a;
            item.b(stringBuilder, (R6.a) descriptor);
            t7.c item2 = L6.J.b;
            q7.f item3 = ((R6.J) descriptor).getName();
            kotlin.jvm.internal.p.e((Object) item3, "getName(...)");
            String text = item2.v(item3, true);
            stringBuilder.append(text);
            stringBuilder.append(": ");
            I7.G item4 = ((R6.j0) descriptor).getType();
            kotlin.jvm.internal.p.e((Object) item4, "getType(...)");
            String text2 = item.h(item4);
            stringBuilder.append(text2);
            String text3 = stringBuilder.toString();
            kotlin.jvm.internal.p.e((Object) text3, "toString(...)");
            return text3;
        }
        stringBuilder.append("var ");
        L6.J item5 = L6.J.a;
        item5.b(stringBuilder, (R6.a) descriptor);
        t7.c item6 = L6.J.b;
        q7.f item7 = ((R6.J) descriptor).getName();
        kotlin.jvm.internal.p.e((Object) item7, "getName(...)");
        String text4 = item6.v(item7, true);
        stringBuilder.append(text4);
        stringBuilder.append(": ");
        I7.G item8 = ((R6.j0) descriptor).getType();
        kotlin.jvm.internal.p.e((Object) item8, "getType(...)");
        String text5 = item5.h(item8);
        stringBuilder.append(text5);
        String text6 = stringBuilder.toString();
        kotlin.jvm.internal.p.e((Object) text6, "toString(...)");
        return text6;
    }

    public final String h(I7.G type) {
        kotlin.jvm.internal.p.f((Object) type, "type");
        t7.c item = L6.J.b;
        return item.w(type);
    }
}
