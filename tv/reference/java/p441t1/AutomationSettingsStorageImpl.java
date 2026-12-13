package p441t1;

import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.b, reason: use source file name */
/* JADX INFO: compiled from: AutomationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0006\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lt1/b;", "Lt1/a;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "setAutomationEnabled", "(Ljava/lang/Boolean;)V", "automationEnabled", "", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "automationPinCode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AutomationSettingsStorageImpl implements AutomationSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Boolean automationEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String automationPinCode;

    public AutomationSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.AutomationSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo24456a(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.AutomationPinCode, str);
    }

    @Override // p441t1.AutomationSettingsStorage
    /* JADX INFO: renamed from: b */
    public String mo24457b() {
        return this.prefsAdapter.mo18782c(StorageKey2.AutomationPinCode, this.automationPinCode);
    }

    @Override // p441t1.AutomationSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo24458c() {
        return this.prefsAdapter.mo18780a(StorageKey2.AutomationEnabled, this.automationEnabled);
    }
}
