package F5;

/** BaseLocaleConnector.kt */
public abstract class a implements F5.d {
    public final java.util.Map a;

    public a() {
        e7.n item = new e7.n((Object) "zh", (Object) "CN");
        e7.n item2 = e7.t.a((Object) "zh-Hans", (Object) item);
        e7.n item3 = new e7.n((Object) "zh", (Object) "TW");
        e7.n item4 = e7.t.a((Object) "zh-Hant", (Object) item3);
        e7.n item5 = new e7.n((Object) "sr", (Object) "CS");
        e7.n item6 = e7.t.a((Object) "sr-Latn", (Object) item5);
        e7.n[] array = new e7.n[] {item2, item4, item6};
        java.util.Map map = f7.L.k(array);
        this.a = map;
    }

    public final e7.n c(String text, String text2) {
        if (text2 == null) {
            java.util.Map map = this.a;
            Object object = map.get((Object) text);
            return (e7.n) object;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("-");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        if (text3 != null) {
            java.util.Map map2 = this.a;
            Object object2 = map2.get((Object) text3);
            return (e7.n) object2;
        }
        java.util.Map map3 = this.a;
        Object object3 = map3.get((Object) text);
        return (e7.n) object3;
    }

    public final e7.n d(String text, String text2, String text3) {
        String text4 = x3.v.d(text);
        if (text4 != null) {
            if (text3 != null) {
                e7.n item = this.c(text4, text3);
                if (item != null) {
                    return item;
                }
                return e7.t.a((Object) text4, (Object) text3);
            }
            e7.n item2 = this.c(text4, text2);
            if (item2 != null) {
                return item2;
            }
            e7.n item3 = e7.t.a((Object) text4, (Object) null);
            return item3;
        }
        java.util.Locale locale = java.util.Locale.ROOT;
        String text5 = "en".toLowerCase(locale);
        kotlin.jvm.internal.p.f((Object) text5, "toLowerCase(...)");
        return e7.t.a((Object) text5, (Object) null);
    }
}
