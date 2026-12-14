package g1;

/** DnsFilterWithMeta.kt */
public final class b {
    public final h1.a a;
    public final g1.a b;

    public b(h1.a filter, g1.a meta) {
        kotlin.jvm.internal.p.f((Object) filter, "filter");
        kotlin.jvm.internal.p.f((Object) meta, "meta");
        this.a = filter;
        this.b = meta;
    }

    public final h1.a a() {
        return this.a;
    }

    public final int b() {
        h1.a item = this.a;
        return item.e();
    }

    public final g1.a c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof g1.b;
            if (flag) {
                g1.b item = (g1.b) object;
                h1.a item2 = this.a;
                h1.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    g1.a item4 = this.b;
                    g1.a item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        h1.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        g1.a item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        h1.a item = this.a;
        int value = item.e();
        g1.a item2 = this.b;
        boolean flag = item2.a();
        h1.a item3 = this.a;
        String text = item3.g();
        h1.a item4 = this.a;
        String text2 = item4.l();
        h1.a item5 = this.a;
        com.adguard.android.model.filter.FilterGroup filterGroup = item5.c();
        h1.a item6 = this.a;
        String text3 = item6.j();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[id=");
        stringBuilder.append(value);
        stringBuilder.append(" enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(" name=\'");
        stringBuilder.append(text);
        stringBuilder.append("\' version=\'");
        stringBuilder.append(text2);
        stringBuilder.append("\' group=");
        stringBuilder.append((Object) filterGroup);
        stringBuilder.append(" subscriptionUrl=\'");
        stringBuilder.append(text3);
        stringBuilder.append("\']");
        return stringBuilder.toString();
    }
}
