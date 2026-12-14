package lowered.androidx.core.telephony.mbms;

/** androidx.core.telephony.mbms.MbmsHelper$Api28Impl */
public final class MbmsHelper$Api28Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getBestNameForService(Landroid/content/Context;Landroid/telephony/mbms/ServiceInfo;)Ljava/lang/CharSequence; */
    public static Object getBestNameForService(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.telephony.mbms.ServiceInfo) arg2).getNamedContentLocales();
                    i1 = ((api.java.util.Set) o0).isEmpty();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    i0 = ((api.java.util.Set) o0).size();
                    o0 = new api.java.lang.String[i0];
                    o1 = ((api.android.telephony.mbms.ServiceInfo) arg2).getNamedContentLocales();
                    o1 = ((api.java.util.Set) o1).iterator();
                    i3 = 0;
                    o3 = null;
                case 3:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Locale.class);
                    o4 = ((api.java.util.Locale) o4).toLanguageTag();
                    ((Object[]) o0)[i3] = o4;
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    arg1 = ((api.android.content.res.Configuration) arg1).getLocales();
                    arg1 = ((api.android.os.LocaleList) arg1).getFirstMatch(o0);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = ((api.android.telephony.mbms.ServiceInfo) arg2).getNameForLocale(arg1);
                case 8:
                    return o2;
            }
        }
    }
}
