package p209U8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p159P8.MainCoroutineDispatcher;
import p323e7.ExceptionsH;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.v, reason: use source file name */
/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LU8/t;", "", "factories", "LP8/x0;", "e", "(LU8/t;Ljava/util/List;)LP8/x0;", "", "c", "(LP8/x0;)Z", "", "cause", "", "errorHint", "LU8/w;", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)LU8/w;", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Void;", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class MainDispatchers2 {
    /* JADX INFO: renamed from: a */
    public static final MainDispatchers3 m12012a(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        m12015d();
        throw new ExceptionsH();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MainDispatchers3 m12013b(Throwable th, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return m12012a(th, str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m12014c(MainCoroutineDispatcher mainCoroutineDispatcher) {
        return mainCoroutineDispatcher.mo10104N() instanceof MainDispatchers3;
    }

    /* JADX INFO: renamed from: d */
    public static final Void m12015d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* JADX INFO: renamed from: e */
    public static final MainCoroutineDispatcher m12016e(MainDispatcherFactory mainDispatcherFactory, List<? extends MainDispatcherFactory> list) {
        try {
            return mainDispatcherFactory.mo10252b(list);
        } catch (Throwable th) {
            return m12012a(th, mainDispatcherFactory.mo10251a());
        }
    }
}
