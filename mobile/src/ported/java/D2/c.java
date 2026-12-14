package D2;

/** MobileThemeChange.kt */
public final class c {
    private c() {}

    public static final boolean a(com.adguard.android.storage.Theme theme, boolean flag, com.adguard.android.storage.Theme theme2, boolean flag2) {
        int value = D2.e.d(theme, flag, (t7.a) null, 4, (Object) null);
        int value2 = D2.e.d(theme2, flag2, (t7.a) null, 4, (Object) null);
        if (value != value2) {
            return false;
        }
        Integer integer = D2.e.b(theme, (t7.a) null, 2, (Object) null);
        Integer integer2 = D2.e.b(theme2, (t7.a) null, 2, (Object) null);
        boolean flag3 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public static final void b(android.app.Activity activity, com.adguard.android.storage.Theme theme, boolean flag, com.adguard.android.storage.Theme oldTheme, boolean flag2, m3.e bus, java.util.HashSet hashSet, t7.a item) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.g((Object) theme, "theme");
        kotlin.jvm.internal.p.g((Object) oldTheme, "oldTheme");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        boolean flag3 = D2.c.a(theme, flag, oldTheme, flag2);
        if (!flag3) {
            android.view.Window window = activity.getWindow();
            android.view.View view = window.getDecorView();
            kotlin.jvm.internal.p.f((Object) view, "getDecorView(...)");
            int value = view.getMeasuredWidth();
            int value2 = view.getMeasuredHeight();
            android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value, value2, config);
            kotlin.jvm.internal.p.f((Object) bitmap, "createBitmap(...)");
            android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
            view.draw(canvas);
            int value3 = D2.e.d(theme, flag, (t7.a) null, 4, (Object) null);
            D2.k.a((android.content.Context) activity, value3);
            D2.g item2 = new D2.g(bitmap);
            Class type = D2.g.class;
            kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
            bus.a((Object) kClass, (Object) item2);
            activity.overridePendingTransition(0, 0);
            Class type2 = com.adguard.android.ui.activity.ChangeThemeSupportActivity.class;
            android.content.Intent intent = new android.content.Intent((android.content.Context) activity, type2);
            if (hashSet == null) {
                activity.startActivity(intent);
                activity.overridePendingTransition(0, 0);
                v3.d item3 = v3.d.a;
                Class type3 = m3.N.class;
                kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type3);
                Object object = item3.f((Object) kClass2, (String) null);
                m3.N item4 = (m3.N) object;
                m3.P item5 = item4.getBackground();
                D2.c$a item6 = new D2.c$a(bus, item5, activity, item);
                item5.d((t7.a) item6);
                return;
            }
            intent.putExtra("animations", (java.io.Serializable) hashSet);
            activity.startActivity(intent);
            activity.overridePendingTransition(0, 0);
            v3.d item7 = v3.d.a;
            Class type4 = m3.N.class;
            kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type4);
            Object object2 = item7.f((Object) kClass3, (String) null);
            m3.N item8 = (m3.N) object2;
            m3.P item9 = item8.getBackground();
            D2.c$a item10 = new D2.c$a(bus, item9, activity, item);
            item9.d((t7.a) item10);
            return;
        }
    }

    public static void c(android.app.Activity activity, com.adguard.android.storage.Theme theme, boolean flag, com.adguard.android.storage.Theme theme2, boolean flag2, m3.e item, java.util.HashSet hashSet, t7.a item2, int value, Object object) {
        int value2 = (value & 32);
        if (value2 == 0) {
            int value3 = (value & 64);
            if (value3 == 0) {
                D2.c.b(activity, theme, flag, theme2, flag2, item, hashSet, item2);
                return;
            }
            D2.c.b(activity, theme, flag, theme2, flag2, item, hashSet, (t7.a) null);
            return;
        }
        int value4 = (value & 64);
        if (value4 == 0) {
            D2.c.b(activity, theme, flag, theme2, flag2, item, (java.util.HashSet) null, item2);
            return;
        }
        D2.c.b(activity, theme, flag, theme2, flag2, item, (java.util.HashSet) null, (t7.a) null);
    }
}
