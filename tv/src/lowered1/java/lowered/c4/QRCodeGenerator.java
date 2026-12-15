package lowered.c4;

/** QRCodeGenerator.kt (c4.g) */
public final class QRCodeGenerator {
    /** Lc4/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c4.QRCodeGenerator.$allocate();
        ((api.c4.QRCodeGenerator) o0).$init();
        api.c4.QRCodeGenerator.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V */
    public static void d(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 1;
                case 2:
                    ((api.c4.QRCodeGenerator) arg1).b(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap; */
    public static Object a(Object self, Object url, int height, int width, int margin, int backgroundColor, int qrColor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA2 = null, oA4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    o6 = api.java.util.EnumMap.$allocate();
                    o0 = api.o5.EncodeHintType.class;
                    ((api.java.util.EnumMap) o6).$init(o0);
                    oA4 = api.java.lang.Integer.valueOf(margin);
                    o0 = api.o5.EncodeHintType.MARGIN;
                    ((api.java.util.Map) o6).put(o0, oA4);
                    o1 = api.o5.MultiFormatWriter.$allocate();
                    ((api.o5.MultiFormatWriter) o1).$init();
                    o3 = api.o5.BarcodeFormat.QR_CODE;
                    o2 = url;
                    i4 = width;
                    i5 = height;
                    url = ((api.o5.MultiFormatWriter) o1).a(o2, o3, i4, i5, o6);
                    i6 = ((api.r5.BitMatrix) url).f();
                    i7 = ((api.r5.BitMatrix) url).e();
                    height = i6 * i7;
                    o1 = new int[height];
                    height = 0;
                    oA2 = null;
                    width = height;
                case 1:
                    if (width >= i7) { block = 9; continue; }
                case 2:
                    margin = width * i6;
                    i0 = height;
                case 3:
                    if (i0 >= i6) { block = 8; continue; }
                case 4:
                    i2 = margin + i0;
                    i3 = ((api.r5.BitMatrix) url).d(i0, width);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i3 = qrColor;
                    block = 7; continue;
                case 6:
                    i3 = backgroundColor;
                case 7:
                    ((int[]) o1)[i2] = i3;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    width = width + 1;
                    block = 1; continue;
                case 9:
                    url = api.android.graphics.Bitmap$Config.ARGB_8888;
                    url = api.android.graphics.Bitmap.createBitmap(i6, i7, url);
                    oA2 = "createBitmap(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(url, oA2);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = url;
                    i3 = i6;
                    ((api.android.graphics.Bitmap) o0).setPixels(o1, i2, i3, i4, i5, i6, i7);
                    return url;
            }
        }
    }

    /** b(Landroid/widget/ImageView;Ljava/lang/String;I)V */
    public static void b(Object self, Object imageView, Object url, int margin) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "imageView";
        api.kotlin.jvm.internal.Intrinsics.f(imageView, o0);
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = ((api.android.view.View) imageView).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        i2 = api.l2.b.N;
        i7 = api.B2.ColorExtensions.a(o0, i2);
        o0 = ((api.android.view.View) imageView).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        i1 = api.l2.b.O;
        i8 = api.B2.ColorExtensions.a(o0, i1);
        o3 = self;
        o4 = imageView;
        o5 = url;
        i6 = margin;
        ((api.c4.QRCodeGenerator) o3).c(o4, o5, i6, i7, i8);
        return;
    }

    /** c(Landroid/widget/ImageView;Ljava/lang/String;III)V */
    public static void c(Object self, Object imageView, Object url, int margin, int backgroundColor, int qrColor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "imageView";
                    api.kotlin.jvm.internal.Intrinsics.f(imageView, o0);
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    i0 = ((api.android.view.View) imageView).getHeight();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) imageView).getWidth();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = ((api.android.view.View) imageView).getHeight();
                    i4 = ((api.android.view.View) imageView).getWidth();
                    o1 = self;
                    o2 = url;
                    i5 = margin;
                    i6 = backgroundColor;
                    i7 = qrColor;
                    url = ((api.c4.QRCodeGenerator) o1).a(o2, i3, i4, i5, i6, i7);
                    ((api.android.widget.ImageView) imageView).setImageBitmap(url);
                    block = 5; continue;
                case 4:
                    o6 = api.c4.QRCodeGenerator$a.$allocate();
                    o0 = o6;
                    o1 = url;
                    o2 = imageView;
                    i3 = margin;
                    i4 = backgroundColor;
                    i5 = qrColor;
                    ((api.c4.QRCodeGenerator$a) o0).$init(o1, o2, i3, i4, i5);
                    api.T3.ListenerExtensions.b(imageView, o6);
                case 5:
                    return;
            }
        }
    }
}
