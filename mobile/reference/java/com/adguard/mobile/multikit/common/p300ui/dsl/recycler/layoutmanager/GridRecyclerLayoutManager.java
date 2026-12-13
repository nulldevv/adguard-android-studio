package com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: GridRecyclerLayoutManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\t\u001a\b\u0018\u00010\bR\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\t\u001a\u00060\bR\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&R\"\u0010-\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,RD\u00109\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050/0.j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050/`08\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b1\u00102\u0012\u0004\b7\u00108\u001a\u0004\b3\u00104\"\u0004\b5\u00106RD\u0010=\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050/0.j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050/`08\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0004\b3\u00102\u0012\u0004\b<\u00108\u001a\u0004\b:\u00104\"\u0004\b;\u00106¨\u0006>"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/GridRecyclerLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Le7/E;", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "recycler", "onDetachedFromWindow", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V", "Landroid/view/View;", "focused", "", "focusDirection", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onFocusSearchFailed", "(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View;", "parent", "child", "Landroid/graphics/Rect;", "rect", "", "immediate", "focusedChildVisible", "requestChildRectangleOnScreen", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z", "fromPos", "direction", "f", "(II)I", "e", "(I)I", "from", TypedValues.Cycle.S_WAVE_OFFSET, "g", "(II)Z", "a", "Z", "getImmediateScrollOnFocus", "()Z", "h", "(Z)V", "immediateScrollOnFocus", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "c", "()Ljava/util/ArrayList;", "setOnAttachedToWindowListeners", "(Ljava/util/ArrayList;)V", "getOnAttachedToWindowListeners$annotations", "()V", "onAttachedToWindowListeners", DateTokenConverter.CONVERTER_KEY, "setOnDetachedFromWindowListeners", "getOnDetachedFromWindowListeners$annotations", "onDetachedFromWindowListeners", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GridRecyclerLayoutManager extends GridLayoutManager implements RecyclerLayoutManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean immediateScrollOnFocus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ArrayList<InterfaceC10177a<Unit>> onAttachedToWindowListeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ArrayList<InterfaceC10177a<Unit>> onDetachedFromWindowListeners;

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

    @Override // com.adguard.mobile.multikit.common.p300ui.dsl.recycler.layoutmanager.RecyclerLayoutManager
    /* JADX INFO: renamed from: d */
    public ArrayList<InterfaceC10177a<Unit>> mo23943d() {
        return this.onDetachedFromWindowListeners;
    }

    /* JADX INFO: renamed from: e */
    public final int m23944e(int direction) {
        if (getOrientation() == 1) {
            if (direction == 17) {
                return -1;
            }
            if (direction == 33) {
                return -getSpanCount();
            }
            if (direction == 66) {
                return 1;
            }
            if (direction != 130) {
                return 0;
            }
            return getSpanCount();
        }
        if (getOrientation() != 0) {
            return 0;
        }
        if (direction == 17) {
            return -getSpanCount();
        }
        if (direction == 33) {
            return -1;
        }
        if (direction != 66) {
            return direction != 130 ? 0 : 1;
        }
        return getSpanCount();
    }

    /* JADX INFO: renamed from: f */
    public final int m23945f(int fromPos, int direction) {
        int iM23944e = m23944e(direction);
        return m23946g(fromPos, iM23944e) ? fromPos : fromPos + iM23944e;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m23946g(int from, int offset) {
        if (Math.abs(offset) == 1) {
            int spanCount = (from % getSpanCount()) + offset;
            if (spanCount >= 0 && spanCount < getSpanCount()) {
                return false;
            }
        } else {
            int i10 = from + offset;
            if (i10 >= 0 || i10 < getSpanCount()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m23947h(boolean z9) {
        this.immediateScrollOnFocus = z9;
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

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View focused, int focusDirection, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics3.m34267g(focused, "focused");
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(state, "state");
        if (super.onFocusSearchFailed(focused, focusDirection, recycler, state) == null) {
            return null;
        }
        int position = getPosition(focused);
        int iM23945f = m23945f(position, focusDirection);
        PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(Math.min(position, iM23945f), Math.max(position, iM23945f));
        ArrayList arrayList = new ArrayList();
        for (Integer num : primitiveRanges2) {
            if (getSpanSizeLookup().getSpanSize(num.intValue()) != 1) {
                arrayList.add(num);
            }
        }
        int size = arrayList.size();
        int i10 = position > iM23945f ? iM23945f - size : iM23945f + size;
        View viewFindViewByPosition = findViewByPosition(i10);
        if (viewFindViewByPosition == null || !viewFindViewByPosition.isFocusable()) {
            i10--;
        }
        return findViewByPosition(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView parent, View child, Rect rect, boolean immediate, boolean focusedChildVisible) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        Intrinsics3.m34267g(rect, "rect");
        return super.requestChildRectangleOnScreen(parent, child, rect, immediate || this.immediateScrollOnFocus, focusedChildVisible);
    }
}
