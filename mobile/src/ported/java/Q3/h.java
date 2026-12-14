package Q3;

/** HttpRequestBuilder.kt */
public final class h {
    public final Q3.n a;
    public String b;
    public Q3.j c;
    public final java.util.List d;
    public final java.util.LinkedHashMap e;
    public final java.util.LinkedHashMap f;
    public final java.util.List g;
    public Q3.g h;
    public Q3.k i;

    public h() {
        this((Q3.n) null, 1, (kotlin.jvm.internal.h) null);
    }

    public h(Q3.n item) {
        this.a = item;
        this.b = "";
        Q3.j item2 = Q3.j.GET;
        this.c = item2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.d = arrayList;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.e = linkedHashMap;
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        this.f = linkedHashMap2;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.g = arrayList2;
        Q3.k$a item3 = Q3.k.f;
        Q3.k item4 = item3.a();
        this.i = item4;
    }

    public h(Q3.n item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final Q3.f a() {
        String text = this.b;
        java.util.List list = this.d;
        String text2 = Q3.p.a(text, list);
        Q3.j item = this.c;
        java.util.LinkedHashMap linkedHashMap = this.e;
        java.util.Map map = f7.L.u((java.util.Map) linkedHashMap);
        Q3.g item2 = this.b();
        Q3.k item3 = this.i;
        Q3.n item4 = this.a;
        Q3.f item5 = new Q3.f(text2, item, map, item2, item3, item4);
        return item5;
    }

    public final Q3.g b() {
        Q3.g item = this.h;
        if (item == null) {
            java.util.List list = this.g;
            boolean flag = ((java.util.Collection) list).isEmpty();
            boolean flag2 = (flag ^ true);
            if (!flag2) {
                java.util.LinkedHashMap linkedHashMap = this.f;
                boolean flag3 = ((java.util.Map) linkedHashMap).isEmpty();
                boolean flag4 = (flag3 ^ true);
                if (!flag4) {
                    Q3.g$a item2 = Q3.g$a.a;
                    return item2;
                }
                Q3.j item3 = this.c;
                Q3.j item4 = Q3.j.POST;
                if (item3 != item4) {
                    Q3.g$a item5 = Q3.g$a.a;
                    return item5;
                }
                java.util.LinkedHashMap linkedHashMap2 = this.f;
                java.util.Map map = f7.L.u((java.util.Map) linkedHashMap2);
                Q3.g$b item6 = new Q3.g$b(map);
                return item6;
            }
            java.util.LinkedHashMap linkedHashMap3 = this.f;
            java.util.Map map2 = f7.L.u((java.util.Map) linkedHashMap3);
            java.util.List list2 = this.g;
            java.util.List list3 = f7.q.Z0((Iterable) list2);
            Q3.g$d item7 = new Q3.g$d(map2, list3);
            return item7;
        }
        return item;
    }

    public final void c(int value) {
        Q3.k item = this.i;
        Integer integer = Integer.valueOf(value);
        Q3.k item2 = Q3.k.c(item, (Integer) null, integer, 0L, (String) null, false, 29, (Object) null);
        this.i = item2;
    }

    public final void d() {
        Q3.k item = this.i;
        Q3.k item2 = Q3.k.c(item, (Integer) null, (Integer) null, 0L, (String) null, true, 15, (Object) null);
        this.i = item2;
    }

    public final void e(String domain) {
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        Q3.k item = this.i;
        Q3.k item2 = Q3.k.c(item, (Integer) null, (Integer) null, 0L, domain, false, 23, (Object) null);
        this.i = item2;
    }

    public final void f(String name, String fileName, String path) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) fileName, "fileName");
        kotlin.jvm.internal.p.g((Object) path, "path");
        java.util.List list = this.g;
        Q3.e item = new Q3.e(name, fileName, path);
        ((java.util.Collection) list).add((Object) item);
    }

    public final void g(String name, String text) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        if (text == null) {
            return;
        }
        java.util.LinkedHashMap linkedHashMap = this.f;
        ((java.util.Map) linkedHashMap).put((Object) name, (Object) text);
    }

    public final void h(String json) {
        kotlin.jvm.internal.p.g((Object) json, "json");
        Q3.g$c item = new Q3.g$c(json);
        this.h = item;
    }

    public final void i(int value) {
        Q3.k item = this.i;
        Integer integer = Integer.valueOf(value);
        Q3.k item2 = Q3.k.c(item, integer, (Integer) null, 0L, (String) null, false, 30, (Object) null);
        this.i = item2;
    }

    public final void j(long value) {
        Q3.k item = this.i;
        Q3.k item2 = Q3.k.c(item, (Integer) null, (Integer) null, value, (String) null, false, 27, (Object) null);
        this.i = item2;
    }

    public final void k(Q3.j item) {
        kotlin.jvm.internal.p.g((Object) item, "<set-?>");
        this.c = item;
    }

    public final void l(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.b = text;
    }

    public final void m(String name, String text) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        if (text == null) {
            return;
        }
        java.util.List list = this.d;
        e7.n item = e7.t.a((Object) name, (Object) text);
        ((java.util.Collection) list).add((Object) item);
    }
}
