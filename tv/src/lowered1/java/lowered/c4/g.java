package lowered.c4;

/** c4.g */
public final class g {
    /** Lc4/g; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c4.g.$allocate();
        ((api.c4.g) o0).$init();
        api.c4.g.a = o0;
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
                    ((api.c4.g) arg1).b(arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;IIIII)Landroid/graphics/Bitmap; */
    public static Object a(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA2 = null, oA4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o6 = api.java.util.EnumMap.$allocate();
                    o0 = api.o5.c.class;
                    ((api.java.util.EnumMap) o6).$init(o0);
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    o0 = api.o5.c.MARGIN;
                    ((api.java.util.Map) o6).put(o0, oA4);
                    o1 = api.o5.e.$allocate();
                    ((api.o5.e) o1).$init();
                    o3 = api.o5.a.QR_CODE;
                    o2 = arg1;
                    i4 = arg3;
                    i5 = arg2;
                    arg1 = ((api.o5.e) o1).a(o2, o3, i4, i5, o6);
                    i6 = ((api.r5.b) arg1).f();
                    i7 = ((api.r5.b) arg1).e();
                    arg2 = i6 * i7;
                    o1 = new int[arg2];
                    arg2 = 0;
                    oA2 = null;
                    arg3 = arg2;
                case 1:
                    if (arg3 >= i7) { block = 9; continue; }
                case 2:
                    arg4 = arg3 * i6;
                    i0 = arg2;
                case 3:
                    if (i0 >= i6) { block = 8; continue; }
                case 4:
                    i2 = arg4 + i0;
                    i3 = ((api.r5.b) arg1).d(i0, arg3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i3 = arg6;
                    block = 7; continue;
                case 6:
                    i3 = arg5;
                case 7:
                    ((int[]) o1)[i2] = i3;
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 9:
                    arg1 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    arg1 = api.android.graphics.Bitmap.createBitmap(i6, i7, arg1);
                    oA2 = "createBitmap(...)";
                    api.kotlin.jvm.internal.p.e(arg1, oA2);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    i3 = i6;
                    ((api.android.graphics.Bitmap) o0).setPixels(o1, i2, i3, i4, i5, i6, i7);
                    return arg1;
            }
        }
    }

    /** b(Landroid/widget/ImageView;Ljava/lang/String;I)V */
    public static void b(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "imageView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        i2 = api.l2.b.N;
        i7 = api.B2.c.a(o0, i2);
        o0 = ((api.android.view.View) arg1).getContext();
        api.kotlin.jvm.internal.p.e(o0, o1);
        i1 = api.l2.b.O;
        i8 = api.B2.c.a(o0, i1);
        o3 = self;
        o4 = arg1;
        o5 = arg2;
        i6 = arg3;
        ((api.c4.g) o3).c(o4, o5, i6, i7, i8);
        return;
    }

    /** c(Landroid/widget/ImageView;Ljava/lang/String;III)V */
    public static void c(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "imageView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "url";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.android.view.View) arg1).getHeight();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = ((api.android.view.View) arg1).getHeight();
                    i4 = ((api.android.view.View) arg1).getWidth();
                    o1 = self;
                    o2 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    arg2 = ((api.c4.g) o1).a(o2, i3, i4, i5, i6, i7);
                    ((api.android.widget.ImageView) arg1).setImageBitmap(arg2);
                    block = 5; continue;
                case 4:
                    o6 = api.c4.g$a.$allocate();
                    o0 = o6;
                    o1 = arg2;
                    o2 = arg1;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    ((api.c4.g$a) o0).$init(o1, o2, i3, i4, i5);
                    api.T3.e.b(arg1, o6);
                case 5:
                    return;
            }
        }
    }
}
