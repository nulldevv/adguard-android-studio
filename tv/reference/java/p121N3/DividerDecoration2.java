package p121N3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import p362l2.C6504d;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N3.a, reason: use source file name */
/* JADX INFO: compiled from: DividerDecoration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR*\u0010\n\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R0\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0&j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, m19802d2 = {"LN3/a;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function1;", "", "LL3/p;", "getEntityForSwipedView", "Lkotlin/Function2;", "", "hideIf", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "Lm6/E;", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V", "position", "a", "(ILandroidx/recyclerview/widget/RecyclerView;)Z", "Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function2;", "Landroid/graphics/drawable/Drawable;", "c", "Landroid/graphics/drawable/Drawable;", "divider", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/HashMap;", "dividerStates", "e", "Landroid/graphics/Rect;", "bounds", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class DividerDecoration2 extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<Integer, RecyclerEntities3<?>> getEntityForSwipedView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<RecyclerEntities3<?>, Integer, Boolean> hideIf;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Drawable divider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HashMap<Integer, Boolean> dividerStates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Rect bounds;

    /* JADX WARN: Multi-variable type inference failed */
    public DividerDecoration2(Context context, Function1<? super Integer, ? extends RecyclerEntities3<?>> getEntityForSwipedView, Function2<? super RecyclerEntities3<?>, ? super Integer, Boolean> hideIf) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(getEntityForSwipedView, "getEntityForSwipedView");
        Intrinsics.m19859f(hideIf, "hideIf");
        this.getEntityForSwipedView = getEntityForSwipedView;
        this.hideIf = hideIf;
        this.divider = ContextCompat.getDrawable(context, C6504d.f16999b);
        this.dividerStates = new HashMap<>();
        this.bounds = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4538a(int position, RecyclerView parent) {
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            if (position == adapter.getItemCount() - 1) {
                return false;
            }
            RecyclerEntities3<?> recyclerEntities3Invoke = this.getEntityForSwipedView.invoke(Integer.valueOf(position));
            if (recyclerEntities3Invoke != null && this.hideIf.mo26418invoke(recyclerEntities3Invoke, Integer.valueOf(position)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.m19859f(outRect, "outRect");
        Intrinsics.m19859f(view, "view");
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(state, "state");
        if (this.divider == null) {
            outRect.setEmpty();
            return;
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            outRect.set(0, 0, 0, this.divider.getIntrinsicHeight());
            return;
        }
        boolean zM4538a = m4538a(childAdapterPosition, parent);
        this.dividerStates.put(Integer.valueOf(view.hashCode()), Boolean.valueOf(zM4538a));
        if (zM4538a) {
            outRect.set(0, 0, 0, this.divider.getIntrinsicHeight());
        } else {
            outRect.setEmpty();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView parent, RecyclerView.State state) {
        int width;
        int paddingLeft;
        Intrinsics.m19859f(canvas, "canvas");
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(state, "state");
        if (this.divider == null) {
            return;
        }
        canvas.save();
        if (parent.getClipToPadding()) {
            paddingLeft = parent.getPaddingLeft();
            width = parent.getWidth() - parent.getPaddingRight();
            canvas.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
        } else {
            width = parent.getWidth();
            paddingLeft = 0;
        }
        int childCount = parent.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = parent.getChildAt(i9);
            if (Intrinsics.m19854a(this.dividerStates.get(Integer.valueOf(childAt.hashCode())), Boolean.TRUE)) {
                parent.getDecoratedBoundsWithMargins(childAt, this.bounds);
                int iRound = this.bounds.bottom + Math.round(childAt.getTranslationY());
                this.divider.setBounds(paddingLeft, iRound - this.divider.getIntrinsicHeight(), width, iRound);
                this.divider.draw(canvas);
            }
        }
        canvas.restore();
    }
}
