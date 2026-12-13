package p042E1;

import java.util.Set;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.d, reason: use source file name */
/* JADX INFO: compiled from: ConflictCaseSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R:\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LE1/d;", "LE1/c;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "", "value", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "(Ljava/util/Set;)V", "shownNotificationUniqueIds", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConflictCaseSettingsStorageImpl implements ConflictCaseSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Set<String> shownNotificationUniqueIds;

    public ConflictCaseSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.ConflictCaseSettingsStorage
    /* JADX INFO: renamed from: a */
    public Set<String> mo2529a() {
        return this.prefsAdapter.mo9379a(StorageKey2.ShownAppConflictNotifications, this.shownNotificationUniqueIds);
    }

    @Override // p042E1.ConflictCaseSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo2530b(Set<String> set) {
        this.prefsAdapter.mo9393o(StorageKey2.ShownAppConflictNotifications, set);
    }
}
