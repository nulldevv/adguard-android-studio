package g;
import n6.q;
import h.d$d;
import g.a$a;
import e.j;

/** AppExtensions.kt */
public final class a {
    private a() {}

    public static final String a(java.util.List list, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) list, "<this>");
        boolean flag = ((java.util.Collection) list).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            a$a item = a$a.e;
            return q.v0((Iterable) list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 31, (Object) null);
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
            int value2 = j.d;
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
            int value3 = j.e;
            String text2 = context.getString(value3);
            if (text2 != null) {
                return text2;
            }
            return "";
        }
        a$a item3 = a$a.e;
        return q.v0((Iterable) list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item3, 31, (Object) null);
    }
}
