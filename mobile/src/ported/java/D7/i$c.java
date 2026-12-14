package D7;

/** RuntimeTypeMapper.kt */
public final class i$c extends D7.i {
    public final J7.V a;
    public final d8.n b;
    public final g8.a$d c;
    public final f8.c d;
    public final f8.g e;
    public final String f;

    public i$c(J7.V descriptor, d8.n proto, g8.a$d signature, f8.c nameResolver, f8.g typeTable) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) proto, "proto");
        kotlin.jvm.internal.p.g((Object) signature, "signature");
        kotlin.jvm.internal.p.g((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.g((Object) typeTable, "typeTable");
        this.a = descriptor;
        this.b = proto;
        this.c = signature;
        this.d = nameResolver;
        this.e = typeTable;
        boolean flag = signature.G();
        if (!flag) {
            h8.i item = h8.i.a;
            h8.d$a item2 = h8.i.d(item, proto, nameResolver, typeTable, false, 8, (Object) null);
            if (item2 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No field signature for property: ");
                stringBuilder.append((Object) descriptor);
                String text = stringBuilder.toString();
                D7.F item3 = new D7.F(text);
                throw item3;
            }
            String text2 = item2.d();
            String text3 = item2.e();
            StringBuilder stringBuilder2 = new StringBuilder();
            String text4 = S7.A.b(text2);
            stringBuilder2.append(text4);
            String text5 = this.c();
            stringBuilder2.append(text5);
            stringBuilder2.append("()");
            stringBuilder2.append(text3);
            String text6 = stringBuilder2.toString();
            this.f = text6;
            return;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        g8.a$c item4 = signature.B();
        int value = item4.x();
        String text7 = nameResolver.getString(value);
        stringBuilder3.append(text7);
        g8.a$c item5 = signature.B();
        int value2 = item5.w();
        String text8 = nameResolver.getString(value2);
        stringBuilder3.append(text8);
        String text9 = stringBuilder3.toString();
        this.f = text9;
    }

    public String a() {
        return this.f;
    }

    public final J7.V b() {
        return this.a;
    }

    public final String c() {
        J7.V item = this.a;
        J7.m item2 = ((J7.j0) item).b();
        kotlin.jvm.internal.p.f((Object) item2, "getContainingDeclaration(...)");
        J7.V item3 = this.a;
        J7.u item4 = ((J7.D) item3).getVisibility();
        J7.u item5 = J7.t.d;
        boolean flag = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
        if (!flag) {
            J7.V item6 = this.a;
            J7.u item7 = ((J7.D) item6).getVisibility();
            J7.u item8 = J7.t.a;
            boolean flag2 = kotlin.jvm.internal.p.b((Object) item7, (Object) item8);
            if (!flag2) {
                return "";
            }
            boolean flag3 = item2 instanceof J7.L;
            if (!flag3) {
                return "";
            }
            J7.V item9 = this.a;
            kotlin.jvm.internal.p.e((Object) item9, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            y8.j item10 = (y8.j) item9;
            y8.f item11 = item10.X();
            boolean flag4 = item11 instanceof b8.n;
            if (!flag4) {
                return "";
            }
            b8.n item12 = (b8.n) item11;
            r8.d item13 = item12.f();
            if (item13 == null) {
                return "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((char) 36);
            i8.f item14 = item12.h();
            String text = item14.d();
            stringBuilder.append(text);
            return stringBuilder.toString();
        }
        boolean flag5 = item2 instanceof y8.d;
        if (!flag5) {
            J7.V item15 = this.a;
            J7.u item16 = ((J7.D) item15).getVisibility();
            J7.u item17 = J7.t.a;
            boolean flag6 = kotlin.jvm.internal.p.b((Object) item16, (Object) item17);
            if (!flag6) {
                return "";
            }
            boolean flag7 = item2 instanceof J7.L;
            if (!flag7) {
                return "";
            }
            J7.V item18 = this.a;
            kotlin.jvm.internal.p.e((Object) item18, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            y8.j item19 = (y8.j) item18;
            y8.f item20 = item19.X();
            boolean flag8 = item20 instanceof b8.n;
            if (!flag8) {
                return "";
            }
            b8.n item21 = (b8.n) item20;
            r8.d item22 = item21.f();
            if (item22 == null) {
                return "";
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((char) 36);
            i8.f item23 = item21.h();
            String text2 = item23.d();
            stringBuilder2.append(text2);
            return stringBuilder2.toString();
        }
        y8.d item24 = (y8.d) item2;
        d8.c item25 = item24.X0();
        k8.i$f item26 = g8.a.i;
        kotlin.jvm.internal.p.f((Object) item26, "classModuleName");
        Object object = f8.e.a((k8.i$d) item25, item26);
        Integer integer = (Integer) object;
        if (integer == null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append((char) 36);
            String text3 = i8.g.b("main");
            stringBuilder3.append(text3);
            return stringBuilder3.toString();
        }
        f8.c item27 = this.d;
        int value = ((Number) integer).intValue();
        String text4 = item27.getString(value);
        if (text4 != null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append((char) 36);
            String text5 = i8.g.b(text4);
            stringBuilder4.append(text5);
            return stringBuilder4.toString();
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append((char) 36);
        String text6 = i8.g.b("main");
        stringBuilder5.append(text6);
        return stringBuilder5.toString();
    }

    public final f8.c d() {
        return this.d;
    }

    public final d8.n e() {
        return this.b;
    }

    public final g8.a$d f() {
        return this.c;
    }

    public final f8.g g() {
        return this.e;
    }
}
