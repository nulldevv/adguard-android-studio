package z1;

/** CompaniesDataProvider.kt */
public final class d {
    public final z1.e a;
    public final X3.c b;
    public final e7.g c;
    public final j3.a d;
    public final j3.a e;
    public final j3.a f;

    public d(z1.e descriptionsSource, c1.l statisticsDataResolver, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) descriptionsSource, "descriptionsSource");
        kotlin.jvm.internal.p.g((Object) statisticsDataResolver, "statisticsDataResolver");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = descriptionsSource;
        this.b = jsonSerializer;
        z1.d$b item = new z1.d$b(statisticsDataResolver);
        e7.g item2 = e7.h.b((t7.a) item);
        this.c = item2;
        j3.b$b item3 = j3.b$b.b;
        z1.d$d item4 = z1.d$d.e;
        j3.a item5 = new j3.a((j3.b) item3, false, false, (t7.a) item4, 6, (kotlin.jvm.internal.h) null);
        this.d = item5;
        z1.d$a item6 = new z1.d$a(this);
        j3.a item7 = new j3.a((j3.b) item3, false, false, (t7.a) item6, 6, (kotlin.jvm.internal.h) null);
        this.e = item7;
        z1.d$c item8 = new z1.d$c(this);
        j3.a item9 = new j3.a((j3.b) item3, false, false, (t7.a) item8, 6, (kotlin.jvm.internal.h) null);
        this.f = item9;
    }

    public static final z1.c a(z1.d item) {
        return item.d();
    }

    public static final X3.c b(z1.d item) {
        return item.b;
    }

    public final java.util.List c() {
        j3.a item = this.e;
        Object object = item.b();
        java.util.List list = (java.util.List) object;
        if (list != null) {
            return list;
        }
        return f7.q.m();
    }

    public final z1.c d() {
        e7.g item = this.c;
        Object object = item.getValue();
        return (z1.c) object;
    }

    public final String e(String text, String localeWithCountry, String localeLanguage) {
        kotlin.jvm.internal.p.g((Object) localeWithCountry, "localeWithCountry");
        kotlin.jvm.internal.p.g((Object) localeLanguage, "localeLanguage");
        if (text != null) {
            z1.e item = this.a;
            java.util.Map map = item.b();
            z1.e item2 = this.a;
            java.util.Map map2 = item2.a();
            return this.h(text, localeWithCountry, localeLanguage, map, map2);
        }
        return null;
    }

    public final java.util.Map f() {
        j3.a item = this.f;
        Object object = item.b();
        java.util.HashMap hashMap = (java.util.HashMap) object;
        if (hashMap == null) {
            return f7.L.h();
        }
        return hashMap;
    }

    public final java.util.Set g() {
        j3.a item = this.d;
        Object object = item.b();
        java.util.HashSet hashSet = (java.util.HashSet) object;
        if (hashSet == null) {
            return f7.V.d();
        }
        return hashSet;
    }

    public final String h(String text, String text2, String text3, java.util.Map map, java.util.Map map2) {
        if (map == null) {
            if (map2 == null) {
                return null;
            }
            Object object = map2.get((Object) text);
            String text4 = (String) object;
            return text4;
        }
        Object object2 = map.get((Object) text);
        java.util.Map map3 = (java.util.Map) object2;
        if (map3 == null) {
            if (map2 == null) {
                return null;
            }
            Object object3 = map2.get((Object) text);
            String text5 = (String) object3;
            return text5;
        }
        java.util.Locale locale = java.util.Locale.ROOT;
        String text6 = text2.toLowerCase(locale);
        kotlin.jvm.internal.p.f((Object) text6, "toLowerCase(...)");
        Object object4 = map3.get((Object) text6);
        String text7 = (String) object4;
        if (text7 == null) {
            String text8 = text3.toLowerCase(locale);
            kotlin.jvm.internal.p.f((Object) text8, "toLowerCase(...)");
            Object object5 = map3.get((Object) text8);
            String text9 = (String) object5;
            if (text9 == null) {
                if (map2 == null) {
                    return null;
                }
                Object object6 = map2.get((Object) text);
                String text10 = (String) object6;
                return text10;
            }
            return text9;
        }
        return text7;
    }
}
