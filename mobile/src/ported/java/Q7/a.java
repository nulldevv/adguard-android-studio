package Q7;

/** utils.kt */
public final class a {
    private a() {}

    public static final void a(R7.c item, R7.b from, J7.e scopeOwner, i8.f name) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) scopeOwner, "scopeOwner");
        kotlin.jvm.internal.p.g((Object) name, "name");
        R7.c$a item2 = R7.c$a.a;
        if (item != item2) {
            from.getLocation();
            return;
        }
    }

    public static final void b(R7.c item, R7.b from, J7.L scopeOwner, i8.f name) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) scopeOwner, "scopeOwner");
        kotlin.jvm.internal.p.g((Object) name, "name");
        i8.c item2 = scopeOwner.d();
        String text = item2.b();
        kotlin.jvm.internal.p.f((Object) text, "asString(...)");
        String text2 = name.d();
        kotlin.jvm.internal.p.f((Object) text2, "asString(...)");
        Q7.a.c(item, from, text, text2);
    }

    public static final void c(R7.c item, R7.b from, String packageFqName, String name) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) packageFqName, "packageFqName");
        kotlin.jvm.internal.p.g((Object) name, "name");
        R7.c$a item2 = R7.c$a.a;
        if (item != item2) {
            from.getLocation();
            return;
        }
    }
}
