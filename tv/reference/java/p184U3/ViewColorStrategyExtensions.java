package p184U3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.ImageView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p012B2.ColorExtensions;
import p362l2.C6502b;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U3.b, reason: use source file name */
/* JADX INFO: compiled from: ViewColorStrategyExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\r\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\u00020\u0006*\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"", "LU3/a;", DateTokenConverter.CONVERTER_KEY, "(Z)LU3/a;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "colorStrategy", "Lm6/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V", "enabled", "mainSwitchEnabled", "Lkotlin/Function1;", "onCheckedChange", "c", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;ZZLkotlin/jvm/functions/Function1;)V", "Landroid/widget/ImageView;", "a", "(Landroid/widget/ImageView;LU3/a;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ViewColorStrategyExtensions {

    /* JADX INFO: renamed from: U3.b$a */
    /* JADX INFO: compiled from: ViewColorStrategyExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5599a;

        static {
            int[] iArr = new int[ColorStrategy.values().length];
            try {
                iArr[ColorStrategy.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorStrategy.GrayedOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5599a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m6516a(ImageView imageView, ColorStrategy colorStrategy) {
        ColorStateList colorStateListValueOf;
        Intrinsics.m19859f(imageView, "<this>");
        if (colorStrategy == ColorStrategy.GrayedOut) {
            Context context = imageView.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            colorStateListValueOf = ColorStateList.valueOf(ColorExtensions.m275a(context, C6502b.f16931M));
        } else {
            colorStateListValueOf = null;
        }
        imageView.setImageTintList(colorStateListValueOf);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6517b(TvConstructITS tvConstructITS, ColorStrategy colorStrategy) {
        Intrinsics.m19859f(tvConstructITS, "<this>");
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        int i9 = a.f5599a[colorStrategy.ordinal()];
        if (i9 == 1) {
            tvConstructITS.setTrackTintListColorByAttribute(0);
            tvConstructITS.setThumbTintListColorByAttribute(0);
        } else {
            if (i9 != 2) {
                return;
            }
            tvConstructITS.setTrackTintListColorByAttribute(C6502b.f16954e0);
            tvConstructITS.setThumbTintListColorByAttribute(C6502b.f16952d0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6518c(TvConstructITS tvConstructITS, boolean z9, boolean z10, Function1<? super Boolean, Unit> onCheckedChange) {
        Intrinsics.m19859f(tvConstructITS, "<this>");
        Intrinsics.m19859f(onCheckedChange, "onCheckedChange");
        m6517b(tvConstructITS, m6519d(z10));
        tvConstructITS.m12305k(z9, onCheckedChange);
    }

    /* JADX INFO: renamed from: d */
    public static final ColorStrategy m6519d(boolean z9) {
        return z9 ? ColorStrategy.Normal : ColorStrategy.GrayedOut;
    }
}
