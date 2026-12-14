package I2;
import j1.c;
import M5.a;
import J3.t;
import J.q;
import J.i;
import D1.h;

/** HttpsSaveCaViewModel.kt */
public final class J extends a {
    public final i b;
    public final h c;
    public final c d;

    public J(i httpsFilteringManager, h links, c uiSettingsManager, t eventsManager) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) httpsFilteringManager, "httpsFilteringManager");
        kotlin.jvm.internal.p.g((Object) links, "links");
        kotlin.jvm.internal.p.g((Object) uiSettingsManager, "uiSettingsManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        this.b = httpsFilteringManager;
        this.c = links;
        this.d = uiSettingsManager;
    }

    public final void c(android.net.Uri uri, q certType) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        kotlin.jvm.internal.p.g((Object) certType, "certType");
        i item = this.b;
        item.E8(uri, certType);
    }

    public final String d(q certType) {
        kotlin.jvm.internal.p.g((Object) certType, "certType");
        i item = this.b;
        return item.K5(certType);
    }

    public final String e() {
        h item = this.c;
        return item.e0();
    }

    public final void f() {
        c item = this.d;
        java.util.List list = item.z1();
        com.adguard.android.model.Card card = com.adguard.android.model.Card.HttpsFiltering;
        java.util.List list2 = f7.q.I0((java.util.Collection) list, (Object) card);
        item.H0(list2);
    }
}
