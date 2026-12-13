package p175R4;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.adguard.mobile.multikit.common.p300ui.extension.DrawableExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: R4.h, reason: use source file name */
/* JADX INFO: compiled from: SwipeContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u000bJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0000H&¢\u0006\u0004\b\r\u0010\u000e\u0082\u0001\u0001\u000f¨\u0006\u0010"}, m34209d2 = {"LR4/h;", "", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "bounds", "", "leftSwipe", "LR4/i;", "drawContext", "Le7/E;", "a", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;ZLR4/i;)V", "b", "()LR4/h;", "LR4/h$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SwipeContent {

    /* JADX INFO: renamed from: R4.h$a, reason: from toString */
    /* JADX INFO: compiled from: SwipeContent.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m34209d2 = {"LR4/h$a;", "LR4/h;", "Landroid/graphics/drawable/Drawable;", "icon", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "bounds", "", "leftSwipe", "LR4/i;", "drawContext", "Le7/E;", "a", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;ZLR4/i;)V", "b", "()LR4/h;", "c", "(Landroid/graphics/drawable/Drawable;)LR4/h$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Icon implements SwipeContent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Drawable icon;

        public Icon(Drawable drawable) {
            this.icon = drawable;
        }

        @Override // p175R4.SwipeContent
        /* JADX INFO: renamed from: a */
        public void mo10324a(Canvas canvas, Rect bounds, boolean leftSwipe, SwipeContent2 drawContext) {
            Intrinsics3.m34267g(canvas, "canvas");
            Intrinsics3.m34267g(bounds, "bounds");
            Intrinsics3.m34267g(drawContext, "drawContext");
            Drawable drawable = this.icon;
            if (drawable == null) {
                return;
            }
            int marginTop = bounds.top + ((int) drawContext.getMarginTop());
            int marginBottom = (bounds.bottom - ((int) drawContext.getMarginBottom())) - marginTop;
            int marginHorizontal = (int) drawContext.getMarginHorizontal();
            int intrinsicHeight = marginTop + ((marginBottom - drawable.getIntrinsicHeight()) / 2);
            drawable.setBounds(leftSwipe ? (bounds.right - marginHorizontal) - drawable.getIntrinsicWidth() : bounds.left + marginHorizontal, intrinsicHeight, leftSwipe ? bounds.right - marginHorizontal : bounds.left + marginHorizontal + drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight() + intrinsicHeight);
            drawable.draw(canvas);
        }

        @Override // p175R4.SwipeContent
        /* JADX INFO: renamed from: b */
        public SwipeContent mo10325b() {
            Drawable drawable = this.icon;
            return m10326c(drawable != null ? DrawableExtensions.m23986a(drawable) : null);
        }

        /* JADX INFO: renamed from: c */
        public final Icon m10326c(Drawable icon) {
            return new Icon(icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && Intrinsics3.m34262b(this.icon, ((Icon) other).icon);
        }

        public int hashCode() {
            Drawable drawable = this.icon;
            if (drawable == null) {
                return 0;
            }
            return drawable.hashCode();
        }

        public String toString() {
            return "Icon(icon=" + this.icon + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    void mo10324a(Canvas canvas, Rect bounds, boolean leftSwipe, SwipeContent2 drawContext);

    /* JADX INFO: renamed from: b */
    SwipeContent mo10325b();
}
