package r0;

/** LiveAppMigrationAdapterFactory.kt */
public final class h implements r0.a, n4.g {
    public static final r0.h$a f;
    public final n4.g a;
    public final android.content.Context b;
    public final f3.f c;
    public final r0.g d;
    public final kotlin.jvm.functions.Function1 e;

    static {
        r0.h$a item = new r0.h$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public h(n4.g appAdapterFactory, android.content.Context context, f3.f environment, r0.g flmPresetMaterializer, kotlin.jvm.functions.Function1 createFlmAdapters) {
        kotlin.jvm.internal.p.g((Object) appAdapterFactory, "appAdapterFactory");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) environment, "environment");
        kotlin.jvm.internal.p.g((Object) flmPresetMaterializer, "flmPresetMaterializer");
        kotlin.jvm.internal.p.g((Object) createFlmAdapters, "createFlmAdapters");
        this.a = appAdapterFactory;
        this.b = context;
        this.c = environment;
        this.d = flmPresetMaterializer;
        this.e = createFlmAdapters;
    }

    public h4.a a(h4.c info) {
        kotlin.jvm.internal.p.g((Object) info, "info");
        n4.g item = this.a;
        return item.a(info);
    }

    public o4.b b(String name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        n4.g item = this.a;
        android.content.Context context = this.b;
        o4.c$a item2 = new o4.c$a(name, context);
        return item.e((o4.c) item2);
    }

    public f3.d c(r0.f preset) {
        kotlin.jvm.internal.p.g((Object) preset, "preset");
        n4.g item = this.a;
        l4.c item2 = item.d();
        l4.e item3 = item2.s();
        l4.e item4 = item3.b("files");
        l4.e item5 = item4.b("flm");
        item2.f(item5);
        r0.g item6 = this.d;
        r0.e item7 = item6.a(preset, item2, item3);
        f3.f item8 = this.c;
        f3.f item9 = this.g(item8, item5);
        l4.e item10 = item7.b();
        String text = this.f(item10);
        l4.e item11 = item7.a();
        String text2 = this.f(item11);
        java.util.Locale locale = java.util.Locale.getDefault();
        String text3 = locale.getLanguage();
        kotlin.jvm.internal.p.f((Object) text3, "getLanguage(...)");
        f3.e item12 = new f3.e(item9, text, text2, text3);
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) item12);
        return (f3.d) object;
    }

    public l4.c d() {
        n4.g item = this.a;
        return item.d();
    }

    public o4.b e(o4.c info) {
        kotlin.jvm.internal.p.g((Object) info, "info");
        n4.g item = this.a;
        return item.e(info);
    }

    public final String f(l4.e item) {
        String text = item.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file://");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }

    public final f3.f g(f3.f item, l4.e item2) {
        r0.h$b item3 = new r0.h$b(item, item2);
        return item3;
    }
}
