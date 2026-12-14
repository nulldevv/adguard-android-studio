package l0;

/** LogDataManager.kt */
public final class a$d {
    public a$d() {}

    public a$d(kotlin.jvm.internal.h item) {
        this();
    }

    public static final java.util.regex.Pattern a(l0.a$d item) {
        return item.f();
    }

    public final o3.c b(o3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "dump");
    }

    public final o3.c c(o3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "har");
    }

    public final o3.c d(o3.a item, String text) {
        o3.c item2 = item.e();
        if (item2 == null) {
            return null;
        }
        o3.c item3 = item2.b(text);
        if (item3 != null) {
            boolean flag = item.r(item3);
            if (flag) {
                boolean flag2 = item.r(item3);
                if (!flag2) {
                    return null;
                }
                return item3;
            }
            item.n(item3);
            boolean flag3 = item.r(item3);
            if (!flag3) {
                return null;
            }
            return item3;
        }
        return null;
    }

    public final o3.c e(o3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        return this.d(fsAdapter, "pcap");
    }

    public final java.util.regex.Pattern f() {
        m6.g item = l0.a.b();
        Object object = item.getValue();
        return (java.util.regex.Pattern) object;
    }

    public final o3.c g(t3.a fsAdapter) {
        kotlin.jvm.internal.p.f((Object) fsAdapter, "fsAdapter");
        o3.c item = ((o3.a) fsAdapter).q();
        o3.c item2 = item.b("shared_prefs");
        boolean flag = ((o3.a) fsAdapter).r(item2);
        if (!flag) {
            return null;
        }
        return item2;
    }
}
