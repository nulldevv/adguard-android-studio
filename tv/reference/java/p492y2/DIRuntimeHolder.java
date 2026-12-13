package p492y2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y2.i, reason: use source file name */
/* JADX INFO: compiled from: DIRuntimeHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\f¨\u0006\r"}, m19802d2 = {"Ly2/i;", "", "<init>", "()V", "Ly2/h;", "runtime", "Lm6/E;", "b", "(Ly2/h;)V", "a", "Ly2/h;", "installed", "()Ly2/h;", "di_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DIRuntimeHolder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile DIRuntime installed;

    /* JADX INFO: renamed from: a */
    public final DIRuntime m26175a() {
        DIRuntime dIRuntime = this.installed;
        if (dIRuntime != null) {
            return dIRuntime;
        }
        throw new DIRuntimeNotInstalledException("DI runtime is not installed: call DI.install() in the composition root before using DI");
    }

    /* JADX INFO: renamed from: b */
    public final void m26176b(DIRuntime runtime) {
        Intrinsics.m19859f(runtime, "runtime");
        this.installed = runtime;
    }
}
