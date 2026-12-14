package n7;

/** VersionRequirement.kt */
public final class h$a {
    public h$a() {}

    public h$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final n7.h a(l7.w table) {
        kotlin.jvm.internal.p.f((Object) table, "table");
        int value = table.v();
        if (value != 0) {
            java.util.List list = table.w();
            kotlin.jvm.internal.p.e((Object) list, "getRequirementList(...)");
            n7.h item = new n7.h(list, (kotlin.jvm.internal.h) null);
            return item;
        }
        n7.h item2 = this.b();
        return item2;
    }

    public final n7.h b() {
        return n7.h.a();
    }
}
