package p175R4;

import android.content.Context;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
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

/* JADX INFO: renamed from: R4.j, reason: use source file name */
/* JADX INFO: compiled from: SwipeToEditItemTouchHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BÑ\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b¢\u0006\u0004\b\u001d\u0010\u001eBÁ\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\u0004\b\u001d\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0017¢\u0006\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m34209d2 = {"LR4/j;", "Landroidx/recyclerview/widget/ItemTouchHelper;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "Li5/d;", "snackMessageText", "LR4/e;", "snackMessageFutureTextHandler", "snackActionText", "LN4/Z;", "direction", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "canSwipe", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LC5/a;", "isItemViewSwipeEnabledHolder", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "enabled", "a", "(Z)V", "Lkotlin/jvm/functions/Function1;", "b", "Li5/d;", "c", "I", DateTokenConverter.CONVERTER_KEY, "LC5/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeToEditItemTouchHelper extends ItemTouchHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextLambdaHolder snackMessageText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int snackActionText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SwipeToEditItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> function1, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> function2, TextLambdaHolder textLambdaHolder, FutureTextHandler<?> futureTextHandler, @StringRes int i10, SwipeHandlers2 swipeHandlers2, Function1<? super UniversalViewHolder, EntityPositionInfo> function3, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function4, Function1<? super Integer, Boolean> function5, Function1<? super Snackbar, Unit> function6, Holder<Boolean> holder) {
        Context context = recyclerView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        super(new CustomThresholdSwipeCallback(context, function1, function2, textLambdaHolder, futureTextHandler, i10, swipeHandlers2, 0.0d, function3, function4, function5, function6, holder, 128, null));
        this.backgroundColorProvider = function1;
        this.snackMessageText = textLambdaHolder;
        this.snackActionText = i10;
        this.isItemViewSwipeEnabledHolder = holder;
        attachToRecyclerView(recyclerView);
    }

    /* JADX INFO: renamed from: a */
    public final void m10330a(boolean enabled) {
        this.isItemViewSwipeEnabledHolder.m1362b(Boolean.valueOf(enabled));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeToEditItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, TextLambdaHolder snackMessageText, FutureTextHandler<?> futureTextHandler, int i10, SwipeHandlers2 direction, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, Function1<? super Integer, Boolean> canSwipe, Function1<? super Snackbar, Unit> snackCreated) {
        this(recyclerView, backgroundColorProvider, swipeContentProvider, snackMessageText, futureTextHandler, i10, direction, processOnSwiped, function2, canSwipe, snackCreated, new Holder(Boolean.TRUE));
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
