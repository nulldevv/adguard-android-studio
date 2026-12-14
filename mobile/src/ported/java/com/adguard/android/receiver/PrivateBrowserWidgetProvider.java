package com.adguard.android.receiver;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public final class PrivateBrowserWidgetProvider extends AppWidgetProvider {
    public static final PrivateBrowserWidgetProvider$a c = new PrivateBrowserWidgetProvider$a((kotlin.jvm.internal.h) null);
    public static final C3.a d = new C3.a(C3.q.a.b(kotlin.jvm.internal.H.b(PrivateBrowserWidgetProvider.class)));
    public final e7.g a;
    public final e7.g b;

    public PrivateBrowserWidgetProvider() {
        v3.d initializer = v3.d.a;
        a = e7.h.b(new PrivateBrowserWidgetProvider$d((String) null));
        b = e7.h.b(new PrivateBrowserWidgetProvider$e((String) null));
    }

    public static final void a(PrivateBrowserWidgetProvider provider, Context context) {
        provider.d(context);
    }

    public final O0.c b() {
        return (O0.c) a.getValue();
    }

    public final m3.N c() {
        return (m3.N) b.getValue();
    }

    public final synchronized void d(Context context) {
        W3.f.a.g(G2.c.a(context));
        b().a();
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null) return;
        ComponentName component = intent == null ? null : intent.getComponent();
        if (component == null || !kotlin.jvm.internal.p.b(component.getClassName(), PrivateBrowserWidgetProvider.class.getName())) {
            d.debug("Received intent for wrong component");
            return;
        }
        super.onReceive(context, intent);
        c().getBackground().d(new PrivateBrowserWidgetProvider$b(this, context));
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        kotlin.jvm.internal.p.g(context, "context");
        kotlin.jvm.internal.p.g(appWidgetManager, "appWidgetManager");
        kotlin.jvm.internal.p.g(appWidgetIds, "appWidgetIds");
        c().getBackground().d(new PrivateBrowserWidgetProvider$c(this, context));
    }
}
