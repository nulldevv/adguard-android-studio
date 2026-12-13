package p022C3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p376m6.Unit;
import p503z3.SceneDialog;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C3.b, reason: use source file name */
/* JADX INFO: compiled from: CustomActInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017\"\u0004\b\u0018\u0010\u0005R*\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LC3/b;", "LC3/a;", "", "id", "<init>", "(I)V", "Landroid/view/ViewGroup;", "rootView", "Lz3/n;", "dialog", "minHeight", "Lm6/E;", "e", "(Landroid/view/ViewGroup;Lz3/n;I)V", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", Action.NAME_ATTRIBUTE, "I", "()I", "setLayoutId", "layoutId", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/jvm/functions/Function2;", "inflaterPayload", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CustomActInflater extends ActInflater {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @LayoutRes
    public int layoutId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function2<? super View, ? super SceneDialog, Unit> inflaterPayload;

    public CustomActInflater(int i9) {
        super(i9);
    }

    @Override // p022C3.ActInflater
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p022C3.ActInflater
    /* JADX INFO: renamed from: e */
    public void mo618e(ViewGroup rootView, SceneDialog dialog, int minHeight) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialog, "dialog");
        ActInflater.m615c().debug("Starting custom " + getName() + " act inflating");
        NestedScrollView nestedScrollView = new NestedScrollView(rootView.getContext());
        if (minHeight > 0) {
            nestedScrollView.setFillViewport(true);
            nestedScrollView.setMinimumHeight(minHeight);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        layoutParams.topToTop = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        Unit unit = Unit.f18551a;
        rootView.addView(nestedScrollView, layoutParams);
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(getLayoutId(), (ViewGroup) nestedScrollView, true);
        Function2<? super View, ? super SceneDialog, Unit> function2 = this.inflaterPayload;
        if (function2 != null) {
            Intrinsics.m19857d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            View childAt = ((ViewGroup) viewInflate).getChildAt(0);
            Intrinsics.m19858e(childAt, "getChildAt(...)");
            function2.mo26418invoke(childAt, dialog);
        }
        ActInflater.m615c().debug("Custom act " + getName() + " has been inflated successfully");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getName() {
        return this.name;
    }
}
