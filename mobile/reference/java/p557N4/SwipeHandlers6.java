package p557N4;

import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import p175R4.CustomSwipeItemTouchHelper;
import p175R4.CustomSwipeStrategy;
import p175R4.SwipeContent;
import p323e7.Unit;
import p365i5.TextLambdaHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.f, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001Jo\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR2\u0010$\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\u000b0\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R2\u0010(\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020%0\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R#\u0010*\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010!R#\u0010,\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010!R#\u0010.\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\f\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b-\u0010!¨\u0006/"}, m34209d2 = {"LN4/f;", "LN4/G;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lkotlin/Function1;", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "", "processSwipeIf", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LR4/b;", "k", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LR4/b;", "LR4/c;", "h", "LR4/c;", "n", "()LR4/c;", "customSwipeStrategy", "", IntegerTokenConverter.CONVERTER_KEY, "D", "customSwipeThresholdRatio", "LN4/S;", "j", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "setBackgroundColorProvider", "(Lkotlin/jvm/functions/Function1;)V", "backgroundColorProvider", "LR4/h;", "o", "setSwipeContentProvider", "swipeContentProvider", "l", "action", "q", "undo", "p", "swipeIf", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeHandlers6 extends SwipeHandlers {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final CustomSwipeStrategy customSwipeStrategy;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final double customSwipeThresholdRatio;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider;

    /* JADX INFO: renamed from: k */
    public final CustomSwipeItemTouchHelper m8781k(RecyclerView recycler, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> processOnSwipedUndo, Function1<? super Integer, Boolean> processSwipeIf, Function1<? super Snackbar, Unit> snackCreated) {
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        Intrinsics3.m34267g(processSwipeIf, "processSwipeIf");
        Intrinsics3.m34267g(snackCreated, "snackCreated");
        Function1<AbstractC1350S<?>, Integer> function1M8783m = m8783m();
        Function1<AbstractC1350S<?>, SwipeContent> function1M8785o = m8785o();
        TextLambdaHolder snackMessageText = getSnackMessageText();
        m8747e();
        return new CustomSwipeItemTouchHelper(recycler, function1M8783m, function1M8785o, snackMessageText, null, getSnackActionText(), getDirection(), processOnSwiped, processOnSwipedUndo, processSwipeIf, snackCreated, this.customSwipeStrategy, this.customSwipeThresholdRatio);
    }

    /* JADX INFO: renamed from: l */
    public final Function1<AbstractC1350S<?>, Unit> m8782l() {
        return m8744b();
    }

    /* JADX INFO: renamed from: m */
    public Function1<AbstractC1350S<?>, Integer> m8783m() {
        return this.backgroundColorProvider;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final CustomSwipeStrategy getCustomSwipeStrategy() {
        return this.customSwipeStrategy;
    }

    /* JADX INFO: renamed from: o */
    public Function1<AbstractC1350S<?>, SwipeContent> m8785o() {
        return this.swipeContentProvider;
    }

    /* JADX INFO: renamed from: p */
    public final Function1<AbstractC1350S<?>, Boolean> m8786p() {
        return m8749g();
    }

    /* JADX INFO: renamed from: q */
    public final Function1<AbstractC1350S<?>, Unit> m8787q() {
        return m8750h();
    }
}
