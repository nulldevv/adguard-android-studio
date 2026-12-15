package androidx.core.os;

import androidx.core.text.ICUCompat;
import java.util.Locale;

/** LocaleListCompat.java */
class LocaleListCompat$Api21Impl {
    private static final Locale[] PSEUDO_LOCALE = new Locale[]{new Locale("en", "XA"), new Locale("ar", "XB")};

    private LocaleListCompat$Api21Impl() {
    }

    public static Locale forLanguageTag(String text) {
        return Locale.forLanguageTag(text);
    }

    private static boolean isPseudoLocale(Locale locale) {
        Locale[] values = PSEUDO_LOCALE;
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (values[index].equals(locale)) {
                return true;
            }
        }

        return false;
    }

    public static boolean matchesLanguageAndScript(Locale locale, Locale locale2) {
        boolean flag = locale.equals(locale2);
        boolean flag2 = true;
        if (flag) {
            return true;
        } else if (!locale.getLanguage().equals(locale2.getLanguage())) {
            return false;
        } else if (!isPseudoLocale(locale) && !isPseudoLocale(locale2)) {
            String text = ICUCompat.maximizeAndGetScript(locale);
            if (text.isEmpty()) {
                String country = locale.getCountry();
                flag = flag2;
                if (!country.isEmpty()) {
                    if (country.equals(locale2.getCountry())) {
                        flag = flag2;
                    } else {
                        flag = false;
                    }
                }

                return flag;
            } else {
                return text.equals(ICUCompat.maximizeAndGetScript(locale2));
            }
        } else {
            return false;
        }
    }
}
