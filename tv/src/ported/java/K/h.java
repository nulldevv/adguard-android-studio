package K;

/** TimelinePointIdentificationAssistantImpl.kt */
public final class h implements K.g {
    public static final K.h$a c;
    public static final F2.n d;
    public final u3.b a;
    public final a3.c b;

    static {
        K.h$a item = new K.h$a((kotlin.jvm.internal.h) null);
        c = item;
        F2.q item2 = F2.q.a;
        Class type = K.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        d = item3;
    }

    public h(u3.b zipperFactory, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) zipperFactory, "zipperFactory");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = zipperFactory;
        this.b = jsonSerializer;
    }
}
