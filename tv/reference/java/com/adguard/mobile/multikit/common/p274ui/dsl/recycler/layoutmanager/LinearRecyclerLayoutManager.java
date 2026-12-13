package com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager;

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
import p016B6.InterfaceC0107a;
import p034D6.MathJVM;
import p070H6.Progressions2;
import p070H6._Ranges;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LinearRecyclerLayoutManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0013\u001a\b\u0018\u00010\u0012R\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J7\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b*\u0010\u0019J\u000f\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b+\u0010)R\"\u00101\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\rR\u0016\u00103\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010-R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108RD\u0010D\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;0:j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;`<8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b=\u0010>\u0012\u0004\bB\u0010C\u001a\u0004\b=\u0010?\"\u0004\b@\u0010ARD\u0010G\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;0:j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0;`<8\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b(\u0010>\u0012\u0004\bF\u0010C\u001a\u0004\b5\u0010?\"\u0004\bE\u0010A¨\u0006H"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "orientation", "<init>", "(Landroid/content/Context;I)V", "", "exist", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "recycler", "onDetachedFromWindow", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "computeVerticalScrollRange", "(Landroidx/recyclerview/widget/RecyclerView$State;)I", "computeVerticalScrollExtent", "computeVerticalScrollOffset", "parent", "Landroid/view/View;", "child", "Landroid/graphics/Rect;", "rect", "immediate", "focusedChildVisible", "requestChildRectangleOnScreen", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z", "fromEnd", "g", "(Z)Landroid/view/View;", "e", "()I", "f", "k", "a", "Z", "getImmediateScrollOnFocus", "()Z", "j", "immediateScrollOnFocus", "b", "hasAnchor", "Landroidx/recyclerview/widget/OrientationHelper;", "c", "Lm6/g;", "h", "()Landroidx/recyclerview/widget/OrientationHelper;", "scrollbarOrientation", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "Lkotlin/collections/ArrayList;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "setOnDetachedFromWindowListeners", "(Ljava/util/ArrayList;)V", "getOnDetachedFromWindowListeners$annotations", "()V", "onDetachedFromWindowListeners", "setOnAttachedToWindowListeners", "getOnAttachedToWindowListeners$annotations", "onAttachedToWindowListeners", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LinearRecyclerLayoutManager extends LinearLayoutManager implements RecyclerLayoutManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean immediateScrollOnFocus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean hasAnchor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 scrollbarOrientation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ArrayList<InterfaceC0107a<Unit>> onDetachedFromWindowListeners;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ArrayList<InterfaceC0107a<Unit>> onAttachedToWindowListeners;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager$a */
    /* JADX INFO: compiled from: LinearRecyclerLayoutManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroidx/recyclerview/widget/OrientationHelper;", "kotlin.jvm.PlatformType", "a", "()Landroidx/recyclerview/widget/OrientationHelper;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4268a extends Lambda implements InterfaceC0107a<OrientationHelper> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f10917i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4268a(int i9) {
            super(0);
            this.f10917i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OrientationHelper invoke() {
            return OrientationHelper.createOrientationHelper(LinearRecyclerLayoutManager.this, this.f10917i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearRecyclerLayoutManager(Context context, int i9) {
        super(context, i9, false);
        Intrinsics.m19859f(context, "context");
        this.scrollbarOrientation = LazyJVM.m21605a(new C4268a(i9));
        this.onDetachedFromWindowListeners = new ArrayList<>();
        this.onAttachedToWindowListeners = new ArrayList<>();
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: a */
    public void mo12005a(InterfaceC0107a<Unit> interfaceC0107a) {
        RecyclerLayoutManager.a.m12021a(this, interfaceC0107a);
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: b */
    public void mo12006b(InterfaceC0107a<Unit> interfaceC0107a) {
        RecyclerLayoutManager.a.m12022b(this, interfaceC0107a);
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: c */
    public ArrayList<InterfaceC0107a<Unit>> mo12007c() {
        return this.onAttachedToWindowListeners;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.m19859f(state, "state");
        return (this.hasAnchor ? m12014f(state) : super.computeVerticalScrollRange(state)) / 3;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        Intrinsics.m19859f(state, "state");
        int iM12013e = this.hasAnchor ? m12013e() : super.computeVerticalScrollOffset(state);
        int iComputeVerticalScrollRange = computeVerticalScrollRange(state) - m12019k();
        int iComputeVerticalScrollRange2 = computeVerticalScrollRange(state) - computeVerticalScrollExtent(state);
        if (iComputeVerticalScrollRange2 == 0) {
            return 0;
        }
        float f9 = iComputeVerticalScrollRange / iComputeVerticalScrollRange2;
        if (f9 == 0.0f) {
            return 0;
        }
        return (int) (iM12013e / f9);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        Intrinsics.m19859f(state, "state");
        int iM12014f = this.hasAnchor ? m12014f(state) : super.computeVerticalScrollRange(state);
        if (iM12014f <= m12019k()) {
            return 0;
        }
        return iM12014f;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: d */
    public ArrayList<InterfaceC0107a<Unit>> mo12008d() {
        return this.onDetachedFromWindowListeners;
    }

    /* JADX INFO: renamed from: e */
    public final int m12013e() {
        View viewM12015g;
        View viewM12015g2 = m12015g(false);
        if (viewM12015g2 == null || (viewM12015g = m12015g(true)) == null) {
            return 0;
        }
        OrientationHelper orientationHelperM12016h = m12016h();
        int iM2279c = _Ranges.m2279c(Math.min(getPosition(viewM12015g2), getPosition(viewM12015g)) - 1, 0);
        int iAbs = (Math.abs(getPosition(viewM12015g2) - getPosition(viewM12015g)) + 1) - (getPosition(viewM12015g2) == 0 ? 1 : 0);
        if (iAbs <= 0) {
            return 0;
        }
        return MathJVM.m812d((iM2279c * (Math.abs(orientationHelperM12016h.getDecoratedEnd(viewM12015g) - orientationHelperM12016h.getDecoratedStart(viewM12015g2)) / iAbs)) + (orientationHelperM12016h.getStartAfterPadding() - orientationHelperM12016h.getDecoratedStart(viewM12015g2)));
    }

    /* JADX INFO: renamed from: f */
    public final int m12014f(RecyclerView.State state) {
        View viewM12015g;
        View viewM12015g2;
        if (state.getItemCount() == 0 || (viewM12015g = m12015g(false)) == null || (viewM12015g2 = m12015g(true)) == null) {
            return 0;
        }
        OrientationHelper orientationHelperM12016h = m12016h();
        int iAbs = (Math.abs(getPosition(viewM12015g) - getPosition(viewM12015g2)) + 1) - (getPosition(viewM12015g) == 0 ? 1 : 0);
        int itemCount = state.getItemCount() - 1;
        if (iAbs <= 0 || itemCount <= 0) {
            return 0;
        }
        return (int) (((orientationHelperM12016h.getDecoratedEnd(viewM12015g2) - orientationHelperM12016h.getDecoratedStart(viewM12015g)) / iAbs) * itemCount);
    }

    /* JADX INFO: renamed from: g */
    public final View m12015g(boolean fromEnd) {
        OrientationHelper orientationHelperM12016h = m12016h();
        int startAfterPadding = orientationHelperM12016h.getStartAfterPadding();
        int endAfterPadding = orientationHelperM12016h.getEndAfterPadding();
        Progressions2 progressions2M2289m = fromEnd ? _Ranges.m2289m(getChildCount() - 1, 0) : _Ranges.m2291o(0, getChildCount());
        int first = progressions2M2289m.getFirst();
        int last = progressions2M2289m.getLast();
        int step = progressions2M2289m.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            View childAt = getChildAt(first);
            if (childAt != null && orientationHelperM12016h.getDecoratedEnd(childAt) >= startAfterPadding && orientationHelperM12016h.getDecoratedStart(childAt) <= endAfterPadding) {
                return childAt;
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    /* JADX INFO: renamed from: h */
    public final OrientationHelper m12016h() {
        Object value = this.scrollbarOrientation.getValue();
        Intrinsics.m19858e(value, "getValue(...)");
        return (OrientationHelper) value;
    }

    /* JADX INFO: renamed from: i */
    public final void m12017i(boolean exist) {
        this.hasAnchor = exist;
    }

    /* JADX INFO: renamed from: j */
    public final void m12018j(boolean z9) {
        this.immediateScrollOnFocus = z9;
    }

    /* JADX INFO: renamed from: k */
    public final int m12019k() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) {
        super.onAttachedToWindow(view);
        Iterator<T> it = mo12007c().iterator();
        while (it.hasNext()) {
            ((InterfaceC0107a) it.next()).invoke();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(view, recycler);
        Iterator<T> it = mo12008d().iterator();
        while (it.hasNext()) {
            ((InterfaceC0107a) it.next()).invoke();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView parent, View child, Rect rect, boolean immediate, boolean focusedChildVisible) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        Intrinsics.m19859f(rect, "rect");
        return super.requestChildRectangleOnScreen(parent, child, rect, immediate || this.immediateScrollOnFocus, focusedChildVisible);
    }
}
