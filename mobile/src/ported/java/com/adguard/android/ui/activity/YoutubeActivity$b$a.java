package com.adguard.android.ui.activity;

/** YoutubeActivity.kt */
public final class YoutubeActivity$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;

    public YoutubeActivity$b$a(android.content.Context context) {
        super(2);
        this.e = context;
    }

    public final void a(K4.b item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.g((Object) it, "it");
        android.content.Context context = this.e;
        Class type = com.adguard.android.ui.activity.YoutubeActivity.class;
        android.content.Intent intent = new android.content.Intent(context, type);
        android.content.Intent intent2 = intent.setFlags(0x24000000);
        item.h(intent2);
        int value = x3.t.a(0x8000000);
        item.g(value);
    }

    public Object invoke(Object object, Object object2) {
        K4.b item = (K4.b) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
