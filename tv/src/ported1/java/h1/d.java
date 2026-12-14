package h1;

/** FilterWithMeta.kt */
public class d {
    public final h1.a a;
    public final h1.b b;

    public d(h1.a filter, h1.b meta) {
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

    public final h1.b c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            Class type = this.getClass();
            if (object == null) {
                boolean flag = kotlin.jvm.internal.p.a((Object) type, (Object) null);
                if (flag) {
                    kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type com.adguard.android.model.filter.FilterWithMeta");
                    h1.d item = (h1.d) object;
                    int value = this.b();
                    int value2 = item.b();
                    if (value == value2) {
                        h1.a item2 = this.a;
                        h1.a item3 = item.a;
                        boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                        if (flag2) {
                            h1.b item4 = this.b;
                            h1.b item5 = item.b;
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
                return false;
            }
            Class type2 = object.getClass();
            boolean flag4 = kotlin.jvm.internal.p.a((Object) type, (Object) type2);
            if (flag4) {
                kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type com.adguard.android.model.filter.FilterWithMeta");
                h1.d item6 = (h1.d) object;
                int value3 = this.b();
                int value4 = item6.b();
                if (value3 == value4) {
                    h1.a item7 = this.a;
                    h1.a item8 = item6.a;
                    boolean flag5 = kotlin.jvm.internal.p.a((Object) item7, (Object) item8);
                    if (flag5) {
                        h1.b item9 = this.b;
                        h1.b item10 = item6.b;
                        boolean flag6 = kotlin.jvm.internal.p.a((Object) item9, (Object) item10);
                        if (flag6) {
                            return true;
                        }
                        return false;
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
        int value = this.b();
        int value2 = (value * 31);
        h1.a item = this.a;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        h1.b item2 = this.b;
        int value6 = item2.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        h1.a item = this.a;
        int value = item.e();
        h1.b item2 = this.b;
        boolean flag = item2.a();
        h1.a item3 = this.a;
        String text = item3.g();
        h1.a item4 = this.a;
        String text2 = item4.l();
        h1.a item5 = this.a;
        com.adguard.android.model.filter.FilterGroup filterGroup = item5.c();
        h1.a item6 = this.a;
        String text3 = item6.j();
        h1.b item7 = this.b;
        boolean flag2 = item7.c();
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
        stringBuilder.append("\' trusted=");
        stringBuilder.append(flag2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
