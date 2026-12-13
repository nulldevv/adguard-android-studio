package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.E, reason: use source file name */
/* JADX INFO: compiled from: IntegrationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\u0006\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u000f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lt1/E;", "Lt1/D;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "integrationEnabled", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Long;)V", "synchronizationLastTime", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IntegrationSettingsStorageImpl implements IntegrationSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean integrationEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Long synchronizationLastTime;

    public IntegrationSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo24321a(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.IntegrationEnabled, bool);
    }

    @Override // p441t1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo24322b() {
        return this.prefsAdapter.mo18780a(StorageKey2.IntegrationEnabled, this.integrationEnabled);
    }

    @Override // p441t1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: c */
    public Long mo24323c() {
        return this.prefsAdapter.mo18784e(StorageKey2.SynchronizationLastTime, this.synchronizationLastTime);
    }

    @Override // p441t1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo24324d(Long l9) {
        this.prefsAdapter.mo18786g(StorageKey2.SynchronizationLastTime, l9);
    }
}
