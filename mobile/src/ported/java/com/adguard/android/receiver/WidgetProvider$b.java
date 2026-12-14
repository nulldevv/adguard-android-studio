package com.adguard.android.receiver;

/** WidgetProvider.kt */
public final class WidgetProvider$b extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.receiver.WidgetProvider e;
    public final android.content.Context i;
    public final android.content.Intent j;

    public WidgetProvider$b(com.adguard.android.receiver.WidgetProvider widgetProvider, android.content.Context context, android.content.Intent intent) {
        super(0);
        this.e = widgetProvider;
        this.i = context;
        this.j = intent;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.receiver.WidgetProvider widgetProvider = this.e;
        android.content.Context context = this.i;
        android.content.Intent intent = this.j;
        String text = intent.getAction();
        com.adguard.android.receiver.WidgetProvider.a(widgetProvider, context, text);
    }
}
