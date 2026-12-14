package com.adguard.android.ui.activity;

/** BackgroundLauncherActivity.kt */
public final class BackgroundLauncherActivity extends N1.t {
    public static final C3.n A;
    public static final com.adguard.android.ui.activity.BackgroundLauncherActivity$a z;
    public final e7.g v;
    public final e7.g w;
    public final e7.g x;
    public final e7.g y;

    static {
        com.adguard.android.ui.activity.BackgroundLauncherActivity$a item = new com.adguard.android.ui.activity.BackgroundLauncherActivity$a((kotlin.jvm.internal.h) null);
        z = item;
        C3.q item2 = C3.q.a;
        Class type = com.adguard.android.ui.activity.BackgroundLauncherActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        C3.n item3 = item2.b(kClass);
        A = item3;
    }

    public BackgroundLauncherActivity() {
        super("background-launcher");
        v3.d item = v3.d.a;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$c item2 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$c((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.v = item3;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$d item4 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$d((String) null);
        e7.g item5 = e7.h.b((t7.a) item4);
        this.w = item5;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$e item6 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$e((String) null);
        e7.g item7 = e7.h.b((t7.a) item6);
        this.x = item7;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$f item8 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$f((String) null);
        e7.g item9 = e7.h.b((t7.a) item8);
        this.y = item9;
    }

    private final m3.e B() {
        e7.g item = this.x;
        Object object = item.getValue();
        return (m3.e) object;
    }

    private final m3.N Q() {
        e7.g item = this.y;
        Object object = item.getValue();
        return (m3.N) object;
    }

    public void N() {
        if (getIntent().getBooleanExtra("START_PROTECTION_FROM_NOTIFICATION", false)) {
            A.info("Processing notification Connect button tap");
        } else if (getIntent().getBooleanExtra("START_PROTECTION_FROM_TILE", false)) {
            A.info("Processing Quick Settings tile tap");
        } else {
            A.warn("Unknown launch source");
            finish();
            return;
        }

        boolean waitForVpn = P().w3() == com.adguard.android.storage.RoutingMode.LocalVpn
                && !com.adguard.android.service.vpn.LocalVpnService.G.o(this);
        O().a(new C5.c(this));
        if (waitForVpn) {
            m3.h.b(B(), Q().getBackground(), 10_000L, new kotlin.reflect.KClass[] {
                    kotlin.jvm.internal.H.b(T0.j.class), kotlin.jvm.internal.H.b(T0.i.class)
            }, null, false, false, BackgroundLauncherActivity$b.e, null, 368, null);
        }
        finish();
    }

    public final T0.g O() {
        e7.g item = this.v;
        Object object = item.getValue();
        return (T0.g) object;
    }

    public final Y0.c P() {
        e7.g item = this.w;
        Object object = item.getValue();
        return (Y0.c) object;
    }
}
