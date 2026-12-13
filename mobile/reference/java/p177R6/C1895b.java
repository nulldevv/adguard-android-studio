package p177R6;

import p257Z6.ExceptionHelper;

/* JADX INFO: renamed from: R6.b */
/* JADX INFO: compiled from: Exceptions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C1895b {
    /* JADX INFO: renamed from: a */
    public static RuntimeException m10371a(Throwable th) {
        throw ExceptionHelper.m14088d(th);
    }

    /* JADX INFO: renamed from: b */
    public static void m10372b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
