package f8;

/** VersionRequirement.kt */
public final class h$a {
    public h$a() {}

    public h$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final f8.h a(d8.w table) {
        kotlin.jvm.internal.p.g((Object) table, "table");
        int value = table.v();
        if (value != 0) {
            java.util.List list = table.w();
            kotlin.jvm.internal.p.f((Object) list, "getRequirementList(...)");
            f8.h item = new f8.h(list, (kotlin.jvm.internal.h) null);
            return item;
        }
        f8.h item2 = this.b();
        return item2;
    }

    public final f8.h b() {
        return f8.h.a();
    }
}
