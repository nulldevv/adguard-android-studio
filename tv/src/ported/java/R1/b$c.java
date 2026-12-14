package R1;

/** LocaleSwitchAssistant.kt */
public final class b$c {
    public b$c() {}

    public b$c(kotlin.jvm.internal.h item) {
        this();
    }

    public final java.util.Locale a(String languageCode) {
        kotlin.jvm.internal.p.f((Object) languageCode, "languageCode");
        String text = V7.o.V0(languageCode, (char) 45, languageCode);
        String text2 = V7.o.N0(languageCode, (char) 45, "");
        int value = ((CharSequence) text2).length();
        if (value != 0) {
            java.util.Locale locale = new java.util.Locale(text, text2, "");
            return locale;
        }
        java.util.Locale locale2 = new java.util.Locale(text);
        return locale2;
    }

    public final R1.a b(String system, String text) {
        if (system == null) {
            R1.a$c item = R1.a$c.a;
            return item;
        }
        boolean flag = kotlin.jvm.internal.p.a((Object) system, (Object) "system");
        if (!flag) {
            boolean flag2 = kotlin.jvm.internal.p.a((Object) system, (Object) text);
            if (!flag2) {
                R1.a$b item2 = new R1.a$b(system);
                return item2;
            }
            R1.a$a item3 = new R1.a$a(system);
            return item3;
        }
        R1.a$c item4 = R1.a$c.a;
        return item4;
    }
}
