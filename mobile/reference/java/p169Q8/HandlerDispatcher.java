package p169Q8;

import android.os.Looper;
import java.util.List;
import p159P8.MainCoroutineDispatcher;
import p209U8.MainDispatcherFactory;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Q8.a, reason: use source file name */
/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"LQ8/a;", "LU8/t;", "<init>", "()V", "", "allFactories", "LP8/x0;", "b", "(Ljava/util/List;)LP8/x0;", "", "a", "()Ljava/lang/String;", "", "c", "()I", "loadPriority", "kotlinx-coroutines-android"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class HandlerDispatcher implements MainDispatcherFactory {
    @Override // p209U8.MainDispatcherFactory
    /* JADX INFO: renamed from: a */
    public String mo10251a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // p209U8.MainDispatcherFactory
    /* JADX INFO: renamed from: b */
    public MainCoroutineDispatcher mo10252b(List<? extends MainDispatcherFactory> allFactories) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HandlerDispatcher2(HandlerDispatcher4.m10256a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // p209U8.MainDispatcherFactory
    /* JADX INFO: renamed from: c */
    public int mo10253c() {
        return 1073741823;
    }
}
