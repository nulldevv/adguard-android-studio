package com.skydoves.balloon.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.annotation.ColorInt;
import androidx.annotation.Px;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p017B6.ContextExtension;
import p027C6.BalloonOverlayShape;
import p027C6.BalloonOverlayShape2;
import p027C6.BalloonOverlayShape3;
import p027C6.BalloonOverlayShape4;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: BalloonAnchorOverlayView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R(\u0010=\u001a\u0004\u0018\u00010\u00012\b\u00108\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R&\u0010A\u001a\u00020\u00062\b\b\u0001\u00108\u001a\u00020\u00068G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010\u000b\"\u0004\b?\u0010@R&\u0010F\u001a\u00020!2\b\b\u0001\u00108\u001a\u00020!8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010K\u001a\u0004\u0018\u00010%2\b\u00108\u001a\u0004\u0018\u00010%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010P\u001a\u00020)2\u0006\u00108\u001a\u00020)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, m34209d2 = {"Lcom/skydoves/balloon/overlay/BalloonAnchorOverlayView;", "Landroid/view/View;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attr", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getStatusBarHeight", "()I", "Landroid/graphics/Canvas;", "canvas", "Le7/E;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "a", "()V", "e", "Landroid/view/View;", "_anchorView", IntegerTokenConverter.CONVERTER_KEY, "I", "_overlayColor", "", "j", "F", "_overlayPadding", "Landroid/graphics/Point;", "k", "Landroid/graphics/Point;", "_overlayPosition", "LC6/e;", "l", "LC6/e;", "_balloonOverlayShape", "Landroid/graphics/Bitmap;", "m", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "paint", "o", "Z", "invalidated", "value", "getAnchorView", "()Landroid/view/View;", "setAnchorView", "(Landroid/view/View;)V", "anchorView", "getOverlayColor", "setOverlayColor", "(I)V", "overlayColor", "getOverlayPadding", "()F", "setOverlayPadding", "(F)V", "overlayPadding", "getOverlayPosition", "()Landroid/graphics/Point;", "setOverlayPosition", "(Landroid/graphics/Point;)V", "overlayPosition", "getBalloonOverlayShape", "()LC6/e;", "setBalloonOverlayShape", "(LC6/e;)V", "balloonOverlayShape", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class BalloonAnchorOverlayView extends View {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public View _anchorView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @ColorInt
    public int _overlayColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Px
    public float _overlayPadding;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Point _overlayPosition;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public BalloonOverlayShape4 _balloonOverlayShape;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Bitmap bitmap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean invalidated;

    public BalloonAnchorOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final int getStatusBarHeight() {
        Rect rect = new Rect();
        Context context = getContext();
        if (!(context instanceof Activity)) {
            return 0;
        }
        Window window = ((Activity) context).getWindow();
        Intrinsics3.m34266f(window, "context.window");
        window.getDecorView().getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    /* JADX INFO: renamed from: a */
    public final void m26044a() {
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        View view = get_anchorView();
        if (view == null || view.getWidth() != 0) {
            View view2 = get_anchorView();
            if (view2 == null || view2.getHeight() != 0) {
                Bitmap bitmap = this.bitmap;
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                this.bitmap = bitmapCreateBitmap;
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Paint paint = this.paint;
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
                paint.setColor(get_overlayColor());
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.paint);
                Paint paint2 = this.paint;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                paint2.setColor(0);
                View view3 = get_anchorView();
                if (view3 != null) {
                    Rect rect = new Rect();
                    view3.getGlobalVisibleRect(rect);
                    Point point = get_overlayPosition();
                    RectF rectF = point != null ? new RectF(point.x - get_overlayPadding(), (point.y - get_overlayPadding()) + getStatusBarHeight(), point.x + view3.getWidth() + get_overlayPadding(), point.y + view3.getHeight() + get_overlayPadding() + getStatusBarHeight()) : new RectF(rect.left - get_overlayPadding(), rect.top - get_overlayPadding(), rect.right + get_overlayPadding(), rect.bottom + get_overlayPadding());
                    BalloonOverlayShape4 balloonOverlayShape4 = get_balloonOverlayShape();
                    if (balloonOverlayShape4 instanceof BalloonOverlayShape2) {
                        canvas.drawOval(rectF, this.paint);
                    } else if (balloonOverlayShape4 instanceof BalloonOverlayShape) {
                        BalloonOverlayShape balloonOverlayShape = (BalloonOverlayShape) balloonOverlayShape4;
                        Float radius = balloonOverlayShape.getRadius();
                        if (radius != null) {
                            canvas.drawCircle(rectF.centerX(), rectF.centerY(), radius.floatValue(), this.paint);
                        }
                        Integer radiusRes = balloonOverlayShape.getRadiusRes();
                        if (radiusRes != null) {
                            int iIntValue = radiusRes.intValue();
                            float fCenterX = rectF.centerX();
                            float fCenterY = rectF.centerY();
                            Context context = getContext();
                            Intrinsics3.m34266f(context, "context");
                            canvas.drawCircle(fCenterX, fCenterY, ContextExtension.m745a(context, iIntValue), this.paint);
                        }
                    } else {
                        if (!(balloonOverlayShape4 instanceof BalloonOverlayShape3)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        BalloonOverlayShape3 balloonOverlayShape3 = (BalloonOverlayShape3) balloonOverlayShape4;
                        Tuples<Float, Float> tuplesM1373a = balloonOverlayShape3.m1373a();
                        if (tuplesM1373a != null) {
                            canvas.drawRoundRect(rectF, tuplesM1373a.m27666c().floatValue(), tuplesM1373a.m27667d().floatValue(), this.paint);
                        }
                        Tuples<Integer, Integer> tuplesM1374b = balloonOverlayShape3.m1374b();
                        if (tuplesM1374b != null) {
                            Context context2 = getContext();
                            Intrinsics3.m34266f(context2, "context");
                            float fM745a = ContextExtension.m745a(context2, tuplesM1374b.m27666c().intValue());
                            Context context3 = getContext();
                            Intrinsics3.m34266f(context3, "context");
                            canvas.drawRoundRect(rectF, fM745a, ContextExtension.m745a(context3, tuplesM1374b.m27667d().intValue()), this.paint);
                        }
                    }
                }
                this.invalidated = false;
            }
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        if (this.invalidated || (bitmap = this.bitmap) == null || (bitmap != null && bitmap.isRecycled())) {
            m26044a();
        }
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 == null || bitmap2.isRecycled() || canvas == null) {
            return;
        }
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
    }

    /* JADX INFO: renamed from: getAnchorView, reason: from getter */
    public final View get_anchorView() {
        return this._anchorView;
    }

    /* JADX INFO: renamed from: getBalloonOverlayShape, reason: from getter */
    public final BalloonOverlayShape4 get_balloonOverlayShape() {
        return this._balloonOverlayShape;
    }

    @ColorInt
    /* JADX INFO: renamed from: getOverlayColor, reason: from getter */
    public final int get_overlayColor() {
        return this._overlayColor;
    }

    @Px
    /* JADX INFO: renamed from: getOverlayPadding, reason: from getter */
    public final float get_overlayPadding() {
        return this._overlayPadding;
    }

    /* JADX INFO: renamed from: getOverlayPosition, reason: from getter */
    public final Point get_overlayPosition() {
        return this._overlayPosition;
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        this.invalidated = true;
    }

    public final void setAnchorView(View view) {
        this._anchorView = view;
        invalidate();
    }

    public final void setBalloonOverlayShape(BalloonOverlayShape4 value) {
        Intrinsics3.m34267g(value, "value");
        this._balloonOverlayShape = value;
        invalidate();
    }

    public final void setOverlayColor(@ColorInt int i10) {
        this._overlayColor = i10;
        invalidate();
    }

    public final void setOverlayPadding(float f10) {
        Resources system = Resources.getSystem();
        Intrinsics3.m34266f(system, "Resources.getSystem()");
        this._overlayPadding = TypedValue.applyDimension(1, f10, system.getDisplayMetrics());
        invalidate();
    }

    public final void setOverlayPosition(Point point) {
        this._overlayPosition = point;
        invalidate();
    }

    public /* synthetic */ BalloonAnchorOverlayView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BalloonAnchorOverlayView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this._balloonOverlayShape = BalloonOverlayShape2.f864a;
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
    }
}
