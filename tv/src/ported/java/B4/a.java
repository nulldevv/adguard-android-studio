package B4;

/** BaseLocaleConnector.kt */
public abstract class a implements B4.d {
    public final java.util.Map a;

    public a() {
        m6.n item = new m6.n((Object) "zh", (Object) "CN");
        m6.n item2 = m6.t.a((Object) "zh-Hans", (Object) item);
        m6.n item3 = new m6.n((Object) "zh", (Object) "TW");
        m6.n item4 = m6.t.a((Object) "zh-Hant", (Object) item3);
        m6.n item5 = new m6.n((Object) "sr", (Object) "CS");
        m6.n item6 = m6.t.a((Object) "sr-Latn", (Object) item5);
        m6.n[] array = new m6.n[] {item2, item4, item6};
        java.util.Map map = n6.L.k(array);
        this.a = map;
    }

    public final m6.n c(String text, String text2) {
        if (text2 == null) {
            java.util.Map map = this.a;
            Object object = map.get((Object) text);
            return (m6.n) object;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text);
        stringBuilder.append("-");
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        if (text3 != null) {
            java.util.Map map2 = this.a;
            Object object2 = map2.get((Object) text3);
            return (m6.n) object2;
        }
        java.util.Map map3 = this.a;
        Object object3 = map3.get((Object) text);
        return (m6.n) object3;
    }

    public final m6.n d(String text, String text2, String text3) {
        String text4 = A2.u.d(text);
        if (text4 != null) {
            if (text3 != null) {
                m6.n item = this.c(text4, text3);
                if (item != null) {
                    return item;
                }
                return m6.t.a((Object) text4, (Object) text3);
            }
            m6.n item2 = this.c(text4, text2);
            if (item2 != null) {
                return item2;
            }
            m6.n item3 = m6.t.a((Object) text4, (Object) null);
            return item3;
        }
        java.util.Locale locale = java.util.Locale.ROOT;
        String text5 = "en".toLowerCase(locale);
        kotlin.jvm.internal.p.e((Object) text5, "toLowerCase(...)");
        return m6.t.a((Object) text5, (Object) null);
    }
}
