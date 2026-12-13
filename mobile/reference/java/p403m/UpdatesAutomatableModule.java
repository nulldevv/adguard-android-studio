package p403m;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import p020C.ExtensionsManager;
import p124M3.UpdateState;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p383k1.UpdateManager2;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m.d, reason: use source file name */
/* JADX INFO: compiled from: UpdatesAutomatableModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m34209d2 = {"Lm/d;", "Lm/a$b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lk1/d;", "updateManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lm/b;", "automationManager", "Ly/c;", "dnsFilteringManager", "LC/d;", "extensionsManager", "<init>", "(Landroid/content/Context;Lk1/d;Lcom/adguard/android/management/filtering/a;Lm/b;Ly/c;LC/d;)V", "", "c", "()Ljava/lang/String;", "updateId", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Lk1/d;", "getUpdateManager", "()Lk1/d;", "Lcom/adguard/android/management/filtering/a;", "getFilteringManager", "()Lcom/adguard/android/management/filtering/a;", "Lm/b;", "getAutomationManager", "()Lm/b;", "e", "Ly/c;", "getDnsFilteringManager", "()Ly/c;", "f", "LC/d;", "getExtensionsManager", "()LC/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: m.d$a */
    /* JADX INFO: compiled from: UpdatesAutomatableModule.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CountDownLatch f37184e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CountDownLatch countDownLatch) {
            super(1);
            this.f37184e = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public final void m34851a(UpdateState it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof UpdateState.a) {
                this.f37184e.countDown();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m34851a(updateState);
            return Unit.f31232a;
        }
    }

    public UpdatesAutomatableModule(Context context, UpdateManager2 updateManager, FilteringManager filteringManager, AutomationManager automationManager, DnsFilteringManager dnsFilteringManager, ExtensionsManager extensionsManager) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(updateManager, "updateManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        this.context = context;
        this.updateManager = updateManager;
        this.filteringManager = filteringManager;
        this.automationManager = automationManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.extensionsManager = extensionsManager;
        automationManager.mo34837K9("update", this);
    }

    @Override // p403m.AutomatableModule.b
    /* JADX INFO: renamed from: c */
    public String mo11371c() throws InterruptedException {
        List listM28629r = Collections4.m28629r((this.updateManager.m7848a("dns-filters") && this.dnsFilteringManager.mo40103i3() && this.dnsFilteringManager.mo40089d2()) ? "dns-filters" : null, (this.updateManager.m7848a("filters") && this.filteringManager.mo16534f8()) ? "filters" : null, (this.updateManager.m7848a("userscripts") && this.extensionsManager.mo1038V0() && (this.extensionsManager.mo1046z5().isEmpty() ^ true)) ? "userscripts" : null, (this.updateManager.m7848a("safebrowsing") && this.filteringManager.mo16549j3()) ? "safebrowsing" : null, this.updateManager.m7848a("application") ? "application" : null);
        Iterator it = listM28629r.iterator();
        while (it.hasNext()) {
            m34850d((String) it.next());
        }
        String string = this.context.getString(listM28629r.size() != 0 ? C7996l.f29470W3 : C7996l.f29092N3);
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: d */
    public final void m34850d(String updateId) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.updateManager.m7850c(updateId, new a(countDownLatch));
        countDownLatch.await();
    }
}
