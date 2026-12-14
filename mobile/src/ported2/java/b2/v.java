package b2;
import t7.a;
import m3.e;
import b2.v$a;
import b2.s;
import J.d;
import C4.c;

/** RelatedToHttpsFilteringExtension.kt */
public final class v {
    private v() {}

    public static final boolean a(androidx.fragment.app.Fragment fragment, int value, int value2) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        if (value != 123) {
            return false;
        }
        if (value2 == -1) {
            v3.d item = v3.d.a;
            Class type = e.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            Object object = item.f((Object) kClass, (String) null);
            e item2 = (e) object;
            d item3 = d.a;
            Class type2 = d.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item2.a((Object) kClass2, (Object) item3);
            androidx.fragment.app.FragmentActivity fragmentActivity = fragment.getActivity();
            if (fragmentActivity == null) {
                return true;
            }
            s item4 = (s) fragment;
            b2.v.c(item4, (android.app.Activity) fragmentActivity, (android.view.View) null, (a) null, (a) null, 14, (Object) null);
            return true;
        }
        return false;
    }

    public static final void b(s item, android.app.Activity activity, android.view.View view, a item2, a item3) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        v$a item4 = new v$a(item2, item3);
        c.b(activity, "HTTPS filtering is now active", (y4.f) null, view, (kotlin.jvm.functions.Function1) item4, 4, (Object) null);
    }

    public static void c(s item, android.app.Activity activity, android.view.View view, a item2, a item3, int value, Object object) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                int value4 = (value & 8);
                if (value4 == 0) {
                    b2.v.b(item, activity, view, item2, item3);
                    return;
                }
                b2.v.b(item, activity, view, item2, (a) null);
                return;
            }
            int value5 = (value & 8);
            if (value5 == 0) {
                b2.v.b(item, activity, view, (a) null, item3);
                return;
            }
            b2.v.b(item, activity, view, (a) null, (a) null);
            return;
        }
        int value6 = (value & 4);
        if (value6 == 0) {
            int value7 = (value & 8);
            if (value7 == 0) {
                b2.v.b(item, activity, (android.view.View) null, item2, item3);
                return;
            }
            b2.v.b(item, activity, (android.view.View) null, item2, (a) null);
            return;
        }
        int value8 = (value & 8);
        if (value8 == 0) {
            b2.v.b(item, activity, (android.view.View) null, (a) null, item3);
            return;
        }
        b2.v.b(item, activity, (android.view.View) null, (a) null, (a) null);
    }
}
