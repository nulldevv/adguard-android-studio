package p071H7;

import p376m6.Unit;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: H7.k, reason: use source file name */
/* JADX INFO: compiled from: locks.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface locks4 {

    /* JADX INFO: renamed from: a */
    public static final a f1970a = a.f1971a;

    /* JADX INFO: renamed from: H7.k$a */
    /* JADX INFO: compiled from: locks.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f1971a = new a();

        /* JADX INFO: renamed from: a */
        public final locks2 m2343a(Runnable runnable, Function1<? super InterruptedException, Unit> function1) {
            return (runnable == null || function1 == null) ? new locks2(null, 1, null) : new locks(runnable, function1);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo2295a();

    /* JADX INFO: renamed from: b */
    void mo2294b();
}
