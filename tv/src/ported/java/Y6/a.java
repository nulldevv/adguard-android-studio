package Y6;

/** utils.kt */
public final class a {
    private a() {}

    public static final void a(Z6.c item, Z6.b from, R6.e scopeOwner, q7.f name) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) scopeOwner, "scopeOwner");
        kotlin.jvm.internal.p.f((Object) name, "name");
        Z6.c$a item2 = Z6.c$a.a;
        if (item != item2) {
            from.getLocation();
            return;
        }
    }

    public static final void b(Z6.c item, Z6.b from, R6.L scopeOwner, q7.f name) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) scopeOwner, "scopeOwner");
        kotlin.jvm.internal.p.f((Object) name, "name");
        q7.c item2 = scopeOwner.d();
        String text = item2.b();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        String text2 = name.e();
        kotlin.jvm.internal.p.e((Object) text2, "asString(...)");
        Y6.a.c(item, from, text, text2);
    }

    public static final void c(Z6.c item, Z6.b from, String packageFqName, String name) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) from, "from");
        kotlin.jvm.internal.p.f((Object) packageFqName, "packageFqName");
        kotlin.jvm.internal.p.f((Object) name, "name");
        Z6.c$a item2 = Z6.c$a.a;
        if (item != item2) {
            from.getLocation();
            return;
        }
    }
}
