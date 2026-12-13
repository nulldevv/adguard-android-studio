package p209X1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p037E0.PlusManager;
import p111M2.EventsManager;
import p218Y1.PlusStateViewModel;
import p402p2.Threading;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X1.a, reason: use source file name */
/* JADX INFO: compiled from: BrowsingSecurityViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LX1/a;", "LY1/b;", "LE0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LM2/s;", "eventsManager", "Lp2/M;", "threading", "<init>", "(LE0/a;Lcom/adguard/android/management/filtering/a;LM2/s;Lp2/M;)V", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "", "value", "a", "()Z", "b", "(Z)V", "browsingSecurityEnabled", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BrowsingSecurityViewModel extends PlusStateViewModel {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowsingSecurityViewModel(PlusManager plusManager, FilteringManager filteringManager, EventsManager eventsManager, Threading threading) {
        super(plusManager, eventsManager, threading);
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(eventsManager, "eventsManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7464a() {
        return this.filteringManager.mo10494m0();
    }

    /* JADX INFO: renamed from: b */
    public final void m7465b(boolean z9) {
        this.filteringManager.mo10475F0(z9);
    }
}
