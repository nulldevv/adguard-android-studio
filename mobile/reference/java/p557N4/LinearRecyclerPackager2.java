package p557N4;

import android.view.View;
import androidx.annotation.IdRes;
import androidx.recyclerview.widget.RecyclerView;
import p323e7.Unit;
import p407m3.Bus;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N4.K, reason: use source file name */
/* JADX INFO: compiled from: LinearRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LN4/T;", "orientation", "Lkotlin/Function1;", "LN4/J;", "Le7/E;", "buildRecyclerManager", "LN4/Q;", "b", "(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;)LN4/Q;", "Landroid/view/View;", "rootView", "", "recyclerId", "a", "(Landroid/view/View;ILN4/T;Lkotlin/jvm/functions/Function1;)LN4/Q;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LinearRecyclerPackager2 {
    /* JADX INFO: renamed from: a */
    public static final RecyclerAssistant m8583a(View rootView, @IdRes int i10, RecyclerOrientation orientation, Function1<? super LinearRecyclerPackager, Unit> buildRecyclerManager) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(orientation, "orientation");
        Intrinsics3.m34267g(buildRecyclerManager, "buildRecyclerManager");
        View viewFindViewById = rootView.findViewById(i10);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        return m8584b((RecyclerView) viewFindViewById, orientation, buildRecyclerManager);
    }

    /* JADX INFO: renamed from: b */
    public static final RecyclerAssistant m8584b(RecyclerView recycler, RecyclerOrientation orientation, Function1<? super LinearRecyclerPackager, Unit> buildRecyclerManager) {
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(orientation, "orientation");
        Intrinsics3.m34267g(buildRecyclerManager, "buildRecyclerManager");
        LinearRecyclerPackager linearRecyclerPackager = new LinearRecyclerPackager(recycler, orientation, (Bus) DI.f41138a.m39276f(Reflection.m34216b(Bus.class), null));
        buildRecyclerManager.invoke(linearRecyclerPackager);
        return linearRecyclerPackager.m8724w();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ RecyclerAssistant m8585c(View view, int i10, RecyclerOrientation recyclerOrientation, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            recyclerOrientation = RecyclerOrientation.VERTICAL;
        }
        return m8583a(view, i10, recyclerOrientation, function1);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ RecyclerAssistant m8586d(RecyclerView recyclerView, RecyclerOrientation recyclerOrientation, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            recyclerOrientation = RecyclerOrientation.VERTICAL;
        }
        return m8584b(recyclerView, recyclerOrientation, function1);
    }
}
