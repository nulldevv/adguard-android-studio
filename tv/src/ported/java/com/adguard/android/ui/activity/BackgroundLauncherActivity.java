package com.adguard.android.ui.activity;

/** BackgroundLauncherActivity.kt */
public final class BackgroundLauncherActivity extends C1.g {
    public static final F2.n A;
    public static final com.adguard.android.ui.activity.BackgroundLauncherActivity$a z;
    public final m6.g v;
    public final m6.g w;
    public final m6.g x;
    public final m6.g y;

    static {
        com.adguard.android.ui.activity.BackgroundLauncherActivity$a item = new com.adguard.android.ui.activity.BackgroundLauncherActivity$a((kotlin.jvm.internal.h) null);
        z = item;
        F2.q item2 = F2.q.a;
        Class type = com.adguard.android.ui.activity.BackgroundLauncherActivity.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        A = item3;
    }

    public BackgroundLauncherActivity() {
        super("background-launcher");
        y2.d item = y2.d.a;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$c item2 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$c((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.v = item3;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$d item4 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$d((String) null);
        m6.g item5 = m6.h.a((B6.a) item4);
        this.w = item5;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$e item6 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$e((String) null);
        m6.g item7 = m6.h.a((B6.a) item6);
        this.x = item7;
        com.adguard.android.ui.activity.BackgroundLauncherActivity$f item8 = new com.adguard.android.ui.activity.BackgroundLauncherActivity$f((String) null);
        m6.g item9 = m6.h.a((B6.a) item8);
        this.y = item9;
    }

    private final p2.M I() {
        m6.g item = this.y;
        Object object = item.getValue();
        return (p2.M) object;
    }

    public void F() {
        if (getIntent().getBooleanExtra("START_PROTECTION_FROM_NOTIFICATION", false)) {
            A.info("Processing notification Connect button tap");
        } else if (getIntent().getBooleanExtra("START_PROTECTION_FROM_TILE", false)) {
            A.info("Processing Quick Settings tile tap");
        } else {
            A.warn("Unknown launch source");
            finish();
            return;
        }

        boolean waitForVpn = H().q0() == com.adguard.android.storage.RoutingMode.LocalVpn
                && !com.adguard.android.service.vpn.LocalVpnService.G.o(this);
        G().b(new y4.c(this));
        if (waitForVpn) {
            p2.g.b(u(), I().getBackground(), 10_000L, new kotlin.reflect.KClass[] {
                    kotlin.jvm.internal.G.b(N0.j.class), kotlin.jvm.internal.G.b(N0.i.class)
            }, null, false, false, BackgroundLauncherActivity$b.e, null, 368, null);
        }
        finish();
    }

    public final N0.g G() {
        m6.g item = this.v;
        Object object = item.getValue();
        return (N0.g) object;
    }

    public final S0.a H() {
        m6.g item = this.w;
        Object object = item.getValue();
        return (S0.a) object;
    }

    public final p2.e u() {
        m6.g item = this.x;
        Object object = item.getValue();
        return (p2.e) object;
    }
}
