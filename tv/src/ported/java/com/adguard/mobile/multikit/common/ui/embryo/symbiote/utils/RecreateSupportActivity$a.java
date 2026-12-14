package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$a {
    public RecreateSupportActivity$a() {}

    public RecreateSupportActivity$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final void a(android.app.Activity activity, p2.e bus) {
        kotlin.jvm.internal.p.f((Object) activity, "<this>");
        kotlin.jvm.internal.p.f((Object) bus, "bus");
        android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
        android.view.WindowManager windowManager = activity.getWindowManager();
        android.view.Display display = windowManager.getDefaultDisplay();
        display.getRealMetrics(displayMetrics);
        int value = displayMetrics.widthPixels;
        int value2 = displayMetrics.heightPixels;
        android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value, value2, config);
        kotlin.jvm.internal.p.e((Object) bitmap, "createBitmap(...)");
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        android.view.Window window = activity.getWindow();
        android.view.View view = window.getDecorView();
        view.draw(canvas);
        int value3 = l2.b.a;
        int value4 = B2.c.a((android.content.Context) activity, value3);
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b item = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b(bitmap, value4);
        Class type = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        bus.b((Object) kClass, (Object) item);
        activity.overridePendingTransition(0, 0);
        Class type2 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity.class;
        android.content.Intent intent = new android.content.Intent((android.content.Context) activity, type2);
        activity.startActivity(intent);
        activity.overridePendingTransition(0, 0);
        y2.d item2 = y2.d.a;
        Class type3 = p2.M.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type3);
        Object object = item2.f((Object) kClass2, (String) null);
        p2.M item3 = (p2.M) object;
        p2.O item4 = item3.getBackground();
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a item5 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a(bus, item3, activity);
        item4.a((B6.a) item5);
    }
}
