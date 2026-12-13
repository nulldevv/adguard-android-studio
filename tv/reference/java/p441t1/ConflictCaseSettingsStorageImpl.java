package p441t1;

import java.util.Set;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.d, reason: use source file name */
/* JADX INFO: compiled from: ConflictCaseSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R:\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lt1/d;", "Lt1/c;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "", "value", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "(Ljava/util/Set;)V", "shownNotificationUniqueIds", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConflictCaseSettingsStorageImpl implements ConflictCaseSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Set<String> shownNotificationUniqueIds;

    public ConflictCaseSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.ConflictCaseSettingsStorage
    /* JADX INFO: renamed from: a */
    public Set<String> mo24462a() {
        return this.prefsAdapter.mo18783d(StorageKey2.ShownAppConflictNotifications, this.shownNotificationUniqueIds);
    }

    @Override // p441t1.ConflictCaseSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo24463b(Set<String> set) {
        this.prefsAdapter.mo18785f(StorageKey2.ShownAppConflictNotifications, set);
    }
}
