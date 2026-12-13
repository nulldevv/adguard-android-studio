package p175T3;

import android.view.View;
import android.view.ViewTreeObserver;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: T3.e, reason: use source file name */
/* JADX INFO: compiled from: ListenerExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Landroid/view/View;", "V", "Lkotlin/Function1;", "Lm6/E;", "action", "b", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ListenerExtensions {
    /* JADX WARN: Type inference failed for: r1v0, types: [T, T3.d] */
    /* JADX INFO: renamed from: b */
    public static final <V extends View> void m6314b(final V v9, final Function1<? super V, Unit> action) {
        Intrinsics.m19859f(v9, "<this>");
        Intrinsics.m19859f(action, "action");
        final Ref3 ref3 = new Ref3();
        ref3.f16745e = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: T3.d
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ListenerExtensions.m6315c(action, v9, ref3);
            }
        };
        v9.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ref3.f16745e);
    }

    /* JADX INFO: renamed from: c */
    public static final void m6315c(Function1 action, View this_addOnViewDrawnListener, Ref3 listener) {
        Intrinsics.m19859f(action, "$action");
        Intrinsics.m19859f(this_addOnViewDrawnListener, "$this_addOnViewDrawnListener");
        Intrinsics.m19859f(listener, "$listener");
        action.invoke(this_addOnViewDrawnListener);
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) listener.f16745e;
        if (onGlobalLayoutListener != null) {
            this_addOnViewDrawnListener.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }
}
