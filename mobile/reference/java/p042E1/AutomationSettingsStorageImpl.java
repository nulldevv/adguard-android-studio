package p042E1;

import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.b, reason: use source file name */
/* JADX INFO: compiled from: AutomationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LE1/b;", "LE1/a;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Boolean;", "N2", "()Ljava/lang/Boolean;", "O2", "(Ljava/lang/Boolean;)V", "automationEnabled", "", "c", "Ljava/lang/String;", "J", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "automationPinCode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomationSettingsStorageImpl implements AutomationSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean automationEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String automationPinCode;

    public AutomationSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.AutomationSettingsStorage
    /* JADX INFO: renamed from: J */
    public String mo2520J() {
        return this.prefsAdapter.mo9392n(StorageKey2.AutomationPinCode, this.automationPinCode);
    }

    @Override // p042E1.AutomationSettingsStorage
    /* JADX INFO: renamed from: N2 */
    public Boolean mo2521N2() {
        return this.prefsAdapter.mo9397s(StorageKey2.AutomationEnabled, this.automationEnabled);
    }

    @Override // p042E1.AutomationSettingsStorage
    /* JADX INFO: renamed from: O2 */
    public void mo2522O2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AutomationEnabled, bool);
    }

    @Override // p042E1.AutomationSettingsStorage
    /* JADX INFO: renamed from: w */
    public void mo2523w(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.AutomationPinCode, str);
    }
}
