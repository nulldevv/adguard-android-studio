package q0;

/** LogDataManager.kt */
public final class a$d {
    public a$d() {}

    public a$d(kotlin.jvm.internal.h item) {
        this();
    }

    public static final java.util.regex.Pattern a(q0.a$d item) {
        return item.f();
    }

    public final l4.e b(l4.c fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "dump");
    }

    public final l4.e c(l4.c fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "har");
    }

    public final l4.e d(l4.c item, String text) {
        l4.e item2 = item.d();
        if (item2 == null) {
            return null;
        }
        l4.e item3 = item2.b(text);
        if (item3 != null) {
            boolean flag = item.o(item3);
            if (flag) {
                boolean flag2 = item.o(item3);
                if (!flag2) {
                    return null;
                }
                return item3;
            }
            item.f(item3);
            boolean flag3 = item.o(item3);
            if (!flag3) {
                return null;
            }
            return item3;
        }
        return null;
    }

    public final l4.e e(l4.c fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "pcap");
    }

    public final java.util.regex.Pattern f() {
        e7.g item = q0.a.f();
        Object object = item.getValue();
        return (java.util.regex.Pattern) object;
    }

    public final l4.e g(q4.a fsAdapter) {
        kotlin.jvm.internal.p.g((Object) fsAdapter, "fsAdapter");
        l4.e item = ((l4.c) fsAdapter).s();
        l4.e item2 = item.b("shared_prefs");
        boolean flag = ((l4.c) fsAdapter).o(item2);
        if (!flag) {
            return null;
        }
        return item2;
    }
}
