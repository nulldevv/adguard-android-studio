package p349k;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import p000A.ExtensionsManager3;
import p138P2.UpdateState;
import p289e.C5315j;
import p291e1.UpdateManager2;
import p376m6.Unit;
import p386n6.Collections5;
import p469w.DnsFilteringManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k.d, reason: use source file name */
/* JADX INFO: compiled from: UpdatesAutomatableModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m19802d2 = {"Lk/d;", "Lk/a$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le1/d;", "updateManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lk/b;", "automationManager", "Lw/b;", "dnsFilteringManager", "LA/f;", "extensionsManager", "<init>", "(Landroid/content/Context;Le1/d;Lcom/adguard/android/management/filtering/a;Lk/b;Lw/b;LA/f;)V", "", "c", "()Ljava/lang/String;", "updateId", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Le1/d;", "getUpdateManager", "()Le1/d;", "Lcom/adguard/android/management/filtering/a;", "getFilteringManager", "()Lcom/adguard/android/management/filtering/a;", "Lk/b;", "getAutomationManager", "()Lk/b;", "e", "Lw/b;", "getDnsFilteringManager", "()Lw/b;", "f", "LA/f;", "getExtensionsManager", "()LA/f;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UpdatesAutomatableModule implements AutomatableModule.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ExtensionsManager3 extensionsManager;

    /* JADX INFO: renamed from: k.d$a */
    /* JADX INFO: compiled from: UpdatesAutomatableModule.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CountDownLatch f16534e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CountDownLatch countDownLatch) {
            super(1);
            this.f16534e = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public final void m19182a(UpdateState it) {
            Intrinsics.m19859f(it, "it");
            if (it instanceof UpdateState.a) {
                this.f16534e.countDown();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m19182a(updateState);
            return Unit.f18551a;
        }
    }

    public UpdatesAutomatableModule(Context context, UpdateManager2 updateManager, FilteringManager filteringManager, AutomationManager automationManager, DnsFilteringManager dnsFilteringManager, ExtensionsManager3 extensionsManager) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(updateManager, "updateManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(automationManager, "automationManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(extensionsManager, "extensionsManager");
        this.context = context;
        this.updateManager = updateManager;
        this.filteringManager = filteringManager;
        this.automationManager = automationManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.extensionsManager = extensionsManager;
        automationManager.mo19170T0("update", this);
    }

    @Override // p349k.AutomatableModule.b
    /* JADX INFO: renamed from: c */
    public String mo4467c() throws InterruptedException {
        List listM22330r = Collections5.m22330r((this.updateManager.m5074a("dns-filters") && this.dnsFilteringManager.mo25503l0() && this.dnsFilteringManager.mo25492R()) ? "dns-filters" : null, (this.updateManager.m5074a("filters") && this.filteringManager.mo10495p1()) ? "filters" : null, (this.updateManager.m5074a("userscripts") && this.extensionsManager.mo34A() && (this.extensionsManager.mo35I0().isEmpty() ^ true)) ? "userscripts" : null, (this.updateManager.m5074a("safebrowsing") && this.filteringManager.mo10494m0()) ? "safebrowsing" : null, this.updateManager.m5074a("application") ? "application" : null);
        Iterator it = listM22330r.iterator();
        while (it.hasNext()) {
            m19181d((String) it.next());
        }
        String string = this.context.getString(listM22330r.size() != 0 ? C5315j.f12799x : C5315j.f12745o);
        Intrinsics.m19858e(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final void m19181d(String updateId) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.updateManager.m5076c(updateId, new a(countDownLatch));
        countDownLatch.await();
    }
}
