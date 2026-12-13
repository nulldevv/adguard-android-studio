package p125M4;

import android.view.View;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M4.f, reason: use source file name */
/* JADX INFO: compiled from: PopupRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Landroid/view/View;", "view", "Lkotlin/Function1;", "LM4/e;", "Le7/E;", "block", "LM4/d;", "a", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)LM4/d;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class PopupRecyclerPackager2 {
    /* JADX INFO: renamed from: a */
    public static final PopupRecyclerInterface m7878a(View view, Function1<? super PopupRecyclerPackager, Unit> block) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(block, "block");
        PopupRecyclerPackager popupRecyclerPackager = new PopupRecyclerPackager(view);
        block.invoke(popupRecyclerPackager);
        return popupRecyclerPackager.m7874i();
    }
}
