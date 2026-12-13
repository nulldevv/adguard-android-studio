package p175R4;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.DrawableExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R4.f, reason: use source file name */
/* JADX INFO: compiled from: SwipeBackground.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\fB+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LR4/f;", "", "Landroid/graphics/drawable/Drawable;", "background", "LR4/h;", "content", "", "leftSwipe", "Landroid/graphics/Rect;", "itemBounds", "<init>", "(Landroid/graphics/drawable/Drawable;LR4/h;ZLandroid/graphics/Rect;)V", "a", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "b", "LR4/h;", "()LR4/h;", "c", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "e", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SwipeBackground {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Drawable background;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SwipeContent content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean leftSwipe;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Rect itemBounds;

    /* JADX INFO: renamed from: R4.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwipeBackground.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LR4/f$a;", "", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", "background", "LR4/h;", "content", "", "leftSwipe", "Landroid/view/View;", "itemView", "LR4/f;", "a", "(Landroid/graphics/drawable/Drawable;LR4/h;ZLandroid/view/View;)LR4/f;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SwipeBackground m10323a(Drawable background, SwipeContent content, boolean leftSwipe, View itemView) {
            Intrinsics3.m34267g(itemView, "itemView");
            return new SwipeBackground(background != null ? DrawableExtensions.m23986a(background) : null, content != null ? content.mo10325b() : null, leftSwipe, new Rect(itemView.getLeft(), itemView.getTop(), itemView.getRight(), itemView.getBottom()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SwipeBackground(Drawable drawable, SwipeContent swipeContent, boolean z9, Rect itemBounds) {
        Intrinsics3.m34267g(itemBounds, "itemBounds");
        this.background = drawable;
        this.content = swipeContent;
        this.leftSwipe = z9;
        this.itemBounds = itemBounds;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Drawable getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SwipeContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Rect getItemBounds() {
        return this.itemBounds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getLeftSwipe() {
        return this.leftSwipe;
    }
}
