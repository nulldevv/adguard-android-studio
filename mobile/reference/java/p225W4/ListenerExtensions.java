package p225W4;

import android.view.View;
import android.view.ViewTreeObserver;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: W4.f, reason: use source file name */
/* JADX INFO: compiled from: ListenerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Landroid/view/View;", "V", "Lkotlin/Function1;", "Le7/E;", "action", "b", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ListenerExtensions {
    /* JADX WARN: Type inference failed for: r1v0, types: [T, W4.e] */
    /* JADX INFO: renamed from: b */
    public static final <V extends View> void m13000b(final V v10, final Function1<? super V, Unit> action) {
        Intrinsics3.m34267g(v10, "<this>");
        Intrinsics3.m34267g(action, "action");
        final Ref4 ref4 = new Ref4();
        ref4.f36707e = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: W4.e
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ListenerExtensions.m13001c(action, v10, ref4);
            }
        };
        v10.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ref4.f36707e);
    }

    /* JADX INFO: renamed from: c */
    public static final void m13001c(Function1 action, View this_addOnViewDrawnListener, Ref4 listener) {
        Intrinsics3.m34267g(action, "$action");
        Intrinsics3.m34267g(this_addOnViewDrawnListener, "$this_addOnViewDrawnListener");
        Intrinsics3.m34267g(listener, "$listener");
        action.invoke(this_addOnViewDrawnListener);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) listener.f36707e;
        if (onGlobalLayoutListener != null) {
            this_addOnViewDrawnListener.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }
}
