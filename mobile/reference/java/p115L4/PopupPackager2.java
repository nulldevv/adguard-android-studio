package p115L4;

import android.view.View;
import androidx.annotation.MenuRes;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L4.f, reason: use source file name */
/* JADX INFO: compiled from: PopupPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Landroid/view/View;", "view", "", "menuId", "Lkotlin/Function1;", "LL4/e;", "Le7/E;", "block", "LL4/b;", "a", "(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class PopupPackager2 {
    /* JADX INFO: renamed from: a */
    public static final PopupInterface2 m7711a(View view, @MenuRes int i10, Function1<? super PopupPackager, Unit> block) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(block, "block");
        PopupPackager popupPackager = new PopupPackager(view, i10);
        block.invoke(popupPackager);
        return popupPackager.m7709d();
    }
}
