package p553z8;

import p323e7.Unit;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: z8.k, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface locks4 {

    /* JADX INFO: renamed from: a */
    public static final a f42545a = a.f42546a;

    /* JADX INFO: renamed from: z8.k$a */
    /* JADX INFO: compiled from: locks.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f42546a = new a();

        /* JADX INFO: renamed from: a */
        public final locks2 m40885a(Runnable runnable, Function1<? super InterruptedException, Unit> function1) {
            return (runnable == null || function1 == null) ? new locks2(null, 1, null) : new locks(runnable, function1);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo40837a();

    /* JADX INFO: renamed from: b */
    void mo40836b();
}
