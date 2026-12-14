package A0;

/** Adaptation_N99.kt */
public final class a extends q3.a {
    public static final A0.a$a f;
    public static final F2.n g;
    public final m0.a d;
    public final a3.c e;

    static {
        A0.a$a item = new A0.a$a((kotlin.jvm.internal.h) null);
        f = item;
        F2.q item2 = F2.q.a;
        Class type = A0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        g = item3;
    }

    public a(m0.a appAdapterFactory, a3.c jsonSerializer) {
        super((q3.g) appAdapterFactory);
        kotlin.jvm.internal.p.f((Object) appAdapterFactory, "appAdapterFactory");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.d = appAdapterFactory;
        this.e = jsonSerializer;
    }

    public q3.b a() {
        m0.a item = this.d;
        r3.b item2 = item.b("base");
        h3.d item3 = new h3.d("https_allow_list");
        String text = item2.c((h3.c) item3, (String) null);
        if (text == null) {
            q3.b$a item4 = q3.b$a.a;
            return item4;
        }
        boolean flag = V7.o.y((CharSequence) text);
        if (!flag) {
            a3.c item5 = this.e;
            A0.a$c item6 = A0.a$c.e;
            Object object = item5.b(text, (kotlin.jvm.functions.Function1) item6);
            java.util.List list = (java.util.List) object;
            if (list != null) {
                java.util.List list2 = n6.q.c0((Iterable) list);
                int value = list2.size();
                int value2 = list.size();
                if (value != value2) {
                    a3.c item7 = this.e;
                    A0.a$b item8 = new A0.a$b(list2);
                    String text2 = item7.d((kotlin.jvm.functions.Function1) item8);
                    if (text2 != null) {
                        F2.n item9 = A0.a.g;
                        int value3 = list.size();
                        int value4 = list2.size();
                        int value5 = (value3 - value4);
                        int value6 = list.size();
                        int value7 = list2.size();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Removing ");
                        stringBuilder.append(value5);
                        stringBuilder.append(" duplicate entries from the HTTPS allow list (");
                        stringBuilder.append(value6);
                        stringBuilder.append(" -> ");
                        stringBuilder.append(value7);
                        stringBuilder.append(")");
                        String text3 = stringBuilder.toString();
                        item9.info(text3);
                        item2.r((h3.c) item3, text2);
                        q3.b$a item10 = q3.b$a.a;
                        return item10;
                    }
                    F2.n item11 = A0.a.g;
                    item11.warn("Leaving the HTTPS allow list as it is: the cleaned list could not be serialized");
                    q3.b$a item12 = q3.b$a.a;
                    return item12;
                }
                F2.n item13 = A0.a.g;
                int value8 = list.size();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("The HTTPS allow list has no duplicates (");
                stringBuilder2.append(value8);
                stringBuilder2.append(" entries)");
                String text4 = stringBuilder2.toString();
                item13.info(text4);
                q3.b$a item14 = q3.b$a.a;
                return item14;
            }
            F2.n item15 = A0.a.g;
            item15.warn("Leaving the HTTPS allow list as it is: the value is not a JSON array of strings");
            q3.b$a item16 = q3.b$a.a;
            return item16;
        }
        q3.b$a item17 = q3.b$a.a;
        return item17;
    }
}
