package L6;

/** RuntimeTypeMapper.kt */
public final class i$c extends L6.i {
    public final R6.V a;
    public final l7.n b;
    public final o7.a$d c;
    public final n7.c d;
    public final n7.g e;
    public final String f;

    public i$c(R6.V descriptor, l7.n proto, o7.a$d signature, n7.c nameResolver, n7.g typeTable) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) proto, "proto");
        kotlin.jvm.internal.p.f((Object) signature, "signature");
        kotlin.jvm.internal.p.f((Object) nameResolver, "nameResolver");
        kotlin.jvm.internal.p.f((Object) typeTable, "typeTable");
        this.a = descriptor;
        this.b = proto;
        this.c = signature;
        this.d = nameResolver;
        this.e = typeTable;
        boolean flag = signature.G();
        if (!flag) {
            p7.i item = p7.i.a;
            p7.d$a item2 = p7.i.d(item, proto, nameResolver, typeTable, false, 8, (Object) null);
            if (item2 == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No field signature for property: ");
                stringBuilder.append((Object) descriptor);
                String text = stringBuilder.toString();
                L6.F item3 = new L6.F(text);
                throw item3;
            }
            String text2 = item2.d();
            String text3 = item2.e();
            StringBuilder stringBuilder2 = new StringBuilder();
            String text4 = a7.A.b(text2);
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
        o7.a$c item4 = signature.B();
        int value = item4.x();
        String text7 = nameResolver.getString(value);
        stringBuilder3.append(text7);
        o7.a$c item5 = signature.B();
        int value2 = item5.w();
        String text8 = nameResolver.getString(value2);
        stringBuilder3.append(text8);
        String text9 = stringBuilder3.toString();
        this.f = text9;
    }

    public String a() {
        return this.f;
    }

    public final R6.V b() {
        return this.a;
    }

    public final String c() {
        R6.V item = this.a;
        R6.m item2 = ((R6.j0) item).b();
        kotlin.jvm.internal.p.e((Object) item2, "getContainingDeclaration(...)");
        R6.V item3 = this.a;
        R6.u item4 = ((R6.D) item3).getVisibility();
        R6.u item5 = R6.t.d;
        boolean flag = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
        if (!flag) {
            R6.V item6 = this.a;
            R6.u item7 = ((R6.D) item6).getVisibility();
            R6.u item8 = R6.t.a;
            boolean flag2 = kotlin.jvm.internal.p.a((Object) item7, (Object) item8);
            if (!flag2) {
                return "";
            }
            boolean flag3 = item2 instanceof R6.L;
            if (!flag3) {
                return "";
            }
            R6.V item9 = this.a;
            kotlin.jvm.internal.p.d((Object) item9, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            G7.j item10 = (G7.j) item9;
            G7.f item11 = item10.Z();
            boolean flag4 = item11 instanceof j7.n;
            if (!flag4) {
                return "";
            }
            j7.n item12 = (j7.n) item11;
            z7.d item13 = item12.f();
            if (item13 == null) {
                return "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((char) 36);
            q7.f item14 = item12.h();
            String text = item14.e();
            stringBuilder.append(text);
            return stringBuilder.toString();
        }
        boolean flag5 = item2 instanceof G7.d;
        if (!flag5) {
            R6.V item15 = this.a;
            R6.u item16 = ((R6.D) item15).getVisibility();
            R6.u item17 = R6.t.a;
            boolean flag6 = kotlin.jvm.internal.p.a((Object) item16, (Object) item17);
            if (!flag6) {
                return "";
            }
            boolean flag7 = item2 instanceof R6.L;
            if (!flag7) {
                return "";
            }
            R6.V item18 = this.a;
            kotlin.jvm.internal.p.d((Object) item18, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
            G7.j item19 = (G7.j) item18;
            G7.f item20 = item19.Z();
            boolean flag8 = item20 instanceof j7.n;
            if (!flag8) {
                return "";
            }
            j7.n item21 = (j7.n) item20;
            z7.d item22 = item21.f();
            if (item22 == null) {
                return "";
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((char) 36);
            q7.f item23 = item21.h();
            String text2 = item23.e();
            stringBuilder2.append(text2);
            return stringBuilder2.toString();
        }
        G7.d item24 = (G7.d) item2;
        l7.c item25 = item24.X0();
        s7.i$f item26 = o7.a.i;
        kotlin.jvm.internal.p.e((Object) item26, "classModuleName");
        Object object = n7.e.a((s7.i$d) item25, item26);
        Integer integer = (Integer) object;
        if (integer == null) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append((char) 36);
            String text3 = q7.g.b("main");
            stringBuilder3.append(text3);
            return stringBuilder3.toString();
        }
        n7.c item27 = this.d;
        int value = ((Number) integer).intValue();
        String text4 = item27.getString(value);
        if (text4 != null) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append((char) 36);
            String text5 = q7.g.b(text4);
            stringBuilder4.append(text5);
            return stringBuilder4.toString();
        }
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append((char) 36);
        String text6 = q7.g.b("main");
        stringBuilder5.append(text6);
        return stringBuilder5.toString();
    }

    public final n7.c d() {
        return this.d;
    }

    public final l7.n e() {
        return this.b;
    }

    public final o7.a$d f() {
        return this.c;
    }

    public final n7.g g() {
        return this.e;
    }
}
