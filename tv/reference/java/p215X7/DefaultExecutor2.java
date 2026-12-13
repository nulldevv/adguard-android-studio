package p215X7;

import p267c8.C3485G;
import p267c8.MainDispatchers2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.M, reason: use source file name */
/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u001a\u0010\b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0007\u001a\u0004\b\u0004\u0010\u0002¨\u0006\t"}, m19802d2 = {"LX7/N;", "b", "()LX7/N;", "", "a", "Z", "defaultMainDelayOptIn", "LX7/N;", "DefaultDelay", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class DefaultExecutor2 {

    /* JADX INFO: renamed from: a */
    public static final boolean f6423a = C3485G.m10323f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b */
    public static final Delay f6424b = m7857b();

    /* JADX INFO: renamed from: a */
    public static final Delay m7856a() {
        return f6424b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final Delay m7857b() {
        if (!f6423a) {
            return DefaultExecutor.f6420n;
        }
        MainCoroutineDispatcher mainCoroutineDispatcherM7877c = Dispatchers.m7877c();
        return (MainDispatchers2.m10436c(mainCoroutineDispatcherM7877c) || !(mainCoroutineDispatcherM7877c instanceof Delay)) ? DefaultExecutor.f6420n : (Delay) mainCoroutineDispatcherM7877c;
    }
}
