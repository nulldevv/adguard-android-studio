package p482x2;

import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: x2.d, reason: use source file name */
/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u0007\u001a\u00028\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\u0004\u0018\u00018\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m19802d2 = {"Lx2/d;", "", "T", "get", "()Ljava/lang/Object;", "Lkotlin/Function1;", "calculate", "b", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "update", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DataModel<T> {
    /* JADX INFO: renamed from: a */
    T mo25729a(Function1<? super T, ? extends T> update);

    /* JADX INFO: renamed from: b */
    T mo25730b(Function1<? super T, ? extends T> calculate);

    T get();
}
