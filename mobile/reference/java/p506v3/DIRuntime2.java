package p506v3;

import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v3.j, reason: use source file name */
/* JADX INFO: compiled from: DIRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"T", "Lv3/h;", "", "lock", "Lkotlin/Function0;", "block", "a", "(Lv3/h;Ljava/lang/Object;Lt7/a;)Ljava/lang/Object;", "di_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DIRuntime2 {
    /* JADX INFO: renamed from: a */
    public static final <T> T m39291a(DIRuntime dIRuntime, Object lock, InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(dIRuntime, "<this>");
        Intrinsics3.m34267g(lock, "lock");
        Intrinsics3.m34267g(block, "block");
        return (T) dIRuntime.m39286a().mo40893invoke(lock, block);
    }
}
