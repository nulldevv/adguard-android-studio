package p511L3;

import androidx.recyclerview.widget.RecyclerView;
import p376m6.Unit;
import p402p2.Bus;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L3.l, reason: use source file name */
/* JADX INFO: compiled from: LinearRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LL3/q;", "orientation", "Lkotlin/Function1;", "LL3/k;", "Lm6/E;", "buildRecyclerManager", "LL3/o;", "a", "(Landroidx/recyclerview/widget/RecyclerView;LL3/q;Lkotlin/jvm/functions/Function1;)LL3/o;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class LinearRecyclerPackager2 {
    /* JADX INFO: renamed from: a */
    public static final RecyclerAssistant m3554a(RecyclerView recycler, RecyclerOrientation orientation, Function1<? super LinearRecyclerPackager, Unit> buildRecyclerManager) {
        Intrinsics.m19859f(recycler, "recycler");
        Intrinsics.m19859f(orientation, "orientation");
        Intrinsics.m19859f(buildRecyclerManager, "buildRecyclerManager");
        LinearRecyclerPackager linearRecyclerPackager = new LinearRecyclerPackager(recycler, orientation, (Bus) DI.f21784a.m26163f(Reflection.m19809b(Bus.class), null));
        buildRecyclerManager.invoke(linearRecyclerPackager);
        return linearRecyclerPackager.m3516r();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ RecyclerAssistant m3555b(RecyclerView recyclerView, RecyclerOrientation recyclerOrientation, Function1 function1, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            recyclerOrientation = RecyclerOrientation.VERTICAL;
        }
        return m3554a(recyclerView, recyclerOrientation, function1);
    }
}
