package z2;

/** PrivateDnsConflict.kt */
public final class c$a {
    private c$a() {}

    public static boolean a(z2.c item, z2.c other) {
        kotlin.jvm.internal.p.f((Object) other, "other");
        boolean flag = item instanceof z2.c$c;
        if (!flag) {
            return kotlin.jvm.internal.p.a((Object) item, (Object) other);
        }
        boolean flag2 = other instanceof z2.c$c;
        if (!flag2) {
            return kotlin.jvm.internal.p.a((Object) item, (Object) other);
        }
        return true;
    }
}
