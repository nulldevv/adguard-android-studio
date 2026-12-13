package p175R4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.snackbar.Snackbar;
import p026C5.Holder;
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

/* JADX INFO: renamed from: R4.g, reason: use source file name */
/* JADX INFO: compiled from: SwipeCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b\u0012\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J?\u0010.\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\"\u001a\u00020!2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0017H\u0014¢\u0006\u0004\b.\u0010/R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00101R(\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00101R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00101¨\u0006>"}, m34209d2 = {"LR4/g;", "LR4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "Li5/d;", "message", "LR4/e;", "futureMessageHandler", "actionId", "LN4/Z;", "direction", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "canSwipe", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LC5/a;", "isItemViewSwipeEnabledHolder", "LR4/f;", "cacheBackground", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "onSwiped", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/view/View;", "itemView", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dX", "isCurrentlyActive", "b", "(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V", "l", "Lkotlin/jvm/functions/Function1;", "m", "Li5/d;", "n", "I", "o", "p", "Lkotlin/jvm/functions/Function2;", "q", "r", "s", "LC5/a;", "t", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeCallback extends AbstractSwipeCallback {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final TextLambdaHolder message;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int actionId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Function1<UniversalViewHolder, EntityPositionInfo> processOnSwiped;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Function2<UniversalViewHolder, EntityPositionInfo, Unit> processOnSwipedUndo;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function1<Integer, Boolean> canSwipe;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Function1<Snackbar, Unit> snackCreated;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Function1<SwipeBackground, Unit> cacheBackground;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeCallback(Context context, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, TextLambdaHolder message, FutureTextHandler<?> futureTextHandler, @StringRes int i10, SwipeHandlers2 direction, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, Function1<? super Integer, Boolean> canSwipe, Function1<? super Snackbar, Unit> snackCreated, Holder<Boolean> isItemViewSwipeEnabledHolder, Function1<? super SwipeBackground, Unit> function1) {
        super(context, backgroundColorProvider, swipeContentProvider, direction, canSwipe, isItemViewSwipeEnabledHolder);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(backgroundColorProvider, "backgroundColorProvider");
        Intrinsics3.m34267g(swipeContentProvider, "swipeContentProvider");
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        Intrinsics3.m34267g(canSwipe, "canSwipe");
        Intrinsics3.m34267g(snackCreated, "snackCreated");
        Intrinsics3.m34267g(isItemViewSwipeEnabledHolder, "isItemViewSwipeEnabledHolder");
        this.backgroundColorProvider = backgroundColorProvider;
        this.message = message;
        this.actionId = i10;
        this.processOnSwiped = processOnSwiped;
        this.processOnSwipedUndo = function2;
        this.canSwipe = canSwipe;
        this.snackCreated = snackCreated;
        this.isItemViewSwipeEnabledHolder = isItemViewSwipeEnabledHolder;
        this.cacheBackground = function1;
    }

    @Override // p175R4.AbstractSwipeCallback
    /* JADX INFO: renamed from: b */
    public void mo10308b(View itemView, Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, boolean isCurrentlyActive) {
        Intrinsics3.m34267g(itemView, "itemView");
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        m10307a(canvas, viewHolder, itemView, dX);
        m10309c(canvas, viewHolder, itemView, dX);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        Function1<SwipeBackground, Unit> function1 = this.cacheBackground;
        if (function1 != null) {
            SwipeBackground.Companion companion = SwipeBackground.INSTANCE;
            ColorDrawable background = getBackground();
            SwipeContent drawnContent = getDrawnContent();
            boolean z9 = direction == 4;
            View itemView = viewHolder.itemView;
            Intrinsics3.m34266f(itemView, "itemView");
            function1.invoke(companion.m10323a(background, drawnContent, z9, itemView));
        }
        m10312f(viewHolder, this.message, null, Integer.valueOf(this.actionId), this.processOnSwiped, this.processOnSwipedUndo, this.snackCreated);
    }
}
