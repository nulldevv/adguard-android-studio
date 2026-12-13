package p492y2;

import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y2.h, reason: use source file name */
/* JADX INFO: compiled from: DIRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B[\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0005¢\u0006\u0004\b\t\u0010\nR3\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"Ly2/h;", "", "Lkotlin/Function2;", "Lkotlin/Function0;", "synchronized", "Lkotlin/Function1;", "", "typeHash", "weakReference", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "c", "di_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DIRuntime {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<Object, InterfaceC0107a<? extends Object>, Object> synchronized;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<Object, Integer> typeHash;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<Object, InterfaceC0107a<Object>> weakReference;

    /* JADX WARN: Multi-variable type inference failed */
    public DIRuntime(Function2<Object, ? super InterfaceC0107a<? extends Object>, ? extends Object> function2, Function1<Object, Integer> typeHash, Function1<Object, ? extends InterfaceC0107a<? extends Object>> weakReference) {
        Intrinsics.m19859f(function2, "synchronized");
        Intrinsics.m19859f(typeHash, "typeHash");
        Intrinsics.m19859f(weakReference, "weakReference");
        this.synchronized = function2;
        this.typeHash = typeHash;
        this.weakReference = weakReference;
    }

    /* JADX INFO: renamed from: a */
    public final Function2<Object, InterfaceC0107a<? extends Object>, Object> m26172a() {
        return this.synchronized;
    }

    /* JADX INFO: renamed from: b */
    public final Function1<Object, Integer> m26173b() {
        return this.typeHash;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<Object, InterfaceC0107a<Object>> m26174c() {
        return this.weakReference;
    }
}
