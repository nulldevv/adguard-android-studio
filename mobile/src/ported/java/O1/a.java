package O1;

/** MigrationSplashLocalization.kt */
public final class a {
    public static final O1.a a;

    static {
        O1.a item = new O1.a();
        a = item;
    }

    public a() {}

    public final android.content.Context a(android.content.Context baseContext) {
        kotlin.jvm.internal.p.g((Object) baseContext, "baseContext");
        android.content.SharedPreferences sharedPreferences = baseContext.getSharedPreferences("base", 0);
        z1.p item = z1.p.LanguageCode;
        String text = item.getValue();
        String text2 = sharedPreferences.getString(text, (String) null);
        z1.p item2 = z1.p.LanguageAgreedWithSystem;
        String text3 = item2.getValue();
        String text4 = sharedPreferences.getString(text3, (String) null);
        C2.c$c item3 = C2.c.f;
        C2.b item4 = item3.b(text2, text4);
        boolean flag = item4 instanceof C2.b$b;
        if (!flag) {
            F5.h item5 = new F5.h(baseContext);
            return item5.a(baseContext, (java.util.Locale) null);
        }
        C2.b$b item6 = (C2.b$b) item4;
        String text5 = item6.a();
        java.util.Locale locale = item3.a(text5);
        F5.h item7 = new F5.h(baseContext);
        return item7.a(baseContext, locale);
    }
}
