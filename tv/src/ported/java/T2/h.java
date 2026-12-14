package T2;

/** HttpRequestBuilder.kt */
public final class h {
    public final T2.n a;
    public String b;
    public T2.j c;
    public final java.util.List d;
    public final java.util.LinkedHashMap e;
    public final java.util.LinkedHashMap f;
    public final java.util.List g;
    public T2.g h;
    public T2.k i;

    public h() {
        this((T2.n) null, 1, (kotlin.jvm.internal.h) null);
    }

    public h(T2.n item) {
        this.a = item;
        this.b = "";
        T2.j item2 = T2.j.GET;
        this.c = item2;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.d = arrayList;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this.e = linkedHashMap;
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        this.f = linkedHashMap2;
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.g = arrayList2;
        T2.k$a item3 = T2.k.f;
        T2.k item4 = item3.a();
        this.i = item4;
    }

    public h(T2.n item, int value, kotlin.jvm.internal.h item2) {
        this(((value & 1) != 0 ? null : item));
    }

    public final T2.f a() {
        String text = this.b;
        java.util.List list = this.d;
        String text2 = T2.p.a(text, list);
        T2.j item = this.c;
        java.util.LinkedHashMap linkedHashMap = this.e;
        java.util.Map map = n6.L.u((java.util.Map) linkedHashMap);
        T2.g item2 = this.b();
        T2.k item3 = this.i;
        T2.n item4 = this.a;
        T2.f item5 = new T2.f(text2, item, map, item2, item3, item4);
        return item5;
    }

    public final T2.g b() {
        T2.g item = this.h;
        if (item == null) {
            java.util.List list = this.g;
            boolean flag = ((java.util.Collection) list).isEmpty();
            boolean flag2 = (flag ^ true);
            if (!flag2) {
                java.util.LinkedHashMap linkedHashMap = this.f;
                boolean flag3 = ((java.util.Map) linkedHashMap).isEmpty();
                boolean flag4 = (flag3 ^ true);
                if (!flag4) {
                    T2.g$a item2 = T2.g$a.a;
                    return item2;
                }
                T2.j item3 = this.c;
                T2.j item4 = T2.j.POST;
                if (item3 != item4) {
                    T2.g$a item5 = T2.g$a.a;
                    return item5;
                }
                java.util.LinkedHashMap linkedHashMap2 = this.f;
                java.util.Map map = n6.L.u((java.util.Map) linkedHashMap2);
                T2.g$b item6 = new T2.g$b(map);
                return item6;
            }
            java.util.LinkedHashMap linkedHashMap3 = this.f;
            java.util.Map map2 = n6.L.u((java.util.Map) linkedHashMap3);
            java.util.List list2 = this.g;
            java.util.List list3 = n6.q.Z0((Iterable) list2);
            T2.g$d item7 = new T2.g$d(map2, list3);
            return item7;
        }
        return item;
    }

    public final void c(int value) {
        T2.k item = this.i;
        Integer integer = Integer.valueOf(value);
        T2.k item2 = T2.k.c(item, (Integer) null, integer, 0L, (String) null, false, 29, (Object) null);
        this.i = item2;
    }

    public final void d() {
        T2.k item = this.i;
        T2.k item2 = T2.k.c(item, (Integer) null, (Integer) null, 0L, (String) null, true, 15, (Object) null);
        this.i = item2;
    }

    public final void e(String domain) {
        kotlin.jvm.internal.p.f((Object) domain, "domain");
        T2.k item = this.i;
        T2.k item2 = T2.k.c(item, (Integer) null, (Integer) null, 0L, domain, false, 23, (Object) null);
        this.i = item2;
    }

    public final void f(String name, String fileName, String path) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) fileName, "fileName");
        kotlin.jvm.internal.p.f((Object) path, "path");
        java.util.List list = this.g;
        T2.e item = new T2.e(name, fileName, path);
        ((java.util.Collection) list).add((Object) item);
    }

    public final void g(String name, String text) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        if (text == null) {
            return;
        }
        java.util.LinkedHashMap linkedHashMap = this.f;
        ((java.util.Map) linkedHashMap).put((Object) name, (Object) text);
    }

    public final void h(String json) {
        kotlin.jvm.internal.p.f((Object) json, "json");
        T2.g$c item = new T2.g$c(json);
        this.h = item;
    }

    public final void i(int value) {
        T2.k item = this.i;
        Integer integer = Integer.valueOf(value);
        T2.k item2 = T2.k.c(item, integer, (Integer) null, 0L, (String) null, false, 30, (Object) null);
        this.i = item2;
    }

    public final void j(long value) {
        T2.k item = this.i;
        T2.k item2 = T2.k.c(item, (Integer) null, (Integer) null, value, (String) null, false, 27, (Object) null);
        this.i = item2;
    }

    public final void k(T2.j item) {
        kotlin.jvm.internal.p.f((Object) item, "<set-?>");
        this.c = item;
    }

    public final void l(String text) {
        kotlin.jvm.internal.p.f((Object) text, "<set-?>");
        this.b = text;
    }

    public final void m(String name, String text) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        if (text == null) {
            return;
        }
        java.util.List list = this.d;
        m6.n item = m6.t.a((Object) name, (Object) text);
        ((java.util.Collection) list).add((Object) item);
    }
}
