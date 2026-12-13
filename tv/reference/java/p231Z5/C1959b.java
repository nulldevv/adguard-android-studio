package p231Z5;

import p326h6.ExceptionHelper;

/* JADX INFO: renamed from: Z5.b */
/* JADX INFO: compiled from: Exceptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C1959b {
    /* JADX INFO: renamed from: a */
    public static RuntimeException m8484a(Throwable th) {
        throw ExceptionHelper.m15368d(th);
    }

    /* JADX INFO: renamed from: b */
    public static void m8485b(Throwable th) {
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
