package p175R4;

import android.content.Context;
import android.graphics.Canvas;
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
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R4.d, reason: use source file name */
/* JADX INFO: compiled from: CustomThresholdSwipeCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0010\u0018\u0000 L2\u00020\u0001:\u0001MBÙ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0004\u0012\u001a\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u0004\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00170\u0004\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010*J?\u00103\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u0010\"\u001a\u00020!2\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020\u0019H\u0014¢\u0006\u0004\b3\u00104J'\u00106\u001a\u00020\u00172\u0006\u00105\u001a\u00020\u00192\u0006\u00101\u001a\u00020%2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b8\u00109R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;R(\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010;R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00170\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010;R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, m34209d2 = {"LR4/d;", "LR4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "Li5/d;", "message", "LR4/e;", "futureMessageHandler", "actionId", "LN4/Z;", "direction", "", "onSwipedInvokedWidthRatio", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "canSwipe", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LC5/a;", "isItemViewSwipeEnabledHolder", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "onSwiped", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "getSwipeThreshold", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F", "defaultValue", "getSwipeVelocityThreshold", "(F)F", "Landroid/view/View;", "itemView", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "dX", "isCurrentlyActive", "b", "(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V", "currentlyActive", "h", "(ZFLandroid/view/View;)V", "g", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "l", "Lkotlin/jvm/functions/Function1;", "m", "Li5/d;", "n", "I", "o", "D", "p", "q", "Lkotlin/jvm/functions/Function2;", "r", "s", "t", "LC5/a;", "u", "Z", "swipeShouldBeHandled", "v", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class CustomThresholdSwipeCallback extends AbstractSwipeCallback {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final TextLambdaHolder message;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int actionId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final double onSwipedInvokedWidthRatio;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Function1<UniversalViewHolder, EntityPositionInfo> processOnSwiped;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function2<UniversalViewHolder, EntityPositionInfo, Unit> processOnSwipedUndo;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Function1<Integer, Boolean> canSwipe;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Function1<Snackbar, Unit> snackCreated;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean swipeShouldBeHandled;

    public /* synthetic */ CustomThresholdSwipeCallback(Context context, Function1 function1, Function1 function2, TextLambdaHolder textLambdaHolder, FutureTextHandler futureTextHandler, int i10, SwipeHandlers2 swipeHandlers2, double d10, Function1 function3, Function2 function4, Function1 function5, Function1 function6, Holder holder, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, function2, textLambdaHolder, futureTextHandler, i10, swipeHandlers2, (i11 & 128) != 0 ? 0.4d : d10, function3, function4, function5, function6, holder);
    }

    @Override // p175R4.AbstractSwipeCallback
    /* JADX INFO: renamed from: b */
    public void mo10308b(View itemView, Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, boolean isCurrentlyActive) {
        Intrinsics3.m34267g(itemView, "itemView");
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        if (dX != 0.0f) {
            m10318h(isCurrentlyActive, dX, itemView);
        } else if (!isCurrentlyActive && this.swipeShouldBeHandled) {
            m10317g(viewHolder);
        }
        m10307a(canvas, viewHolder, itemView, dX);
        m10309c(canvas, viewHolder, itemView, dX);
    }

    /* JADX INFO: renamed from: g */
    public final void m10317g(RecyclerView.ViewHolder viewHolder) {
        if (this.swipeShouldBeHandled) {
            m10312f(viewHolder, this.message, null, Integer.valueOf(this.actionId), this.processOnSwiped, this.processOnSwipedUndo, this.snackCreated);
            this.swipeShouldBeHandled = false;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        return 1.0f;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public float getSwipeVelocityThreshold(float defaultValue) {
        return super.getSwipeVelocityThreshold(0.0f);
    }

    /* JADX INFO: renamed from: h */
    public final void m10318h(boolean currentlyActive, float dX, View itemView) {
        if (currentlyActive) {
            this.swipeShouldBeHandled = ((double) Math.abs((int) dX)) > ((double) itemView.getWidth()) * this.onSwipedInvokedWidthRatio;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        m10317g(viewHolder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomThresholdSwipeCallback(Context context, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, TextLambdaHolder message, FutureTextHandler<?> futureTextHandler, @StringRes int i10, SwipeHandlers2 direction, double d10, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, Function1<? super Integer, Boolean> canSwipe, Function1<? super Snackbar, Unit> snackCreated, Holder<Boolean> isItemViewSwipeEnabledHolder) {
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
        this.onSwipedInvokedWidthRatio = d10;
        this.processOnSwiped = processOnSwiped;
        this.processOnSwipedUndo = function2;
        this.canSwipe = canSwipe;
        this.snackCreated = snackCreated;
        this.isItemViewSwipeEnabledHolder = isItemViewSwipeEnabledHolder;
    }
}
