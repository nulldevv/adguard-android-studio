package androidx.core.telephony.mbms;

import android.content.Context;
import android.telephony.mbms.ServiceInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/** MbmsHelper.java */
class MbmsHelper$Api28Impl {
    private MbmsHelper$Api28Impl() {
    }

    public static CharSequence getBestNameForService(Context context, ServiceInfo serviceInfo) {
        Set namedContentLocales = serviceInfo.getNamedContentLocales();
        boolean flag = namedContentLocales.isEmpty();
        Object value = null;
        if (flag) {
            return null;
        } else {
            String[] strings = new String[namedContentLocales.size()];
            Iterator namedContentLocales2 = serviceInfo.getNamedContentLocales().iterator();

            for (int index = 0; namedContentLocales2.hasNext(); index++) {
                strings[index] = ((Locale)namedContentLocales2.next()).toLanguageTag();
            }

            Locale resources = context.getResources().getConfiguration().getLocales().getFirstMatch(strings);
            CharSequence nameForLocale;
            if (resources == null) {
                nameForLocale = (CharSequence)value;
            } else {
                nameForLocale = serviceInfo.getNameForLocale(resources);
            }

            return nameForLocale;
        }
    }
}
