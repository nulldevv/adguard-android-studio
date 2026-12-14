package m0;

/** LiveAppMigrationAdapterFactory.kt */
public final class h implements m0.a, q3.g {
    public static final m0.h$a f;
    public final q3.g a;
    public final android.content.Context b;
    public final k2.f c;
    public final m0.g d;
    public final kotlin.jvm.functions.Function1 e;

    static {
        m0.h$a item = new m0.h$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public h(q3.g appAdapterFactory, android.content.Context context, k2.f environment, m0.g flmPresetMaterializer, kotlin.jvm.functions.Function1 createFlmAdapters) {
        kotlin.jvm.internal.p.f((Object) appAdapterFactory, "appAdapterFactory");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) environment, "environment");
        kotlin.jvm.internal.p.f((Object) flmPresetMaterializer, "flmPresetMaterializer");
        kotlin.jvm.internal.p.f((Object) createFlmAdapters, "createFlmAdapters");
        this.a = appAdapterFactory;
        this.b = context;
        this.c = environment;
        this.d = flmPresetMaterializer;
        this.e = createFlmAdapters;
    }

    public r3.b a(r3.c info) {
        kotlin.jvm.internal.p.f((Object) info, "info");
        q3.g item = this.a;
        return item.a(info);
    }

    public r3.b b(String name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        q3.g item = this.a;
        android.content.Context context = this.b;
        r3.c$a item2 = new r3.c$a(name, context);
        return item.a((r3.c) item2);
    }

    public k3.a c(k3.c info) {
        kotlin.jvm.internal.p.f((Object) info, "info");
        q3.g item = this.a;
        return item.c(info);
    }

    public o3.a d() {
        q3.g item = this.a;
        return item.d();
    }

    public k2.d e(m0.f preset) {
        kotlin.jvm.internal.p.f((Object) preset, "preset");
        q3.g item = this.a;
        o3.a item2 = item.d();
        o3.c item3 = item2.q();
        o3.c item4 = item3.b("files");
        o3.c item5 = item4.b("flm");
        item2.n(item5);
        m0.g item6 = this.d;
        m0.e item7 = item6.a(preset, item2, item3);
        k2.f item8 = this.c;
        k2.f item9 = this.g(item8, item5);
        o3.c item10 = item7.b();
        String text = this.f(item10);
        o3.c item11 = item7.a();
        String text2 = this.f(item11);
        java.util.Locale locale = java.util.Locale.getDefault();
        String text3 = locale.getLanguage();
        kotlin.jvm.internal.p.e((Object) text3, "getLanguage(...)");
        k2.e item12 = new k2.e(item9, text, text2, text3);
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) item12);
        return (k2.d) object;
    }

    public final String f(o3.c item) {
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file://");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public final k2.f g(k2.f item, o3.c item2) {
        m0.h$b item3 = new m0.h$b(item, item2);
        return item3;
    }
}
