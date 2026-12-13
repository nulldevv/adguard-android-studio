package p042E1;

import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.T, reason: use source file name */
/* JADX INFO: compiled from: SamsungPaySettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LE1/T;", "LE1/S;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "B0", "()Ljava/lang/Boolean;", "C0", "(Ljava/lang/Boolean;)V", "enableSamsungPayDetection", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SamsungPaySettingsStorageImpl implements SamsungPaySettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean enableSamsungPayDetection;

    public SamsungPaySettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.SamsungPaySettingsStorage
    /* JADX INFO: renamed from: B0 */
    public Boolean mo2399B0() {
        return this.prefsAdapter.mo9397s(StorageKey2.EnableSamsungPayDetection, this.enableSamsungPayDetection);
    }

    @Override // p042E1.SamsungPaySettingsStorage
    /* JADX INFO: renamed from: C0 */
    public void mo2400C0(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.EnableSamsungPayDetection, bool);
    }
}
