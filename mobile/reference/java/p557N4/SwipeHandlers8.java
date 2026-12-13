package p557N4;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.snackbar.Snackbar;
import p175R4.SwipeContent;
import p175R4.SwipeToRemoveItemTouchHelper;
import p323e7.Unit;
import p365i5.TextLambdaHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.m, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jo\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u001c\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR#\u0010\u001e\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR#\u0010 \u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006!"}, m34209d2 = {"LN4/m;", "LN4/d0;", "LN4/Z;", "direction", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(LN4/Z;Landroid/content/Context;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lkotlin/Function1;", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "", "processSwipeIf", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LR4/k;", "o", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LR4/k;", "LN4/S;", "p", "()Lkotlin/jvm/functions/Function1;", "action", "r", "undo", "q", "swipeIf", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeHandlers8 extends SwipeHandlers5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeHandlers8(SwipeHandlers2 direction, Context context) {
        super(direction, context);
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: o */
    public final SwipeToRemoveItemTouchHelper m8803o(RecyclerView recycler, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> processOnSwipedUndo, Function1<? super Integer, Boolean> processSwipeIf, Function1<? super Snackbar, Unit> snackCreated) {
        Intrinsics3.m34267g(recycler, "recycler");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        Intrinsics3.m34267g(processSwipeIf, "processSwipeIf");
        Intrinsics3.m34267g(snackCreated, "snackCreated");
        Function1<AbstractC1350S<?>, Integer> function1M8769m = m8769m();
        Function1<AbstractC1350S<?>, SwipeContent> function1M8770n = m8770n();
        TextLambdaHolder snackMessageText = getSnackMessageText();
        m8747e();
        return new SwipeToRemoveItemTouchHelper(recycler, function1M8769m, function1M8770n, snackMessageText, null, getSnackActionText(), getDirection(), processOnSwiped, processOnSwipedUndo, processSwipeIf, snackCreated);
    }

    /* JADX INFO: renamed from: p */
    public final Function1<AbstractC1350S<?>, Unit> m8804p() {
        return m8744b();
    }

    /* JADX INFO: renamed from: q */
    public final Function1<AbstractC1350S<?>, Boolean> m8805q() {
        return m8749g();
    }

    /* JADX INFO: renamed from: r */
    public final Function1<AbstractC1350S<?>, Unit> m8806r() {
        return m8750h();
    }
}
