package p209U8;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p129M8.C1287n;
import p129M8._Sequences;
import p159P8.MainCoroutineDispatcher;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.u, reason: use source file name */
/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LU8/u;", "", "<init>", "()V", "LP8/x0;", "a", "()LP8/x0;", "b", "LP8/x0;", "dispatcher", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class MainDispatchers {

    /* JADX INFO: renamed from: a */
    public static final MainDispatchers f10545a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final MainCoroutineDispatcher dispatcher;

    static {
        MainDispatchers mainDispatchers = new MainDispatchers();
        f10545a = mainDispatchers;
        C2199G.m11901f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = mainDispatchers.m12011a();
    }

    /* JADX INFO: renamed from: a */
    public final MainCoroutineDispatcher m12011a() {
        Object next;
        MainCoroutineDispatcher mainCoroutineDispatcherM12016e;
        try {
            List listM8222F = _Sequences.m8222F(C1287n.m8208c(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = listM8222F.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo10253c = ((MainDispatcherFactory) next).mo10253c();
                    do {
                        Object next2 = it.next();
                        int iMo10253c2 = ((MainDispatcherFactory) next2).mo10253c();
                        if (iMo10253c < iMo10253c2) {
                            next = next2;
                            iMo10253c = iMo10253c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            if (mainDispatcherFactory != null && (mainCoroutineDispatcherM12016e = MainDispatchers2.m12016e(mainDispatcherFactory, listM8222F)) != null) {
                return mainCoroutineDispatcherM12016e;
            }
            return MainDispatchers2.m12013b(null, null, 3, null);
        } catch (Throwable th) {
            return MainDispatchers2.m12013b(th, null, 2, null);
        }
    }
}
