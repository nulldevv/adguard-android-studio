package com.adguard.android.receiver;

/** WidgetProvider.kt */
public final class WidgetProvider$c extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.receiver.WidgetProvider e;
    public final android.content.Context i;

    public WidgetProvider$c(com.adguard.android.receiver.WidgetProvider widgetProvider, android.content.Context context) {
        super(0);
        this.e = widgetProvider;
        this.i = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.receiver.WidgetProvider widgetProvider = this.e;
        android.content.Context context = this.i;
        com.adguard.android.receiver.WidgetProvider.a(widgetProvider, context, "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS");
    }
}
