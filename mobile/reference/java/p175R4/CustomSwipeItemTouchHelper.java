package p175R4;

import android.content.Context;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p323e7.NoWhenBranchMatchedException;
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

/* JADX INFO: renamed from: R4.b, reason: use source file name */
/* JADX INFO: compiled from: CustomSwipeItemTouchHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0011\u0018\u00002\u00020\u0001Bï\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0004\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%BÑ\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0004\u0012\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0004\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150\u0004\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010&J\u0015\u0010(\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, m34209d2 = {"LR4/b;", "Landroidx/recyclerview/widget/ItemTouchHelper;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "Li5/d;", "snackMessageText", "LR4/e;", "snackMessageFutureTextHandler", "snackActionText", "LN4/Z;", "direction", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "Le7/E;", "processOnSwipedUndo", "", "canSwipe", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "LC5/a;", "isItemViewSwipeEnabledHolder", "LC5/b;", "LR4/f;", "swipeBackgroundHolder", "LR4/c;", "swipeStrategy", "", "customSwipeThresholdRatio", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;LC5/b;LR4/c;D)V", "(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LR4/c;D)V", "enabled", "a", "(Z)V", "Lkotlin/jvm/functions/Function1;", "b", "Li5/d;", "c", "I", DateTokenConverter.CONVERTER_KEY, "LC5/a;", "e", "LC5/b;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomSwipeItemTouchHelper extends ItemTouchHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextLambdaHolder snackMessageText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int snackActionText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<SwipeBackground> swipeBackgroundHolder;

    /* JADX INFO: renamed from: R4.b$a */
    /* JADX INFO: compiled from: CustomSwipeItemTouchHelper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LR4/f;", "it", "Le7/E;", "a", "(LR4/f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SwipeBackground, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SwipeBackground> f8806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OptionalHolder<SwipeBackground> optionalHolder) {
            super(1);
            this.f8806e = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m10316a(SwipeBackground it) {
            Intrinsics3.m34267g(it, "it");
            this.f8806e.m1367e(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SwipeBackground swipeBackground) {
            m10316a(swipeBackground);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: R4.b$b */
    /* JADX INFO: compiled from: CustomSwipeItemTouchHelper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8807a;

        static {
            int[] iArr = new int[CustomSwipeStrategy.values().length];
            try {
                iArr[CustomSwipeStrategy.Remove.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomSwipeStrategy.Edit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8807a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CustomSwipeItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> function1, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> function2, TextLambdaHolder textLambdaHolder, FutureTextHandler<?> futureTextHandler, @StringRes int i10, SwipeHandlers2 swipeHandlers2, Function1<? super UniversalViewHolder, EntityPositionInfo> function3, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function4, Function1<? super Integer, Boolean> function5, Function1<? super Snackbar, Unit> function6, Holder<Boolean> holder, OptionalHolder<SwipeBackground> optionalHolder, CustomSwipeStrategy customSwipeStrategy, double d10) {
        ItemTouchHelper.Callback swipeCallback;
        int i11 = b.f8807a[customSwipeStrategy.ordinal()];
        if (i11 == 1) {
            Context context = recyclerView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            swipeCallback = new SwipeCallback(context, function1, function2, textLambdaHolder, futureTextHandler, i10, swipeHandlers2, function3, function4, function5, function6, holder, new a(optionalHolder));
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Context context2 = recyclerView.getContext();
            Intrinsics3.m34264d(context2);
            swipeCallback = new CustomThresholdSwipeCallback(context2, function1, function2, textLambdaHolder, futureTextHandler, i10, swipeHandlers2, d10, function3, function4, function5, function6, holder);
        }
        super(swipeCallback);
        this.backgroundColorProvider = function1;
        this.snackMessageText = textLambdaHolder;
        this.snackActionText = i10;
        this.isItemViewSwipeEnabledHolder = holder;
        this.swipeBackgroundHolder = optionalHolder;
        attachToRecyclerView(recyclerView);
    }

    /* JADX INFO: renamed from: a */
    public final void m10315a(boolean enabled) {
        this.isItemViewSwipeEnabledHolder.m1362b(Boolean.valueOf(enabled));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomSwipeItemTouchHelper(RecyclerView recyclerView, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, TextLambdaHolder snackMessageText, FutureTextHandler<?> futureTextHandler, int i10, SwipeHandlers2 direction, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, Function1<? super Integer, Boolean> canSwipe, Function1<? super Snackbar, Unit> snackCreated, CustomSwipeStrategy swipeStrategy, double d10) {
        this(recyclerView, backgroundColorProvider, swipeContentProvider, snackMessageText, futureTextHandler, i10, direction, processOnSwiped, function2, canSwipe, snackCreated, new Holder(Boolean.TRUE), new OptionalHolder(null, 1, null), swipeStrategy, d10);
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(backgroundColorProvider, "backgroundColorProvider");
        Intrinsics3.m34267g(swipeContentProvider, "swipeContentProvider");
        Intrinsics3.m34267g(snackMessageText, "snackMessageText");
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        Intrinsics3.m34267g(canSwipe, "canSwipe");
        Intrinsics3.m34267g(snackCreated, "snackCreated");
        Intrinsics3.m34267g(swipeStrategy, "swipeStrategy");
    }
}
