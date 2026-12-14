package D1;

/** MigrationSplashLocalization.kt */
public final class a {
    public static final D1.a a;

    static {
        D1.a item = new D1.a();
        a = item;
    }

    public a() {}

    public final android.content.Context a(android.content.Context baseContext) {
        kotlin.jvm.internal.p.f((Object) baseContext, "baseContext");
        android.content.SharedPreferences sharedPreferences = baseContext.getSharedPreferences("base", 0);
        o1.p item = o1.p.LanguageCode;
        String text = item.getValue();
        String text2 = sharedPreferences.getString(text, (String) null);
        o1.p item2 = o1.p.LanguageAgreedWithSystem;
        String text3 = item2.getValue();
        String text4 = sharedPreferences.getString(text3, (String) null);
        R1.b$c item3 = R1.b.f;
        R1.a item4 = item3.b(text2, text4);
        boolean flag = item4 instanceof R1.a$b;
        if (!flag) {
            B4.h item5 = new B4.h(baseContext);
            return item5.a(baseContext, (java.util.Locale) null);
        }
        R1.a$b item6 = (R1.a$b) item4;
        String text5 = item6.a();
        java.util.Locale locale = item3.a(text5);
        B4.h item7 = new B4.h(baseContext);
        return item7.a(baseContext, locale);
    }
}
