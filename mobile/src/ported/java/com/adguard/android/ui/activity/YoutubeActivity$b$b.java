package com.adguard.android.ui.activity;
import x3.t;
import i5.c;
import e7.E;
import e.l;
import K4.b;
import K4.a;

/** YoutubeActivity.kt */
public final class YoutubeActivity$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;
    public final com.adguard.android.ui.activity.YoutubeActivity i;

    public YoutubeActivity$b$b(int value, com.adguard.android.ui.activity.YoutubeActivity youtubeActivity) {
        super(2);
        this.e = value;
        this.i = youtubeActivity;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$button");
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        item.k(value);
        c item2 = item.j();
        int value2 = l.FF;
        item2.g(value2);
        android.content.Intent intent = new android.content.Intent("com.adguard.youtube.TOGGLE_PLAYBACK");
        com.adguard.android.ui.activity.YoutubeActivity youtubeActivity = this.i;
        String text = ((android.content.Context) youtubeActivity).getPackageName();
        android.content.Intent intent2 = intent.setPackage(text);
        ((b) item).h(intent2);
        int value3 = t.a(0x40000000);
        ((b) item).g(value3);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
