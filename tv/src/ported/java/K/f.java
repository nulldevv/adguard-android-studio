package K;

/** ImportAssistantImpl.kt */
public final class f implements K.e {
    public static final K.f$a g;
    public static final F2.n h;
    public final r3.d a;
    public final M.b b;
    public final t1.U c;
    public final B.a d;
    public final d1.a e;
    public final a3.c f;

    static {
        K.f$a item = new K.f$a((kotlin.jvm.internal.h) null);
        g = item;
        F2.q item2 = F2.q.a;
        Class type = K.e.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        h = item3;
    }

    public f(r3.d preferencesInfoFactory, M.b converter, t1.U storageFactory, B.a filteringDataResolver, d1.a uiSettingsDataResolver, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) preferencesInfoFactory, "preferencesInfoFactory");
        kotlin.jvm.internal.p.f((Object) converter, "converter");
        kotlin.jvm.internal.p.f((Object) storageFactory, "storageFactory");
        kotlin.jvm.internal.p.f((Object) filteringDataResolver, "filteringDataResolver");
        kotlin.jvm.internal.p.f((Object) uiSettingsDataResolver, "uiSettingsDataResolver");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = preferencesInfoFactory;
        this.b = converter;
        this.c = storageFactory;
        this.d = filteringDataResolver;
        this.e = uiSettingsDataResolver;
        this.f = jsonSerializer;
    }
}
