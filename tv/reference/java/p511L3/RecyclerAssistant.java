package p511L3;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L3.o, reason: use source file name */
/* JADX INFO: compiled from: RecyclerAssistant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"LL3/o;", "", "Lkotlin/Function0;", "Lm6/E;", "updateRecycler", "<init>", "(LB6/a;)V", "a", "()V", "LB6/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RecyclerAssistant {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> updateRecycler;

    public RecyclerAssistant(InterfaceC0107a<Unit> updateRecycler) {
        Intrinsics.m19859f(updateRecycler, "updateRecycler");
        this.updateRecycler = updateRecycler;
    }

    /* JADX INFO: renamed from: a */
    public final void m3582a() {
        this.updateRecycler.invoke();
    }
}
