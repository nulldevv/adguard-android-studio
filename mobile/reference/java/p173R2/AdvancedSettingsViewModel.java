package p173R2;

import p094J3.EventsManager;
import p407m3.Bus;
import p407m3.Threading;
import p554I2.CatalogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.AdvancedSettingsCatalog;
import p570o2.CatalogStore;

/* JADX INFO: renamed from: R2.a, reason: use source file name */
/* JADX INFO: compiled from: AdvancedSettingsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LR2/a;", "LI2/p;", "Lo2/c;", "catalog", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(Lo2/c;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdvancedSettingsViewModel extends CatalogViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedSettingsViewModel(AdvancedSettingsCatalog catalog, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "advanced-settings-view-model", catalog, threading);
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
    }
}
