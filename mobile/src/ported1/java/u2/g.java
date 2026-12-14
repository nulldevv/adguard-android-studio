package u2;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt */
public final class g {
    private g() {}

    public static final String a(p0.a item, p1.d item2) {
        return u2.g.c(item, item2);
    }

    public static final String b(p0.a item, p1.d item2) {
        return u2.g.d(item, item2);
    }

    public static final String c(p0.a item, p1.d item2) {
        int value = item2.b();
        q1.a item3 = item.P0(value);
        if (item3 == null) {
            p1.a item4 = item2.a();
            return item4.a();
        }
        String text = item3.a();
        if (text == null) {
            p1.a item5 = item2.a();
            return item5.a();
        }
        return text;
    }

    public static final String d(p0.a item, p1.d item2) {
        return t2.a.d(item, item2);
    }

    public static final void e(u2.f item, C5.c item2, java.util.List list, String text, p0.a item3, android.view.View view, t7.a item4, t7.a item5, t7.a item6) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) item2, "activityHolder");
        kotlin.jvm.internal.p.g((Object) list, "annoyanceFilters");
        kotlin.jvm.internal.p.g((Object) text, "filterPolicyLink");
        kotlin.jvm.internal.p.g((Object) item3, "localizationManager");
        kotlin.jvm.internal.p.g((Object) view, "sourceView");
        kotlin.jvm.internal.p.g((Object) item4, "onDeclined");
        kotlin.jvm.internal.p.g((Object) item5, "onDismiss");
        kotlin.jvm.internal.p.g((Object) item6, "onEnabledButtonTapped");
        Object object = item2.a();
        android.app.Activity activity = (android.app.Activity) object;
        if (activity != null) {
            kotlin.jvm.internal.D item7 = new kotlin.jvm.internal.D();
            u2.g$c item8 = new u2.g$c(list, text, item3, item7, item6, item4, item5);
            C4.c.b(activity, "annoyance_filters_consent", (y4.f) null, view, (kotlin.jvm.functions.Function1) item8, 4, (Object) null);
            return;
        }
    }

    public static void f(u2.f item, C5.c item2, java.util.List list, String text, p0.a item3, android.view.View view, t7.a item4, t7.a item5, t7.a item6, int value, Object object) {
        int value2 = (value & 32);
        if (value2 == 0) {
            int value3 = (value & 64);
            if (value3 == 0) {
                u2.g.e(item, item2, list, text, item3, view, item4, item5, item6);
                return;
            }
            u2.g$b item7 = u2.g$b.e;
            u2.g.e(item, item2, list, text, item3, view, item4, (t7.a) item7, item6);
            return;
        }
        u2.g$a item8 = u2.g$a.e;
        int value4 = (value & 64);
        if (value4 == 0) {
            u2.g.e(item, item2, list, text, item3, view, (t7.a) item8, item5, item6);
            return;
        }
        u2.g$b item9 = u2.g$b.e;
        u2.g.e(item, item2, list, text, item3, view, (t7.a) item8, (t7.a) item9, item6);
    }
}
