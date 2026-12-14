package com.adguard.android.receiver;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public final class WidgetProvider extends AppWidgetProvider {
    public static final WidgetProvider$a c = new WidgetProvider$a((kotlin.jvm.internal.h) null);
    public static final C3.a d = new C3.a(C3.q.a.b(kotlin.jvm.internal.H.b(WidgetProvider.class)));
    public final e7.g a;
    public final e7.g b;

    public WidgetProvider() {
        v3.d initializer = v3.d.a;
        a = e7.h.b(new WidgetProvider$d((String) null));
        b = e7.h.b(new WidgetProvider$e((String) null));
    }

    public static final void a(WidgetProvider provider, Context context, String action) {
        provider.d(context, action);
    }

    public final m3.N b() {
        return (m3.N) b.getValue();
    }

    public final m1.b c() {
        return (m1.b) a.getValue();
    }

    public final synchronized void d(Context context, String action) {
        if (action != null) c().f(action);
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null) return;
        ComponentName component = intent == null ? null : intent.getComponent();
        if (component == null || !kotlin.jvm.internal.p.b(component.getClassName(), WidgetProvider.class.getName())) {
            d.debug("Received intent for wrong component");
            return;
        }
        super.onReceive(context, intent);
        b().getBackground().d(new WidgetProvider$b(this, context, intent));
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        kotlin.jvm.internal.p.g(context, "context");
        kotlin.jvm.internal.p.g(appWidgetManager, "appWidgetManager");
        kotlin.jvm.internal.p.g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        String ids = java.util.Arrays.toString(appWidgetIds);
        kotlin.jvm.internal.p.f(ids, "toString(...)");
        d.debug("onUpdate for widgets " + ids);
        b().getBackground().d(new WidgetProvider$c(this, context));
    }
}
