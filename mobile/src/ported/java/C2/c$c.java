package C2;

/** LocaleSwitchAssistant.kt */
public final class c$c {
    public c$c() {}

    public c$c(kotlin.jvm.internal.h item) {
        this();
    }

    public final java.util.Locale a(String languageCode) {
        kotlin.jvm.internal.p.g((Object) languageCode, "languageCode");
        String text = N8.o.V0(languageCode, (char) 45, languageCode);
        String text2 = N8.o.N0(languageCode, (char) 45, "");
        int value = ((CharSequence) text2).length();
        if (value != 0) {
            java.util.Locale locale = new java.util.Locale(text, text2, "");
            return locale;
        }
        java.util.Locale locale2 = new java.util.Locale(text);
        return locale2;
    }

    public final C2.b b(String system, String text) {
        if (system == null) {
            C2.b$c item = C2.b$c.a;
            return item;
        }
        boolean flag = kotlin.jvm.internal.p.b((Object) system, (Object) "system");
        if (!flag) {
            boolean flag2 = kotlin.jvm.internal.p.b((Object) system, (Object) text);
            if (!flag2) {
                C2.b$b item2 = new C2.b$b(system);
                return item2;
            }
            C2.b$a item3 = new C2.b$a(system);
            return item3;
        }
        C2.b$c item4 = C2.b$c.a;
        return item4;
    }
}
