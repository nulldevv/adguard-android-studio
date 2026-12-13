package p371m1;

import p228Z2.RespawnConfigurator;
import p228Z2.Respawner;
import p376m6.Unit;
import p402p2.Future;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m1.b, reason: use source file name */
/* JADX INFO: compiled from: ApplicationSpawnAwaiterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"Lm1/b;", "Lm1/a;", "LZ2/e;", "configurator", "<init>", "(LZ2/e;)V", "Lm6/E;", "a", "()V", "LZ2/e;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApplicationSpawnAwaiterImpl implements ApplicationSpawnAwaiter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RespawnConfigurator configurator;

    public ApplicationSpawnAwaiterImpl(RespawnConfigurator configurator) {
        Intrinsics.m19859f(configurator, "configurator");
        this.configurator = configurator;
    }

    @Override // p371m1.ApplicationSpawnAwaiter
    /* JADX INFO: renamed from: a */
    public void mo21188a() {
        Future<Unit> futureM8434g = Respawner.f6781a.m8434g(this.configurator);
        if (futureM8434g != null) {
            futureM8434g.m23065c();
        }
    }
}
