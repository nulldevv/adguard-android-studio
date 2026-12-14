package s1;

/** PresetDnsFilterLocalizationsSource.kt */
public final class i implements s1.d {
    public final a3.c a;

    public i(a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
    }

    public j1.a a() {
        t4.b item = t4.b.a;
        j1.a$c item2 = j1.a.j;
        a3.c item3 = this.a;
        String text = item.d("/preset/dns_filters_i18n.json");
        if (text != null) {
            Object object = item3.a(text, (a3.a) item2);
            j1.a item4 = (j1.a) object;
            if (item4 != null) {
                return item4;
            }
            return new j1.a((java.util.Map) null, (java.util.Map) null, 3, (kotlin.jvm.internal.h) null);
        }
        j1.a item5 = (j1.a) null;
        if (item5 != null) {
            return item5;
        }
        return new j1.a((java.util.Map) null, (java.util.Map) null, 3, (kotlin.jvm.internal.h) null);
    }
}
