package D1;

/** PresetDnsFilterLocalizationsSource.kt */
public final class i implements D1.d {
    public final X3.c a;

    public i(X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
    }

    public r1.a a() {
        x5.b item = x5.b.a;
        r1.a$c item2 = r1.a.j;
        X3.c item3 = this.a;
        String text = item.d("/preset/dns_filters_i18n.json");
        if (text != null) {
            Object object = item3.b(text, (X3.a) item2);
            r1.a item4 = (r1.a) object;
            if (item4 != null) {
                return item4;
            }
            return new r1.a((java.util.Map) null, (java.util.Map) null, 3, (kotlin.jvm.internal.h) null);
        }
        r1.a item5 = (r1.a) null;
        if (item5 != null) {
            return item5;
        }
        return new r1.a((java.util.Map) null, (java.util.Map) null, 3, (kotlin.jvm.internal.h) null);
    }
}
