package com.adguard.android.ui.activity;

/** SdnsSchemeSortingActivity.kt */
public final class SdnsSchemeSortingActivity extends N1.t {
    public static final com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a x;
    public static final C3.a y;
    public final e7.g v;
    public final e7.g w;

    static {
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a item = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a((kotlin.jvm.internal.h) null);
        x = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        C3.a item4 = new C3.a(item3);
        y = item4;
    }

    public SdnsSchemeSortingActivity() {
        super("sdns-scheme-routing-activity");
        v3.d item = v3.d.a;
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b item2 = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.v = item3;
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c item4 = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c((String) null);
        e7.g item5 = e7.h.b((t7.a) item4);
        this.w = item5;
    }

    private final y2.f O() {
        e7.g item = this.w;
        Object object = item.getValue();
        return (y2.f) object;
    }

    private final a1.a P() {
        e7.g item = this.v;
        Object object = item.getValue();
        return (a1.a) object;
    }

    private final void Q() {
        android.content.Intent intent = this.getIntent();
        android.net.Uri uri = intent.getData();
        if (uri != null) {
            a1.a item = this.P();
            boolean flag = item.r7();
            if (flag) {
                String text = uri.toString();
                kotlin.jvm.internal.p.f((Object) text, "toString(...)");
                boolean flag2 = N8.o.I(text, "sdns://", true);
                if (!flag2) {
                    C3.a item2 = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown data type received via intent: ");
                    stringBuilder.append(text);
                    String text2 = stringBuilder.toString();
                    item2.warn(text2);
                    return;
                }
                y2.f item3 = this.O();
                y2.c$d item4 = new y2.c$d(text);
                C3.a item5 = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
                y2.e.a(item3, (android.content.Context) this, (y2.c) item4, uri, 0x4000000, (C3.n) item5);
                return;
            }
            this.R();
            return;
        }
    }

    private final void R() {
        C3.a item = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
        item.warn("Onboarding don\'t shown, navigate to splash activity");
        g5.k item2 = g5.k.a;
        android.content.Intent intent = this.getIntent();
        android.net.Uri uri = intent.getData();
        Class type = com.adguard.android.ui.activity.SplashActivity.class;
        g5.k.x(item2, (android.content.Context) this, type, (android.os.Bundle) null, (android.content.Intent) null, uri, 0x4000000, 8, (Object) null);
    }

    public void N() {
        this.Q();
        this.finish();
    }
}
