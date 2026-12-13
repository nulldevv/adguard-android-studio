package p209U8;

import java.util.List;
import p159P8.MainCoroutineDispatcher;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.t, reason: use source file name */
/* JADX INFO: compiled from: MainDispatcherFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LU8/t;", "", "", "allFactories", "LP8/x0;", "b", "(Ljava/util/List;)LP8/x0;", "", "a", "()Ljava/lang/String;", "", "c", "()I", "loadPriority", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface MainDispatcherFactory {
    /* JADX INFO: renamed from: a */
    String mo10251a();

    /* JADX INFO: renamed from: b */
    MainCoroutineDispatcher mo10252b(List<? extends MainDispatcherFactory> allFactories);

    /* JADX INFO: renamed from: c */
    int mo10253c();
}
