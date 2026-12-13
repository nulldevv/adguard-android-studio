package p504v1;

import p224W3.RespawnConfigurator;
import p224W3.Respawner;
import p323e7.Unit;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v1.b, reason: use source file name */
/* JADX INFO: compiled from: ApplicationSpawnAwaiterImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"Lv1/b;", "Lv1/a;", "LW3/e;", "configurator", "<init>", "(LW3/e;)V", "Le7/E;", "a", "()V", "LW3/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplicationSpawnAwaiterImpl implements ApplicationSpawnAwaiter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RespawnConfigurator configurator;

    public ApplicationSpawnAwaiterImpl(RespawnConfigurator configurator) {
        Intrinsics3.m34267g(configurator, "configurator");
        this.configurator = configurator;
    }

    @Override // p504v1.ApplicationSpawnAwaiter
    /* JADX INFO: renamed from: a */
    public void mo38822a() {
        Future<Unit> futureM12970g = Respawner.f11701a.m12970g(this.configurator);
        if (futureM12970g != null) {
            futureM12970g.m35048c();
        }
    }
}
