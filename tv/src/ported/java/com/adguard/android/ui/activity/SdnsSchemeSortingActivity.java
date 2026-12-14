package com.adguard.android.ui.activity;

/** SdnsSchemeSortingActivity.kt */
public final class SdnsSchemeSortingActivity extends C1.g {
    public static final com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a x;
    public static final F2.a y;
    public final m6.g v;
    public final m6.g w;

    static {
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a item = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$a((kotlin.jvm.internal.h) null);
        x = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        F2.a item4 = new F2.a(item3);
        y = item4;
    }

    public SdnsSchemeSortingActivity() {
        super("sdns-scheme-routing-activity");
        y2.d item = y2.d.a;
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b item2 = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$b((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.v = item3;
        com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c item4 = new com.adguard.android.ui.activity.SdnsSchemeSortingActivity$c((String) null);
        m6.g item5 = m6.h.a((B6.a) item4);
        this.w = item5;
    }

    private final Q1.f G() {
        m6.g item = this.w;
        Object object = item.getValue();
        return (Q1.f) object;
    }

    private final U0.a H() {
        m6.g item = this.v;
        Object object = item.getValue();
        return (U0.a) object;
    }

    private final void J() {
        F2.a item = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
        item.warn("Onboarding don\'t shown, navigate to splash activity");
        c4.f item2 = c4.f.a;
        android.content.Intent intent = this.getIntent();
        android.net.Uri uri = intent.getData();
        Class type = com.adguard.android.ui.activity.SplashActivity.class;
        c4.f.i(item2, (android.content.Context) this, type, (android.os.Bundle) null, (android.content.Intent) null, uri, 0x4000000, 8, (Object) null);
    }

    public void F() {
        this.I();
        this.finish();
    }

    public final void I() {
        android.content.Intent intent = this.getIntent();
        android.net.Uri uri = intent.getData();
        if (uri != null) {
            U0.a item = this.H();
            boolean flag = item.e1();
            if (flag) {
                String text = uri.toString();
                kotlin.jvm.internal.p.e((Object) text, "toString(...)");
                boolean flag2 = V7.o.I(text, "sdns://", true);
                if (!flag2) {
                    F2.a item2 = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unknown data type received via intent: ");
                    stringBuilder.append(text);
                    String text2 = stringBuilder.toString();
                    item2.warn(text2);
                    return;
                }
                Q1.f item3 = this.G();
                Q1.c$d item4 = new Q1.c$d(text);
                F2.a item5 = com.adguard.android.ui.activity.SdnsSchemeSortingActivity.y;
                Q1.e.a(item3, (android.content.Context) this, (Q1.c) item4, uri, 0x4000000, (F2.n) item5);
                return;
            }
            this.J();
            return;
        }
    }
}
