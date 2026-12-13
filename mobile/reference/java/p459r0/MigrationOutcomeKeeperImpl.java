package p459r0;

import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r0.j, reason: use source file name */
/* JADX INFO: compiled from: MigrationOutcomeKeeperImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lr0/j;", "Lr0/i;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "", "a", "()Ljava/lang/Boolean;", "succeeded", "Le7/E;", "c", "(Z)V", "b", "()V", "Lo4/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MigrationOutcomeKeeperImpl implements MigrationOutcomeKeeper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    public MigrationOutcomeKeeperImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p459r0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: a */
    public Boolean mo37710a() {
        return this.prefsAdapter.mo9397s(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p459r0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: b */
    public void mo37711b() {
        this.prefsAdapter.mo9391m(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p459r0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: c */
    public void mo37712c(boolean succeeded) {
        this.prefsAdapter.mo9391m(StorageKey2.MigrationOutcomeSucceeded, Boolean.valueOf(succeeded));
    }
}
