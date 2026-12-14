package g;
import h.d$d;
import g.b$a;
import f7.q;
import e.l;

/** AppExtensions.kt */
public final class b {
    private b() {}

    public static final String a(java.util.List list, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) list, "<this>");
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            b$a item = b$a.e;
            return q.u0((Iterable) list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 31, (Object) null);
        }
        Object object = list.get(0);
        d$d item2 = (d$d) object;
        int value = item2.c();
        if (value == 0) {
            if (context == null) {
                if (0 != 0) {
                    return null;
                }
                return "";
            }
            int value2 = l.O2;
            String text = context.getString(value2);
            if (text != null) {
                return text;
            }
            return "";
        }
        if (value == 1000) {
            if (context == null) {
                if (0 != 0) {
                    return null;
                }
                return "";
            }
            int value3 = l.P2;
            String text2 = context.getString(value3);
            if (text2 != null) {
                return text2;
            }
            return "";
        }
        b$a item3 = b$a.e;
        return q.u0((Iterable) list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item3, 31, (Object) null);
    }

    public static final String b(int value, android.content.Context context, java.util.List appNameList) {
        kotlin.jvm.internal.p.g((Object) appNameList, "appNameList");
        if (value == 0) {
            if (context == null) {
                if (0 != 0) {
                    return null;
                }
                return "";
            }
            int value2 = l.O2;
            String text = context.getString(value2);
            if (text != null) {
                return text;
            }
            return "";
        }
        if (value == 1000) {
            if (context == null) {
                if (0 != 0) {
                    return null;
                }
                return "";
            }
            int value3 = l.P2;
            String text2 = context.getString(value3);
            if (text2 != null) {
                return text2;
            }
            return "";
        }
        return q.u0((Iterable) appNameList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 63, (Object) null);
    }
}
