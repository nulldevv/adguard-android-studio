package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity */
public final class FiltersSubscriptionSchemeSortingActivity {
    /** Lcom/adguard/android/ui/activity/FiltersSubscriptionSchemeSortingActivity$a; */
    public static Object v;
    /** Ljava/util/regex/Pattern; */
    public static Object w;
    /** Ljava/util/regex/Pattern; */
    public static Object x;
    /** LC3/n; */
    public static Object y;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.v = o0;
        o0 = "^(?:abp|adg):subscribe(.*)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.w = o0;
        o0 = "^(?:http|https)://subscribe\\.adblockplus\\.org/([^&]+).*";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.x = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.y = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "filters-subscription-scheme-sorting-activity";
        ((api.N1.t) self).$init(o0);
        return;
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        ((api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity) self).O();
        ((api.android.app.Activity) self).finish();
        return;
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o0 = ((api.android.content.Intent) o0).getData();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.android.net.Uri) o0).$toString();
                    o2 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    o1 = ((api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity) self).P(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.android.content.Intent.$allocate();
                    o2 = api.com.adguard.android.ui.activity.AdGuardSchemeSortingActivity.class;
                    ((api.android.content.Intent) o0).$init(self, o2);
                    o1 = api.android.net.Uri.parse(o1);
                    o0 = ((api.android.content.Intent) o0).setData(o1);
                    o1 = "setData(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.android.content.Context) self).startActivity(o0);
                    block = 5; continue;
                case 4:
                    o1 = api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.y;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to match scheme for url: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).error(o0);
                case 5:
                    return;
            }
        }
    }

    /** P(Ljava/lang/String;)Ljava/lang/String; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.x;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    o1 = "matcher(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o2 = api.com.adguard.android.ui.activity.FiltersSubscriptionSchemeSortingActivity.w;
                    arg1 = ((api.java.util.regex.Pattern) o2).matcher(arg1);
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    i1 = ((api.java.util.regex.Matcher) o0).matches();
                    o2 = "adguard:subscribe";
                    i3 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.regex.Matcher) o0).group(i3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 5; continue;
                case 2:
                    i0 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }
}
