package S7;

/** SpecialGenericSignatures.kt */
public final class I$a {
    public I$a() {}

    public I$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final S7.I$a$a a(S7.I$a item, String text, String text2, String text3, String text4) {
        return item.m(text, text2, text3, text4);
    }

    public final i8.f b(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        java.util.Map map = this.f();
        Object object = map.get((Object) name);
        return (i8.f) object;
    }

    public final java.util.List c() {
        return S7.I.a();
    }

    public final java.util.Set d() {
        return S7.I.b();
    }

    public final java.util.Set e() {
        return S7.I.c();
    }

    public final java.util.Map f() {
        return S7.I.d();
    }

    public final java.util.List g() {
        return S7.I.e();
    }

    public final S7.I$a$a h() {
        return S7.I.f();
    }

    public final java.util.Map i() {
        return S7.I.g();
    }

    public final java.util.Map j() {
        return S7.I.h();
    }

    public final boolean k(i8.f item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        java.util.List list = this.g();
        return list.contains((Object) item);
    }

    public final S7.I$b l(String builtinSignature) {
        kotlin.jvm.internal.p.g((Object) builtinSignature, "builtinSignature");
        java.util.List list = this.c();
        boolean flag = list.contains((Object) builtinSignature);
        if (!flag) {
            java.util.Map map = this.i();
            Object object = f7.L.i(map, (Object) builtinSignature);
            S7.I$c item = (S7.I$c) object;
            S7.I$c item2 = S7.I$c.NULL;
            if (item != item2) {
                return S7.I$b.OBJECT_PARAMETER_NON_GENERIC;
            }
            S7.I$b item3 = S7.I$b.OBJECT_PARAMETER_GENERIC;
            return item3;
        }
        return S7.I$b.ONE_COLLECTION_PARAMETER;
    }

    public final S7.I$a$a m(String text, String text2, String text3, String text4) {
        i8.f item = i8.f.j(text2);
        kotlin.jvm.internal.p.f((Object) item, "identifier(...)");
        return new S7.I$a$a(text, item, text3, text4);
    }
}
