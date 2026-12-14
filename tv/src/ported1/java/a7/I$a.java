package a7;

/** SpecialGenericSignatures.kt */
public final class I$a {
    public I$a() {}

    public I$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final a7.I$a$a a(a7.I$a item, String text, String text2, String text3, String text4) {
        return item.m(text, text2, text3, text4);
    }

    public final q7.f b(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        java.util.Map map = this.f();
        Object object = map.get((Object) name);
        return (q7.f) object;
    }

    public final java.util.List c() {
        return a7.I.a();
    }

    public final java.util.Set d() {
        return a7.I.b();
    }

    public final java.util.Set e() {
        return a7.I.c();
    }

    public final java.util.Map f() {
        return a7.I.d();
    }

    public final java.util.List g() {
        return a7.I.e();
    }

    public final a7.I$a$a h() {
        return a7.I.f();
    }

    public final java.util.Map i() {
        return a7.I.g();
    }

    public final java.util.Map j() {
        return a7.I.h();
    }

    public final boolean k(q7.f item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        java.util.List list = this.g();
        return list.contains((Object) item);
    }

    public final a7.I$b l(String builtinSignature) {
        kotlin.jvm.internal.p.f((Object) builtinSignature, "builtinSignature");
        java.util.List list = this.c();
        boolean flag = list.contains((Object) builtinSignature);
        if (!flag) {
            java.util.Map map = this.i();
            Object object = n6.L.i(map, (Object) builtinSignature);
            a7.I$c item = (a7.I$c) object;
            a7.I$c item2 = a7.I$c.NULL;
            if (item != item2) {
                return a7.I$b.OBJECT_PARAMETER_NON_GENERIC;
            }
            a7.I$b item3 = a7.I$b.OBJECT_PARAMETER_GENERIC;
            return item3;
        }
        return a7.I$b.ONE_COLLECTION_PARAMETER;
    }

    public final a7.I$a$a m(String text, String text2, String text3, String text4) {
        q7.f item = q7.f.j(text2);
        kotlin.jvm.internal.p.e((Object) item, "identifier(...)");
        return new a7.I$a$a(text, item, text3, text4);
    }
}
