package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p163Q2.PlusStateViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p407m3.Threading;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I2.o, reason: use source file name */
/* JADX INFO: compiled from: BrowsingSecurityViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LI2/o;", "LQ2/b;", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "", "value", "e", "()Z", "g", "(Z)V", "browsingSecurityEnabled", "LX4/a;", "f", "()LX4/a;", "colorStrategy", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BrowsingSecurityViewModel extends PlusStateViewModel {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowsingSecurityViewModel(PlusManager plusManager, FilteringManager filteringManager, EventsManager eventsManager, Threading threading) {
        super(plusManager, eventsManager, threading);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6012e() {
        return this.filteringManager.mo16549j3();
    }

    /* JADX INFO: renamed from: f */
    public final ColorStrategy m6013f() {
        return ViewColorStrategyExtensions.m13529j(this.filteringManager.mo16549j3());
    }

    /* JADX INFO: renamed from: g */
    public final void m6014g(boolean z9) {
        this.filteringManager.mo16544i5(z9);
    }
}
