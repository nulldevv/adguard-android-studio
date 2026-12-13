package com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p510v7.MathJVM;
import p552z7.Progressions2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LinearRecyclerLayoutManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0013\u001a\b\u0018\u00010\u0012R\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J7\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010)R\"\u00101\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\rR\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010-R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108RD\u0010D\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;0:j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;`<8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bB\u0010C\u001a\u0004\b=\u0010?\"\u0004\b@\u0010ARD\u0010G\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;0:j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;`<8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b(\u0010>\u0012\u0004\bF\u0010C\u001a\u0004\b5\u0010?\"\u0004\bE\u0010A¨\u0006H"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "orientation", "<init>", "(Landroid/content/Context;I)V", "", "exist", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "recycler", "onDetachedFromWindow", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "computeVerticalScrollRange", "(Landroidx/recyclerview/widget/RecyclerView$State;)I", "computeVerticalScrollExtent", "computeVerticalScrollOffset", "parent", "Landroid/view/View;", "child", "Landroid/graphics/Rect;", "rect", "immediate", "focusedChildVisible", "requestChildRectangleOnScreen", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z", "fromEnd", "g", "(Z)Landroid/view/View;", "e", "()I", "f", "k", "a", "Z", "getImmediateScrollOnFocus", "()Z", "j", "immediateScrollOnFocus", "b", "hasAnchor", "Landroidx/recyclerview/widget/OrientationHelper;", "c", "Le7/g;", "h", "()Landroidx/recyclerview/widget/OrientationHelper;", "scrollbarOrientation", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "Lkotlin/collections/ArrayList;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setOnDetachedFromWindowListeners", "(Ljava/util/ArrayList;)V", "getOnDetachedFromWindowListeners$annotations", "()V", "onDetachedFromWindowListeners", "setOnAttachedToWindowListeners", "getOnAttachedToWindowListeners$annotations", "onAttachedToWindowListeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LinearRecyclerLayoutManager extends LinearLayoutManager implements RecyclerLayoutManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean immediateScrollOnFocus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean hasAnchor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 scrollbarOrientation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ArrayList<InterfaceC10177a<Unit>> onDetachedFromWindowListeners;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ArrayList<InterfaceC10177a<Unit>> onAttachedToWindowListeners;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager$a */
    /* JADX INFO: compiled from: LinearRecyclerLayoutManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroidx/recyclerview/widget/OrientationHelper;", "kotlin.jvm.PlatformType", "a", "()Landroidx/recyclerview/widget/OrientationHelper;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6858a extends Lambda implements InterfaceC10177a<OrientationHelper> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f25236i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6858a(int i10) {
            super(0);
            this.f25236i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrientationHelper invoke() {
            return OrientationHelper.createOrientationHelper(LinearRecyclerLayoutManager.this, this.f25236i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearRecyclerLayoutManager(Context context, int i10) {
        super(context, i10, false);
        Intrinsics3.m34267g(context, "context");
        this.scrollbarOrientation = LazyJVM.m27662b(new C6858a(i10));
        this.onDetachedFromWindowListeners = new ArrayList<>();
        this.onAttachedToWindowListeners = new ArrayList<>();
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: a */
    public void mo23940a(InterfaceC10177a<Unit> interfaceC10177a) {
        RecyclerLayoutManager.a.m23956a(this, interfaceC10177a);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: b */
    public void mo23941b(InterfaceC10177a<Unit> interfaceC10177a) {
        RecyclerLayoutManager.a.m23957b(this, interfaceC10177a);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: c */
    public ArrayList<InterfaceC10177a<Unit>> mo23942c() {
        return this.onAttachedToWindowListeners;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics3.m34267g(state, "state");
        return (this.hasAnchor ? m23949f(state) : super.computeVerticalScrollRange(state)) / 3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics3.m34267g(state, "state");
        int iM23948e = this.hasAnchor ? m23948e() : super.computeVerticalScrollOffset(state);
        int iComputeVerticalScrollRange = computeVerticalScrollRange(state) - m23954k();
        int iComputeVerticalScrollRange2 = computeVerticalScrollRange(state) - computeVerticalScrollExtent(state);
        if (iComputeVerticalScrollRange2 == 0) {
            return 0;
        }
        float f10 = iComputeVerticalScrollRange / iComputeVerticalScrollRange2;
        if (f10 == 0.0f) {
            return 0;
        }
        return (int) (iM23948e / f10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics3.m34267g(state, "state");
        int iM23949f = this.hasAnchor ? m23949f(state) : super.computeVerticalScrollRange(state);
        if (iM23949f <= m23954k()) {
            return 0;
        }
        return iM23949f;
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: d */
    public ArrayList<InterfaceC10177a<Unit>> mo23943d() {
        return this.onDetachedFromWindowListeners;
    }

    /* JADX INFO: renamed from: e */
    public final int m23948e() {
        View viewM23950g;
        View viewM23950g2 = m23950g(false);
        if (viewM23950g2 == null || (viewM23950g = m23950g(true)) == null) {
            return 0;
        }
        OrientationHelper orientationHelperM23951h = m23951h();
        int iM40819c = _Ranges.m40819c(Math.min(getPosition(viewM23950g2), getPosition(viewM23950g)) - 1, 0);
        int iAbs = (Math.abs(getPosition(viewM23950g2) - getPosition(viewM23950g)) + 1) - (getPosition(viewM23950g2) == 0 ? 1 : 0);
        if (iAbs <= 0) {
            return 0;
        }
        return MathJVM.m39427d((iM40819c * (Math.abs(orientationHelperM23951h.getDecoratedEnd(viewM23950g) - orientationHelperM23951h.getDecoratedStart(viewM23950g2)) / iAbs)) + (orientationHelperM23951h.getStartAfterPadding() - orientationHelperM23951h.getDecoratedStart(viewM23950g2)));
    }

    /* JADX INFO: renamed from: f */
    public final int m23949f(RecyclerView.State state) {
        View viewM23950g;
        View viewM23950g2;
        if (state.getItemCount() == 0 || (viewM23950g = m23950g(false)) == null || (viewM23950g2 = m23950g(true)) == null) {
            return 0;
        }
        OrientationHelper orientationHelperM23951h = m23951h();
        int iAbs = (Math.abs(getPosition(viewM23950g) - getPosition(viewM23950g2)) + 1) - (getPosition(viewM23950g) == 0 ? 1 : 0);
        int itemCount = state.getItemCount() - 1;
        if (iAbs <= 0 || itemCount <= 0) {
            return 0;
        }
        return (int) (((orientationHelperM23951h.getDecoratedEnd(viewM23950g2) - orientationHelperM23951h.getDecoratedStart(viewM23950g)) / iAbs) * itemCount);
    }

    /* JADX INFO: renamed from: g */
    public final View m23950g(boolean fromEnd) {
        OrientationHelper orientationHelperM23951h = m23951h();
        int startAfterPadding = orientationHelperM23951h.getStartAfterPadding();
        int endAfterPadding = orientationHelperM23951h.getEndAfterPadding();
        Progressions2 progressions2M40830n = fromEnd ? _Ranges.m40830n(getChildCount() - 1, 0) : _Ranges.m40833q(0, getChildCount());
        int first = progressions2M40830n.getFirst();
        int last = progressions2M40830n.getLast();
        int step = progressions2M40830n.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            View childAt = getChildAt(first);
            if (childAt != null && orientationHelperM23951h.getDecoratedEnd(childAt) >= startAfterPadding && orientationHelperM23951h.getDecoratedStart(childAt) <= endAfterPadding) {
                return childAt;
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    /* JADX INFO: renamed from: h */
    public final OrientationHelper m23951h() {
        Object value = this.scrollbarOrientation.getValue();
        Intrinsics3.m34266f(value, "getValue(...)");
        return (OrientationHelper) value;
    }

    /* JADX INFO: renamed from: i */
    public final void m23952i(boolean exist) {
        this.hasAnchor = exist;
    }

    /* JADX INFO: renamed from: j */
    public final void m23953j(boolean z9) {
        this.immediateScrollOnFocus = z9;
    }

    /* JADX INFO: renamed from: k */
    public final int m23954k() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) {
        super.onAttachedToWindow(view);
        Iterator<T> it = mo23942c().iterator();
        while (it.hasNext()) {
            ((InterfaceC10177a) it.next()).invoke();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(view, recycler);
        Iterator<T> it = mo23943d().iterator();
        while (it.hasNext()) {
            ((InterfaceC10177a) it.next()).invoke();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView parent, View child, Rect rect, boolean immediate, boolean focusedChildVisible) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        Intrinsics3.m34267g(rect, "rect");
        return super.requestChildRectangleOnScreen(parent, child, rect, immediate || this.immediateScrollOnFocus, focusedChildVisible);
    }
}
