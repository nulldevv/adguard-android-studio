package p459v;

import p441t1.DistributionSettingsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: v.b, reason: use source file name */
/* JADX INFO: compiled from: DistributionManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m19802d2 = {"Lv/b;", "Lv/a;", "Lt1/g;", "storage", "<init>", "(Lt1/g;)V", "a", "Lt1/g;", "", "value", "b", "()Z", "setDisablePauseProtection", "(Z)V", "disablePauseProtection", "setSimplifiedUiMode", "simplifiedUiMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DistributionManagerImpl implements DistributionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DistributionSettingsStorage storage;

    /* JADX INFO: renamed from: v.b$a */
    /* JADX INFO: compiled from: DistributionManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m19802d2 = {"Lv/b$a;", "", "<init>", "()V", "", "a", "()Z", "defaultDisablePauseProtection", "b", "defaultSimplifiedUiMode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f21059a = new a();

        /* JADX INFO: renamed from: a */
        public final boolean m25416a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m25417b() {
            return false;
        }
    }

    public DistributionManagerImpl(DistributionSettingsStorage storage) {
        Intrinsics.m19859f(storage, "storage");
        this.storage = storage;
    }

    @Override // p459v.DistributionManager
    /* JADX INFO: renamed from: a */
    public boolean mo25414a() {
        Boolean boolMo24472a = this.storage.mo24472a();
        return boolMo24472a != null ? boolMo24472a.booleanValue() : a.f21059a.m25417b();
    }

    @Override // p459v.DistributionManager
    /* JADX INFO: renamed from: b */
    public boolean mo25415b() {
        Boolean boolMo24473b = this.storage.mo24473b();
        return boolMo24473b != null ? boolMo24473b.booleanValue() : a.f21059a.m25416a();
    }
}
