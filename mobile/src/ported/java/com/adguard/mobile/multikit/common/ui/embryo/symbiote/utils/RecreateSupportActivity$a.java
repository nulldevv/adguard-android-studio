package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$a {
    public RecreateSupportActivity$a() {}

    public RecreateSupportActivity$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final void a(android.app.Activity activity, m3.e bus) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
        android.view.WindowManager windowManager = activity.getWindowManager();
        android.view.Display display = windowManager.getDefaultDisplay();
        display.getRealMetrics(displayMetrics);
        int value = displayMetrics.widthPixels;
        int value2 = displayMetrics.heightPixels;
        android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value, value2, config);
        kotlin.jvm.internal.p.f((Object) bitmap, "createBitmap(...)");
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        android.view.Window window = activity.getWindow();
        android.view.View view = window.getDecorView();
        view.draw(canvas);
        int value3 = i3.b.a;
        int value4 = y3.c.a((android.content.Context) activity, value3);
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b item = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b(bitmap, value4);
        Class type = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        bus.a((Object) kClass, (Object) item);
        activity.overridePendingTransition(0, 0);
        Class type2 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity.class;
        android.content.Intent intent = new android.content.Intent((android.content.Context) activity, type2);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        v3.d item2 = v3.d.a;
        Class type3 = m3.N.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type3);
        Object object = item2.f((Object) kClass2, (String) null);
        m3.N item3 = (m3.N) object;
        m3.P item4 = item3.getBackground();
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a item5 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a(bus, item3, activity);
        item4.d((t7.a) item5);
    }
}
