package p175R4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.android.material.snackbar.Snackbar;
import p026C5.C0280c;
import p026C5.Holder;
import p266a5.Snack;
import p281b5.DefaultSnackbarWrapper;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p363i3.C8495b;
import p365i5.TextLambdaHolder;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p538y3.DimensionExtensions;
import p557N4.AbstractC1350S;
import p557N4.EntityPositionInfo;
import p557N4.SwipeHandlers2;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractSwipeCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u0004\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010&J?\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\fH$¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH\u0004¢\u0006\u0004\b+\u0010,J/\u0010-\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001fH\u0004¢\u0006\u0004\b-\u0010,J\u0081\u0001\u0010:\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.2\f\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u0001002\n\b\u0001\u00102\u001a\u0004\u0018\u00010\u00062\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u0001040\u00042\u001a\u00107\u001a\u0016\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020$\u0018\u0001062\u0014\u00109\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020$\u0018\u00010\u0004H\u0004¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010<\u001a\u0004\b=\u0010>R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010?R$\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\b0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010?R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010F\u001a\u00020C8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b:\u0010D\u001a\u0004\b@\u0010ER(\u0010K\u001a\u0004\u0018\u00010\b2\b\u0010G\u001a\u0004\u0018\u00010\b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bA\u0010JR\u001c\u0010N\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001b\u0010W\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006\\"}, m34209d2 = {"LR4/a;", "Landroidx/recyclerview/widget/ItemTouchHelper$SimpleCallback;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "LN4/S;", "", "backgroundColorProvider", "LR4/h;", "swipeContentProvider", "LN4/Z;", "direction", "", "canSwipe", "LC5/a;", "isItemViewSwipeEnabledHolder", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LN4/Z;Lkotlin/jvm/functions/Function1;LC5/a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", TypedValues.Attributes.S_TARGET, "onMove", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "getSwipeDirs", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I", "isItemViewSwipeEnabled", "()Z", "Landroid/graphics/Canvas;", "canvas", "", "dX", "dY", "actionState", "isCurrentlyActive", "Le7/E;", "onChildDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V", "Landroid/view/View;", "itemView", "b", "(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V", "a", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;F)V", "c", "Li5/d;", "message", "LR4/e;", "futureMessageHandler", "actionId", "LN4/e0;", "LN4/I;", "processOnSwiped", "Lkotlin/Function2;", "processOnSwipedUndo", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "f", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Li5/d;LR4/e;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", DateTokenConverter.CONVERTER_KEY, "e", "LC5/a;", "Landroid/graphics/drawable/ColorDrawable;", "Landroid/graphics/drawable/ColorDrawable;", "()Landroid/graphics/drawable/ColorDrawable;", "background", "<set-?>", "g", "LR4/h;", "()LR4/h;", "drawnContent", "h", "LN4/S;", "cachedContentEntity", IntegerTokenConverter.CONVERTER_KEY, "F", "elevation", "Lm3/L;", "j", "Le7/g;", "getSerialToGetFutureResult", "()Lm3/L;", "serialToGetFutureResult", "LR4/i;", "k", "LR4/i;", "drawContext", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractSwipeCallback extends ItemTouchHelper.SimpleCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<AbstractC1350S<?>, SwipeContent> swipeContentProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<Integer, Boolean> canSwipe;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Holder<Boolean> isItemViewSwipeEnabledHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ColorDrawable background;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public SwipeContent drawnContent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public AbstractC1350S<?> cachedContentEntity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final float elevation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 serialToGetFutureResult;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SwipeContent2 drawContext;

    /* JADX INFO: renamed from: R4.a$a */
    /* JADX INFO: compiled from: AbstractSwipeCallback.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function2<UniversalViewHolder, EntityPositionInfo, Unit> f8797e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UniversalViewHolder f8798i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EntityPositionInfo f8799j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> function2, UniversalViewHolder universalViewHolder, EntityPositionInfo entityPositionInfo) {
            super(1);
            this.f8797e = function2;
            this.f8798i = universalViewHolder;
            this.f8799j = entityPositionInfo;
        }

        /* JADX INFO: renamed from: a */
        public final void m10313a(View it) {
            Intrinsics3.m34267g(it, "it");
            this.f8797e.mo40893invoke(this.f8798i, this.f8799j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m10313a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: R4.a$b */
    /* JADX INFO: compiled from: AbstractSwipeCallback.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {

        /* JADX INFO: renamed from: e */
        public static final b f8800e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).mo34954b("get-future-result");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractSwipeCallback(Context context, Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider, Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider, SwipeHandlers2 direction, Function1<? super Integer, Boolean> canSwipe, Holder<Boolean> isItemViewSwipeEnabledHolder) {
        super(0, direction.getValue());
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(backgroundColorProvider, "backgroundColorProvider");
        Intrinsics3.m34267g(swipeContentProvider, "swipeContentProvider");
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(canSwipe, "canSwipe");
        Intrinsics3.m34267g(isItemViewSwipeEnabledHolder, "isItemViewSwipeEnabledHolder");
        this.context = context;
        this.backgroundColorProvider = backgroundColorProvider;
        this.swipeContentProvider = swipeContentProvider;
        this.canSwipe = canSwipe;
        this.isItemViewSwipeEnabledHolder = isItemViewSwipeEnabledHolder;
        this.background = new ColorDrawable();
        this.elevation = DimensionExtensions.m40373b(context, C8495b.f33128g1);
        this.serialToGetFutureResult = LazyJVM.m27662b(b.f8800e);
        this.drawContext = new SwipeContent2(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m10307a(Canvas canvas, RecyclerView.ViewHolder viewHolder, View itemView, float dX) {
        C0280c<AbstractC1350S<?>> c0280cM8776c;
        AbstractC1350S<?> abstractC1350SM1369a;
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        Intrinsics3.m34267g(itemView, "itemView");
        if (dX > 0.0f) {
            itemView.setElevation(this.elevation);
            this.background.setBounds(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + ((int) dX), itemView.getBottom());
        } else if (dX < 0.0f) {
            itemView.setElevation(this.elevation);
            this.background.setBounds(itemView.getRight() + ((int) dX), itemView.getTop(), itemView.getRight(), itemView.getBottom());
        } else {
            this.background.setBounds(0, 0, 0, 0);
            itemView.setElevation(0.0f);
        }
        UniversalViewHolder universalViewHolder = viewHolder instanceof UniversalViewHolder ? (UniversalViewHolder) viewHolder : null;
        if (universalViewHolder != null && (c0280cM8776c = universalViewHolder.m8776c()) != null && (abstractC1350SM1369a = c0280cM8776c.m1369a()) != null) {
            this.background.setColor(this.backgroundColorProvider.invoke(abstractC1350SM1369a).intValue());
        }
        this.background.draw(canvas);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo10308b(View itemView, Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, boolean isCurrentlyActive);

    /* JADX INFO: renamed from: c */
    public final void m10309c(Canvas canvas, RecyclerView.ViewHolder viewHolder, View itemView, float dX) {
        C0280c<AbstractC1350S<?>> c0280cM8776c;
        AbstractC1350S<?> abstractC1350SM1369a;
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        Intrinsics3.m34267g(itemView, "itemView");
        if (dX == 0.0f) {
            return;
        }
        UniversalViewHolder universalViewHolder = viewHolder instanceof UniversalViewHolder ? (UniversalViewHolder) viewHolder : null;
        if (universalViewHolder == null || (c0280cM8776c = universalViewHolder.m8776c()) == null || (abstractC1350SM1369a = c0280cM8776c.m1369a()) == null) {
            this.drawnContent = null;
            this.cachedContentEntity = null;
            return;
        }
        if (this.drawnContent == null || abstractC1350SM1369a != this.cachedContentEntity) {
            this.drawnContent = this.swipeContentProvider.invoke(abstractC1350SM1369a);
            this.cachedContentEntity = abstractC1350SM1369a;
        }
        SwipeContent swipeContent = this.drawnContent;
        if (swipeContent != null) {
            swipeContent.mo10324a(canvas, new Rect(itemView.getLeft(), itemView.getTop(), itemView.getRight(), itemView.getBottom()), dX < 0.0f, this.drawContext);
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ColorDrawable getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SwipeContent getDrawnContent() {
        return this.drawnContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m10312f(RecyclerView.ViewHolder viewHolder, TextLambdaHolder message, FutureTextHandler<?> futureMessageHandler, @StringRes Integer actionId, Function1<? super UniversalViewHolder, EntityPositionInfo> processOnSwiped, Function2<? super UniversalViewHolder, ? super EntityPositionInfo, Unit> processOnSwipedUndo, Function1<? super Snackbar, Unit> snackCreated) {
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(processOnSwiped, "processOnSwiped");
        UniversalViewHolder universalViewHolder = viewHolder instanceof UniversalViewHolder ? (UniversalViewHolder) viewHolder : null;
        if (universalViewHolder == null) {
            return;
        }
        EntityPositionInfo entityPositionInfoInvoke = processOnSwiped.invoke(universalViewHolder);
        CharSequence charSequenceM29807k = message.m29807k();
        if (charSequenceM29807k == null || charSequenceM29807k.length() == 0) {
            return;
        }
        View itemView = viewHolder.itemView;
        Intrinsics3.m34266f(itemView, "itemView");
        Snack snack = (Snack) new Snack(itemView).m14364t(charSequenceM29807k);
        if (entityPositionInfoInvoke != null && processOnSwipedUndo != null && actionId != null) {
            snack.m14378D(actionId.intValue(), new a(processOnSwipedUndo, universalViewHolder, entityPositionInfoInvoke));
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = snack.m14355j();
        if (defaultSnackbarWrapperM14355j != null && snackCreated != null) {
            snackCreated.invoke(defaultSnackbarWrapperM14355j.getSnackbar());
        }
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback
    public int getSwipeDirs(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        if (this.isItemViewSwipeEnabledHolder.m1361a().booleanValue() && this.canSwipe.invoke(Integer.valueOf(viewHolder.getAdapterPosition())).booleanValue()) {
            return super.getSwipeDirs(recyclerView, viewHolder);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean isItemViewSwipeEnabled() {
        return this.isItemViewSwipeEnabledHolder.m1361a().booleanValue();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float dX, float dY, int actionState, boolean isCurrentlyActive) {
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        super.onChildDraw(canvas, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
        View itemView = viewHolder.itemView;
        Intrinsics3.m34266f(itemView, "itemView");
        int iSave = canvas.save();
        try {
            if (dX > 0.0f) {
                canvas.clipRect(itemView.getLeft(), itemView.getTop(), itemView.getLeft() + dX, itemView.getBottom());
            } else if (dX < 0.0f) {
                canvas.clipRect(itemView.getRight() + dX, itemView.getTop(), itemView.getRight(), itemView.getBottom());
            }
            mo10308b(itemView, canvas, recyclerView, viewHolder, dX, isCurrentlyActive);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics3.m34267g(recyclerView, "recyclerView");
        Intrinsics3.m34267g(viewHolder, "viewHolder");
        Intrinsics3.m34267g(target, "target");
        return true;
    }
}
