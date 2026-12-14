package io.sentry.android.replay;

/** ScreenshotRecorder.kt */
public final class s$a {
    public s$a() {}

    public s$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final int a(int value) {
        int value2 = (value % 16);
        if (value2 > 8) {
            int value3 = (16 - value2);
            return (value + value3);
        }
        int value4 = (value - value2);
        return value4;
    }

    public final io.sentry.android.replay.s b(android.content.Context context, io.sentry.s2 sessionReplay) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) sessionReplay, "sessionReplay");
        Object object = context.getSystemService("window");
        kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type android.view.WindowManager");
        android.view.WindowManager windowManager = (android.view.WindowManager) object;
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 30) {
            android.graphics.Point point = new android.graphics.Point();
            android.view.Display display = windowManager.getDefaultDisplay();
            display.getRealSize(point);
            int value2 = point.x;
            int value3 = point.y;
            android.graphics.Rect rect = new android.graphics.Rect(0, 0, value2, value3);
            kotlin.jvm.internal.p.f((Object) rect, "if (VERSION.SDK_INT >= V\u2026enBounds.y)\n            }");
            int value4 = rect.height();
            float value5 = (float) value4;
            android.content.res.Resources resources = context.getResources();
            android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            float value6 = displayMetrics.density;
            float value7 = (value5 / value6);
            io.sentry.s2$a item = sessionReplay.h();
            float value8 = item.sizeScale;
            float value9 = (value7 * value8);
            int value10 = v7.a.d(value9);
            int value11 = this.a(value10);
            Integer integer = Integer.valueOf(value11);
            int value12 = rect.width();
            float value13 = (float) value12;
            android.content.res.Resources resources2 = context.getResources();
            android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
            float value14 = displayMetrics2.density;
            float value15 = (value13 / value14);
            io.sentry.s2$a item2 = sessionReplay.h();
            float value16 = item2.sizeScale;
            float value17 = (value15 * value16);
            int value18 = v7.a.d(value17);
            int value19 = this.a(value18);
            Integer integer2 = Integer.valueOf(value19);
            e7.n item3 = e7.t.a((Object) integer, (Object) integer2);
            Object object2 = item3.a();
            Number number = (Number) object2;
            int value20 = number.intValue();
            Object object3 = item3.b();
            Number number2 = (Number) object3;
            int value21 = number2.intValue();
            float value22 = (float) value21;
            int value23 = rect.width();
            float value24 = (float) value23;
            float value25 = (value22 / value24);
            float value26 = (float) value20;
            int value27 = rect.height();
            float value28 = (float) value27;
            float value29 = (value26 / value28);
            int value30 = sessionReplay.d();
            io.sentry.s2$a item4 = sessionReplay.h();
            int value31 = item4.bitRate;
            io.sentry.android.replay.s item5 = new io.sentry.android.replay.s(value21, value20, value25, value29, value30, value31);
            return item5;
        }
        android.view.WindowMetrics windowMetrics = androidx.window.layout.c.a(windowManager);
        android.graphics.Rect rect2 = androidx.window.layout.b.a(windowMetrics);
        kotlin.jvm.internal.p.f((Object) rect2, "if (VERSION.SDK_INT >= V\u2026enBounds.y)\n            }");
        int value32 = rect2.height();
        float value33 = (float) value32;
        android.content.res.Resources resources3 = context.getResources();
        android.util.DisplayMetrics displayMetrics3 = resources3.getDisplayMetrics();
        float value34 = displayMetrics3.density;
        float value35 = (value33 / value34);
        io.sentry.s2$a item6 = sessionReplay.h();
        float value36 = item6.sizeScale;
        float value37 = (value35 * value36);
        int value38 = v7.a.d(value37);
        int value39 = this.a(value38);
        Integer integer3 = Integer.valueOf(value39);
        int value40 = rect2.width();
        float value41 = (float) value40;
        android.content.res.Resources resources4 = context.getResources();
        android.util.DisplayMetrics displayMetrics4 = resources4.getDisplayMetrics();
        float value42 = displayMetrics4.density;
        float value43 = (value41 / value42);
        io.sentry.s2$a item7 = sessionReplay.h();
        float value44 = item7.sizeScale;
        float value45 = (value43 * value44);
        int value46 = v7.a.d(value45);
        int value47 = this.a(value46);
        Integer integer4 = Integer.valueOf(value47);
        e7.n item8 = e7.t.a((Object) integer3, (Object) integer4);
        Object object4 = item8.a();
        Number number3 = (Number) object4;
        int value48 = number3.intValue();
        Object object5 = item8.b();
        Number number4 = (Number) object5;
        int value49 = number4.intValue();
        float value50 = (float) value49;
        int value51 = rect2.width();
        float value52 = (float) value51;
        float value53 = (value50 / value52);
        float value54 = (float) value48;
        int value55 = rect2.height();
        float value56 = (float) value55;
        float value57 = (value54 / value56);
        int value58 = sessionReplay.d();
        io.sentry.s2$a item9 = sessionReplay.h();
        int value59 = item9.bitRate;
        io.sentry.android.replay.s item10 = new io.sentry.android.replay.s(value49, value48, value53, value57, value58, value59);
        return item10;
    }
}
