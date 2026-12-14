package F0;

/** Adaptation_N99.kt */
public final class a extends n4.a {
    public static final F0.a$a f;
    public static final C3.n g;
    public final r0.a d;
    public final X3.c e;

    static {
        F0.a$a item = new F0.a$a((kotlin.jvm.internal.h) null);
        f = item;
        C3.q item2 = C3.q.a;
        Class type = F0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        g = item3;
    }

    public a(r0.a appAdapterFactory, X3.c jsonSerializer) {
        super((n4.g) appAdapterFactory);
        kotlin.jvm.internal.p.g((Object) appAdapterFactory, "appAdapterFactory");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.d = appAdapterFactory;
        this.e = jsonSerializer;
    }

    public n4.b a() {
        r0.a item = this.d;
        o4.b item2 = item.b("base");
        e4.d item3 = new e4.d("https_allow_list");
        String text = item2.n((e4.c) item3, (String) null);
        if (text == null) {
            n4.b$a item4 = n4.b$a.a;
            return item4;
        }
        boolean flag = N8.o.y((CharSequence) text);
        if (!flag) {
            X3.c item5 = this.e;
            F0.a$c item6 = F0.a$c.e;
            Object object = item5.a(text, (kotlin.jvm.functions.Function1) item6);
            java.util.List list = (java.util.List) object;
            if (list != null) {
                java.util.List list2 = f7.q.c0((Iterable) list);
                int value = list2.size();
                int value2 = list.size();
                if (value != value2) {
                    X3.c item7 = this.e;
                    F0.a$b item8 = new F0.a$b(list2);
                    String text2 = item7.d((kotlin.jvm.functions.Function1) item8);
                    if (text2 != null) {
                        C3.n item9 = F0.a.g;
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
                        item2.j((e4.c) item3, text2);
                        n4.b$a item10 = n4.b$a.a;
                        return item10;
                    }
                    C3.n item11 = F0.a.g;
                    item11.warn("Leaving the HTTPS allow list as it is: the cleaned list could not be serialized");
                    n4.b$a item12 = n4.b$a.a;
                    return item12;
                }
                C3.n item13 = F0.a.g;
                int value8 = list.size();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("The HTTPS allow list has no duplicates (");
                stringBuilder2.append(value8);
                stringBuilder2.append(" entries)");
                String text4 = stringBuilder2.toString();
                item13.info(text4);
                n4.b$a item14 = n4.b$a.a;
                return item14;
            }
            C3.n item15 = F0.a.g;
            item15.warn("Leaving the HTTPS allow list as it is: the value is not a JSON array of strings");
            n4.b$a item16 = n4.b$a.a;
            return item16;
        }
        n4.b$a item17 = n4.b$a.a;
        return item17;
    }
}
