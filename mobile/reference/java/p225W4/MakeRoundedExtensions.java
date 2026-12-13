package p225W4;

import android.graphics.Outline;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Px;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.g, reason: use source file name */
/* JADX INFO: compiled from: MakeRoundedExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Landroid/view/View;", "", "radius", "LW4/l;", "roundingStrategy", "Le7/E;", "b", "(Landroid/view/View;FLW4/l;)V", "Landroid/view/ViewOutlineProvider;", "a", "(FLW4/l;)Landroid/view/ViewOutlineProvider;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MakeRoundedExtensions {

    /* JADX INFO: renamed from: W4.g$a */
    /* JADX INFO: compiled from: MakeRoundedExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"W4/g$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Le7/E;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f11725a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MakeRoundedExtensions2 f11726b;

        /* JADX INFO: renamed from: W4.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MakeRoundedExtensions.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11007a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11727a;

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
                f11727a = iArr;
            }
        }

        public a(float f10, MakeRoundedExtensions2 makeRoundedExtensions2) {
            this.f11725a = f10;
            this.f11726b = makeRoundedExtensions2;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect;
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(outline, "outline");
            int iApplyDimension = (int) TypedValue.applyDimension(0, this.f11725a, view.getContext().getResources().getDisplayMetrics());
            int i10 = C11007a.f11727a[this.f11726b.ordinal()];
            if (i10 == 1) {
                rect = new Rect(0, 0, view.getWidth(), view.getHeight() + iApplyDimension);
            } else if (i10 == 2) {
                rect = new Rect(0, -iApplyDimension, view.getWidth(), view.getHeight());
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            }
            outline.setRoundRect(rect, iApplyDimension);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ViewOutlineProvider m13002a(@Px float f10, MakeRoundedExtensions2 makeRoundedExtensions2) {
        return new a(f10, makeRoundedExtensions2);
    }

    /* JADX INFO: renamed from: b */
    public static final void m13003b(View view, @Px float f10, MakeRoundedExtensions2 roundingStrategy) {
        Intrinsics3.m34267g(view, "<this>");
        Intrinsics3.m34267g(roundingStrategy, "roundingStrategy");
        view.setOutlineProvider(m13002a(f10, roundingStrategy));
        view.setClipToOutline(true);
    }
}
