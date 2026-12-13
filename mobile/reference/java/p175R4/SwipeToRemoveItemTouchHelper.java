package p175R4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p323e7.Tuples;
import p323e7.Unit;
import p365i5.TextLambdaHolder;
import p557N4.AbstractC1350S;
import p557N4.EntityPositionInfo;
import p557N4.SwipeHandlers2;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R4.k, reason: use source file name */
/* JADX INFO: compiled from: SwipeToRemoveItemTouchHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bß\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u0004\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b \u0010!BÁ\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u0004\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\u0004\b \u0010\"J\u0015\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\u00020\u00152\u0006\u0010$\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010-0,2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/J#\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060,2\u0006\u0010'\u001a\u00020\u0002H\u0002¢\u0006\u0004\b0\u0010/J+\u00105\u001a\u00020\u0015*\u0002012\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00108R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00109R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00107R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m34209d2 = {"LR4/k;", "Landroidx/recyclerview/widget/ItemTouchHelper;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "Li5/d;", "snackMessageText", "LR4/e;", "snackMessageFutureTextHandler", "snackActionText", "LN4/Z;", "direction", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "", "canSwipe", "LC5/a;", "isItemViewSwipeEnabledHolder", "LC5/b;", "LR4/f;", "swipeBackgroundHolder", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;LC5/b;)V", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "enabled", "c", "(Z)V", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Le7/n;", "Landroid/view/View;", "a", "(Landroidx/recyclerview/widget/RecyclerView;)Le7/n;", "b", "Landroid/graphics/drawable/Drawable;", "canvas", "top", "bottom", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;II)V", "Lkotlin/jvm/functions/Function1;", "Li5/d;", "I", "e", "LC5/a;", "f", "LC5/b;", "LR4/i;", "g", "LR4/i;", "drawContext", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeToRemoveItemTouchHelper extends ItemTouchHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextLambdaHolder snackMessageText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int snackActionText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Integer, Boolean> canSwipe;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<SwipeBackground> swipeBackgroundHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SwipeContent2 drawContext;

    /* JADX INFO: renamed from: R4.k$a */
    /* JADX INFO: compiled from: SwipeToRemoveItemTouchHelper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LR4/f;", "it", "Le7/E;", "a", "(LR4/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SwipeBackground, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SwipeBackground> f8851e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OptionalHolder<SwipeBackground> optionalHolder) {
            super(1);
            this.f8851e = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m10335a(SwipeBackground it) {
            Intrinsics3.m34267g(it, "it");
            this.f8851e.m1367e(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SwipeBackground swipeBackground) {
            m10335a(swipeBackground);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeToRemoveItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> function1, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> function2, TextLambdaHolder textLambdaHolder, FutureTextHandler<?> futureTextHandler, @StringRes int i10, SwipeHandlers2 swipeHandlers2, Function1<? super UniversalViewHolder, EntityPositionInfo> function3, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function4, Function1<? super Snackbar, Unit> function5, Function1<? super Integer, Boolean> function6, Holder<Boolean> holder, OptionalHolder<SwipeBackground> optionalHolder) {
        Context context = recyclerView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        super(new SwipeCallback(context, function1, function2, textLambdaHolder, futureTextHandler, i10, swipeHandlers2, function3, function4, function6, function5, holder, new a(optionalHolder)));
        this.backgroundColorProvider = function1;
        this.snackMessageText = textLambdaHolder;
        this.snackActionText = i10;
        this.canSwipe = function6;
        this.isItemViewSwipeEnabledHolder = holder;
        this.swipeBackgroundHolder = optionalHolder;
        Context context2 = recyclerView.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.drawContext = new SwipeContent2(context2);
        attachToRecyclerView(recyclerView);
    }

    /* JADX INFO: renamed from: a */
    public final Tuples<View, View> m10331a(RecyclerView recyclerView) {
        View view;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        View view2 = null;
        if (layoutManager != null) {
            int childCount = layoutManager.getChildCount();
            View view3 = null;
            view = null;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = layoutManager.getChildAt(i10);
                if (childAt != null) {
                    Intrinsics3.m34264d(childAt);
                    Integer numValueOf = Integer.valueOf(recyclerView.getChildAdapterPosition(childAt));
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == -1 || !this.canSwipe.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        if (childAt.getTranslationY() < 0.0f) {
                            view3 = childAt;
                        } else if (childAt.getTranslationY() > 0.0f && view == null) {
                            view = childAt;
                        }
                    }
                }
            }
            view2 = view3;
        } else {
            view = null;
        }
        return new Tuples<>(view2, view);
    }

    /* JADX INFO: renamed from: b */
    public final Tuples<Integer, Integer> m10332b(RecyclerView parent) {
        int i10;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Tuples<View, View> tuplesM10331a = m10331a(parent);
        View viewM27664a = tuplesM10331a.m27664a();
        View viewM27665b = tuplesM10331a.m27665b();
        int i11 = 0;
        if (viewM27664a != null && viewM27665b != null) {
            int bottom = viewM27664a.getBottom() + ((int) viewM27664a.getTranslationY());
            ViewGroup.LayoutParams layoutParams = viewM27664a.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i12 = bottom + (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0);
            int top = viewM27665b.getTop() + ((int) viewM27665b.getTranslationY());
            ViewGroup.LayoutParams layoutParams2 = viewM27665b.getLayoutParams();
            marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            i10 = top - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            i11 = i12;
        } else if (viewM27664a != null) {
            int bottom2 = viewM27664a.getBottom() + ((int) viewM27664a.getTranslationY());
            ViewGroup.LayoutParams layoutParams3 = viewM27664a.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i13 = bottom2 + (marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
            int bottom3 = viewM27664a.getBottom();
            ViewGroup.LayoutParams layoutParams4 = viewM27664a.getLayoutParams();
            marginLayoutParams = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            i11 = i13;
            i10 = (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + bottom3;
        } else if (viewM27665b != null) {
            int top2 = viewM27665b.getTop();
            ViewGroup.LayoutParams layoutParams5 = viewM27665b.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            int i14 = top2 - (marginLayoutParams4 != null ? marginLayoutParams4.topMargin : 0);
            int top3 = viewM27665b.getTop() + ((int) viewM27665b.getTranslationY());
            ViewGroup.LayoutParams layoutParams6 = viewM27665b.getLayoutParams();
            marginLayoutParams = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
            i10 = top3 - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            i11 = i14;
        } else {
            i10 = 0;
        }
        return new Tuples<>(Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public final void m10333c(boolean enabled) {
        this.isItemViewSwipeEnabledHolder.m1362b(Boolean.valueOf(enabled));
    }

    /* JADX INFO: renamed from: d */
    public final void m10334d(Drawable drawable, Canvas canvas, int i10, int i11) {
        drawable.setBounds(drawable.getBounds().left, i10, drawable.getBounds().right, i11);
        drawable.draw(canvas);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas c10, RecyclerView parent, RecyclerView.State state) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(state, "state");
        RecyclerView.ItemAnimator itemAnimator = parent.getItemAnimator();
        if (itemAnimator != null) {
            SwipeBackground swipeBackgroundM1363a = this.swipeBackgroundHolder.m1363a();
            if (swipeBackgroundM1363a == null || !itemAnimator.isRunning()) {
                this.swipeBackgroundHolder.m1366d();
            } else {
                Tuples<Integer, Integer> tuplesM10332b = m10332b(parent);
                int iIntValue = tuplesM10332b.m27664a().intValue();
                int iIntValue2 = tuplesM10332b.m27665b().intValue();
                Drawable background = swipeBackgroundM1363a.getBackground();
                if (background != null) {
                    m10334d(background, c10, iIntValue, iIntValue2);
                }
                SwipeContent content = swipeBackgroundM1363a.getContent();
                if (content != null) {
                    int iSave = c10.save();
                    try {
                        c10.clipRect(swipeBackgroundM1363a.getItemBounds().left, iIntValue, swipeBackgroundM1363a.getItemBounds().right, iIntValue2);
                        content.mo10324a(c10, swipeBackgroundM1363a.getItemBounds(), swipeBackgroundM1363a.getLeftSwipe(), this.drawContext);
                        c10.restoreToCount(iSave);
                    } catch (Throwable th) {
                        c10.restoreToCount(iSave);
                        throw th;
                    }
                }
            }
        }
        super.onDraw(c10, parent, state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeToRemoveItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, TextLambdaHolder snackMessageText, FutureTextHandler<?> futureTextHandler, int i10, SwipeHandlers2 direction, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, Function1<? super Integer, Boolean> canSwipe, Function1<? super Snackbar, Unit> snackCreated) {
        this(recyclerView, backgroundColorProvider, swipeContentProvider, snackMessageText, futureTextHandler, i10, direction, processOnSwiped, function2, snackCreated, canSwipe, new Holder(Boolean.TRUE), new OptionalHolder(null, 1, null));
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(backgroundColorProvider, "backgroundColorProvider");
        Intrinsics3.m34267g(swipeContentProvider, "swipeContentProvider");
        Intrinsics3.m34267g(snackMessageText, "snackMessageText");
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        Intrinsics3.m34267g(canSwipe, "canSwipe");
        Intrinsics3.m34267g(snackCreated, "snackCreated");
    }
}
