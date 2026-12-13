package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.E, reason: use source file name */
/* JADX INFO: compiled from: IntegrationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\u0006\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\t\u001a\u0004\u0018\u00010\u000f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"LE1/E;", "LE1/D;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "integrationEnabled", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Long;)V", "synchronizationLastTime", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IntegrationSettingsStorageImpl implements IntegrationSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean integrationEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Long synchronizationLastTime;

    public IntegrationSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo2279a(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.IntegrationEnabled, bool);
    }

    @Override // p042E1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: b */
    public Boolean mo2280b() {
        return this.prefsAdapter.mo9397s(StorageKey2.IntegrationEnabled, this.integrationEnabled);
    }

    @Override // p042E1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: c */
    public Long mo2281c() {
        return this.prefsAdapter.mo9385g(StorageKey2.SynchronizationLastTime, this.synchronizationLastTime);
    }

    @Override // p042E1.IntegrationSettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo2282d(Long l10) {
        this.prefsAdapter.mo9380b(StorageKey2.SynchronizationLastTime, l10);
    }
}
