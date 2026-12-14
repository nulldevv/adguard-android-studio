package I3;

/** Feature.kt */
public final class d {
    public final kotlin.jvm.functions.Function2 a;
    public final kotlin.jvm.functions.Function2 b;
    public final String c;
    public final String d;

    public d(kotlin.jvm.functions.Function2 nameLocalizer, kotlin.jvm.functions.Function2 descriptionLocalizer, String logo, String type) {
        kotlin.jvm.internal.p.g((Object) nameLocalizer, "nameLocalizer");
        kotlin.jvm.internal.p.g((Object) descriptionLocalizer, "descriptionLocalizer");
        kotlin.jvm.internal.p.g((Object) logo, "logo");
        kotlin.jvm.internal.p.g((Object) type, "type");
        this.a = nameLocalizer;
        this.b = descriptionLocalizer;
        this.c = logo;
        this.d = type;
    }

    public final String a(F5.f localization) {
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        F5.e item = localization.a();
        String text = item.a();
        String text2 = item.c();
        kotlin.jvm.functions.Function2 function2 = this.b;
        Object object = function2.invoke((Object) text, (Object) text2);
        return (String) object;
    }

    public final String b(F5.f localization) {
        kotlin.jvm.internal.p.g((Object) localization, "localization");
        F5.e item = localization.a();
        String text = item.a();
        String text2 = item.c();
        kotlin.jvm.functions.Function2 function2 = this.a;
        Object object = function2.invoke((Object) text, (Object) text2);
        return (String) object;
    }

    public final String c() {
        return this.c;
    }
}
