package o1;

/** DnsFilterWithMeta.kt */
public final class b {
    public final p1.a a;
    public final o1.a b;

    public b(p1.a filter, o1.a meta) {
        kotlin.jvm.internal.p.g((Object) filter, "filter");
        kotlin.jvm.internal.p.g((Object) meta, "meta");
        this.a = filter;
        this.b = meta;
    }

    public final p1.a a() {
        return this.a;
    }

    public final int b() {
        p1.a item = this.a;
        return item.e();
    }

    public final o1.a c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o1.b;
            if (flag) {
                o1.b item = (o1.b) object;
                p1.a item2 = this.a;
                p1.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o1.a item4 = this.b;
                    o1.a item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        p1.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o1.a item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        p1.a item = this.a;
        int value = item.e();
        o1.a item2 = this.b;
        boolean flag = item2.a();
        p1.a item3 = this.a;
        String text = item3.h();
        p1.a item4 = this.a;
        String text2 = item4.m();
        p1.a item5 = this.a;
        com.adguard.android.model.filter.FilterGroup filterGroup = item5.c();
        p1.a item6 = this.a;
        String text3 = item6.k();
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
