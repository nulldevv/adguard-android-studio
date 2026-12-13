package p015B4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Unit;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B4.b, reason: use source file name */
/* JADX INFO: compiled from: CustomActInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u00022\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0010\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u001e\u0010\u0005R*\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001f¨\u0006 "}, m34209d2 = {"LB4/b;", "LB4/a;", "", "id", "<init>", "(I)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/p;", "dialog", "minHeight", "Le7/E;", "e", "(Landroid/view/ViewGroup;Ly4/p;I)V", "", Action.NAME_ATTRIBUTE, "layoutId", "Lkotlin/Function2;", "Landroid/view/View;", "inflaterPayload", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;)V", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "I", "()I", "g", "Lkotlin/jvm/functions/Function2;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomActInflater extends ActInflater {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @LayoutRes
    public int layoutId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function2<? super View, ? super SceneDialog, Unit> inflaterPayload;

    public CustomActInflater(int i10) {
        super(i10);
    }

    @Override // p015B4.ActInflater
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // p015B4.ActInflater
    /* JADX INFO: renamed from: e */
    public void mo710e(ViewGroup rootView, SceneDialog dialog, int minHeight) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialog, "dialog");
        ActInflater.m707c().debug("Starting custom " + getName() + " act inflating");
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
        Unit unit = Unit.f31232a;
        rootView.addView(nestedScrollView, layoutParams);
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(getLayoutId(), (ViewGroup) nestedScrollView, true);
        Function2<? super View, ? super SceneDialog, Unit> function2 = this.inflaterPayload;
        if (function2 != null) {
            Intrinsics3.m34265e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            View childAt = ((ViewGroup) viewInflate).getChildAt(0);
            Intrinsics3.m34266f(childAt, "getChildAt(...)");
            function2.mo40893invoke(childAt, dialog);
        }
        ActInflater.m707c().debug("Custom act " + getName() + " has been inflated successfully");
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g */
    public void m713g(int i10) {
        this.layoutId = i10;
    }

    /* JADX INFO: renamed from: h */
    public void m714h(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: i */
    public final void m715i(String name, @LayoutRes int layoutId, Function2<? super View, ? super SceneDialog, Unit> inflaterPayload) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(inflaterPayload, "inflaterPayload");
        m714h(name);
        m713g(layoutId);
        this.inflaterPayload = inflaterPayload;
    }
}
