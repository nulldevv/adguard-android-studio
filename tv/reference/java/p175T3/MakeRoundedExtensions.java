package p175T3;

import android.graphics.Outline;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Px;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T3.f, reason: use source file name */
/* JADX INFO: compiled from: MakeRoundedExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Landroid/view/View;", "", "radius", "LT3/k;", "roundingStrategy", "Lm6/E;", "b", "(Landroid/view/View;FLT3/k;)V", "Landroid/view/ViewOutlineProvider;", "a", "(FLT3/k;)Landroid/view/ViewOutlineProvider;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class MakeRoundedExtensions {

    /* JADX INFO: renamed from: T3.f$a */
    /* JADX INFO: compiled from: MakeRoundedExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"T3/f$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Lm6/E;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f5469a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MakeRoundedExtensions2 f5470b;

        /* JADX INFO: renamed from: T3.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MakeRoundedExtensions.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7721a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f5471a;

            static {
                int[] iArr = new int[MakeRoundedExtensions2.values().length];
                try {
                    iArr[MakeRoundedExtensions2.Top.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MakeRoundedExtensions2.Bottom.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MakeRoundedExtensions2.All.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f5471a = iArr;
            }
        }

        public a(float f9, MakeRoundedExtensions2 makeRoundedExtensions2) {
            this.f5469a = f9;
            this.f5470b = makeRoundedExtensions2;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect;
            Intrinsics.m19859f(view, "view");
            Intrinsics.m19859f(outline, "outline");
            int iApplyDimension = (int) TypedValue.applyDimension(0, this.f5469a, view.getContext().getResources().getDisplayMetrics());
            int i9 = C7721a.f5471a[this.f5470b.ordinal()];
            if (i9 == 1) {
                rect = new Rect(0, 0, view.getWidth(), view.getHeight() + iApplyDimension);
            } else if (i9 == 2) {
                rect = new Rect(0, -iApplyDimension, view.getWidth(), view.getHeight());
            } else {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            }
            outline.setRoundRect(rect, iApplyDimension);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ViewOutlineProvider m6316a(@Px float f9, MakeRoundedExtensions2 makeRoundedExtensions2) {
        return new a(f9, makeRoundedExtensions2);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6317b(View view, @Px float f9, MakeRoundedExtensions2 roundingStrategy) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(roundingStrategy, "roundingStrategy");
        view.setOutlineProvider(m6316a(f9, roundingStrategy));
        view.setClipToOutline(true);
    }
}
