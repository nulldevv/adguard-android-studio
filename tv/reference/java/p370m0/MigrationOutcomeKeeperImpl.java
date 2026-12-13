package p370m0;

import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m0.j, reason: use source file name */
/* JADX INFO: compiled from: MigrationOutcomeKeeperImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lm0/j;", "Lm0/i;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "", "a", "()Ljava/lang/Boolean;", "succeeded", "Lm6/E;", "c", "(Z)V", "b", "()V", "Lr3/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MigrationOutcomeKeeperImpl implements MigrationOutcomeKeeper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    public MigrationOutcomeKeeperImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p370m0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: a */
    public Boolean mo21182a() {
        return this.prefsAdapter.mo18780a(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p370m0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: b */
    public void mo21183b() {
        this.prefsAdapter.mo18796q(StorageKey2.MigrationOutcomeSucceeded, null);
    }

    @Override // p370m0.MigrationOutcomeKeeper
    /* JADX INFO: renamed from: c */
    public void mo21184c(boolean succeeded) {
        this.prefsAdapter.mo18796q(StorageKey2.MigrationOutcomeSucceeded, Boolean.valueOf(succeeded));
    }
}
