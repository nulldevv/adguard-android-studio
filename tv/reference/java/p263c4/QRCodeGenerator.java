package p263c4;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import java.util.EnumMap;
import p012B2.ColorExtensions;
import p175T3.ListenerExtensions;
import p362l2.C6502b;
import p376m6.Unit;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.MultiFormatWriter;
import p425r5.BitMatrix;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: c4.g, reason: use source file name */
/* JADX INFO: compiled from: QRCodeGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lc4/g;", "", "<init>", "()V", "", "url", "", "height", "width", "margin", "backgroundColor", "qrColor", "Landroid/graphics/Bitmap;", "a", "(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap;", "Landroid/widget/ImageView;", "imageView", "Lm6/E;", "c", "(Landroid/widget/ImageView;Ljava/lang/String;III)V", "b", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class QRCodeGenerator {

    /* JADX INFO: renamed from: a */
    public static final QRCodeGenerator f8519a = new QRCodeGenerator();

    /* JADX INFO: renamed from: c4.g$a */
    /* JADX INFO: compiled from: QRCodeGenerator.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/widget/ImageView;", "it", "Lm6/E;", "a", "(Landroid/widget/ImageView;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<ImageView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8520e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f8521i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f8522j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f8523k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f8524l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, ImageView imageView, int i9, int i10, int i11) {
            super(1);
            this.f8520e = str;
            this.f8521i = imageView;
            this.f8522j = i9;
            this.f8523k = i10;
            this.f8524l = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m10278a(ImageView it) {
            Intrinsics.m19859f(it, "it");
            it.setImageBitmap(QRCodeGenerator.f8519a.m10275a(this.f8520e, this.f8521i.getHeight(), this.f8521i.getWidth(), this.f8522j, this.f8523k, this.f8524l));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            m10278a(imageView);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m10274d(QRCodeGenerator qRCodeGenerator, ImageView imageView, String str, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 1;
        }
        qRCodeGenerator.m10276b(imageView, str, i9);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m10275a(String url, int height, int width, int margin, @ColorInt int backgroundColor, @ColorInt int qrColor) {
        Intrinsics.m19859f(url, "url");
        EnumMap enumMap = new EnumMap(EncodeHintType.class);
        enumMap.put(EncodeHintType.MARGIN, Integer.valueOf(margin));
        BitMatrix bitMatrixMo22642a = new MultiFormatWriter().mo22642a(url, BarcodeFormat.QR_CODE, width, height, enumMap);
        int iM23749f = bitMatrixMo22642a.m23749f();
        int iM23748e = bitMatrixMo22642a.m23748e();
        int[] iArr = new int[iM23749f * iM23748e];
        for (int i9 = 0; i9 < iM23748e; i9++) {
            int i10 = i9 * iM23749f;
            for (int i11 = 0; i11 < iM23749f; i11++) {
                iArr[i10 + i11] = bitMatrixMo22642a.m23747d(i11, i9) ? qrColor : backgroundColor;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM23749f, iM23748e, Bitmap.Config.ARGB_8888);
        Intrinsics.m19858e(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(iArr, 0, iM23749f, 0, 0, iM23749f, iM23748e);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public final void m10276b(ImageView imageView, String url, int margin) {
        Intrinsics.m19859f(imageView, "imageView");
        Intrinsics.m19859f(url, "url");
        Context context = imageView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int iM275a = ColorExtensions.m275a(context, C6502b.f16932N);
        Context context2 = imageView.getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        m10277c(imageView, url, margin, iM275a, ColorExtensions.m275a(context2, C6502b.f16933O));
    }

    /* JADX INFO: renamed from: c */
    public final void m10277c(ImageView imageView, String url, int margin, @ColorInt int backgroundColor, @ColorInt int qrColor) {
        Intrinsics.m19859f(imageView, "imageView");
        Intrinsics.m19859f(url, "url");
        if (imageView.getHeight() == 0 || imageView.getWidth() == 0) {
            ListenerExtensions.m6314b(imageView, new a(url, imageView, margin, backgroundColor, qrColor));
        } else {
            imageView.setImageBitmap(m10275a(url, imageView.getHeight(), imageView.getWidth(), margin, backgroundColor, qrColor));
        }
    }
}
