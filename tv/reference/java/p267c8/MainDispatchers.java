package p267c8;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p188U7.C1583n;
import p188U7._Sequences;
import p215X7.MainCoroutineDispatcher;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.u, reason: use source file name */
/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Lc8/u;", "", "<init>", "()V", "LX7/x0;", "a", "()LX7/x0;", "b", "LX7/x0;", "dispatcher", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class MainDispatchers {

    /* JADX INFO: renamed from: a */
    public static final MainDispatchers f8622a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final MainCoroutineDispatcher dispatcher;

    static {
        MainDispatchers mainDispatchers = new MainDispatchers();
        f8622a = mainDispatchers;
        C3485G.m10323f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatchers.m10433a();
    }

    /* JADX INFO: renamed from: a */
    public final MainCoroutineDispatcher m10433a() {
        Object next;
        MainCoroutineDispatcher mainCoroutineDispatcherM10438e;
        try {
            List listM6910E = _Sequences.m6910E(C1583n.m6897c(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = listM6910E.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo8303c = ((MainDispatcherFactory) next).mo8303c();
                    do {
                        Object next2 = it.next();
                        int iMo8303c2 = ((MainDispatcherFactory) next2).mo8303c();
                        if (iMo8303c < iMo8303c2) {
                            next = next2;
                            iMo8303c = iMo8303c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            if (mainDispatcherFactory != null && (mainCoroutineDispatcherM10438e = MainDispatchers2.m10438e(mainDispatcherFactory, listM6910E)) != null) {
                return mainCoroutineDispatcherM10438e;
            }
            return MainDispatchers2.m10435b(null, null, 3, null);
        } catch (Throwable th) {
            return MainDispatchers2.m10435b(th, null, 2, null);
        }
    }
}
