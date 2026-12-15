package lowered.W5;

/** LottieCompositionMoshiParser.java (W5.w) */
public final class LottieCompositionMoshiParser {
    /** LX5/c$a; */
    public static Object a;
    /** LX5/c$a; */
    public static Object b;
    /** LX5/c$a; */
    public static Object c;
    /** LX5/c$a; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o9 = "chars";
        o10 = "markers";
        o0 = "w";
        o1 = "h";
        o2 = "ip";
        o3 = "op";
        o4 = "fr";
        o5 = "v";
        o6 = "layers";
        o7 = "assets";
        o8 = "fonts";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.LottieCompositionMoshiParser.a = o0;
        o5 = "p";
        o6 = "u";
        o1 = "id";
        o2 = "layers";
        o3 = "w";
        o4 = "h";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.LottieCompositionMoshiParser.b = o0;
        o0 = "list";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.LottieCompositionMoshiParser.c = o0;
        o0 = "tm";
        o1 = "dr";
        o2 = "cm";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.LottieCompositionMoshiParser.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LX5/c;)Lcom/airbnb/lottie/h; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i12 = 0, i15 = 0, i16 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l3 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = Float.floatToRawIntBits(api.Y5.Utils.e());
                    o8 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) o8).$init();
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o9 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o9).$init();
                    o10 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o10).$init();
                    o12 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o12).$init();
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o11 = api.androidx.collection.SparseArrayCompat.$allocate();
                    ((api.androidx.collection.SparseArrayCompat) o11).$init();
                    o14 = api.com.airbnb.lottie.LottieComposition.$allocate();
                    ((api.com.airbnb.lottie.LottieComposition) o14).$init();
                    ((api.X5.JsonReader) arg1).m();
                    i2 = 0;
                    o2 = null;
                    i4 = i2;
                    i5 = i4;
                    i6 = i5;
                    i2 = 0;
                    o2 = null;
                    i15 = 0;
                    o15 = null;
                case 1:
                    i16 = ((api.X5.JsonReader) arg1).p();
                    if (i16 == 0) { block = 18; continue; }
                case 2:
                    o3 = api.W5.LottieCompositionMoshiParser.a;
                    i3 = ((api.X5.JsonReader) o0).R(o3);
                    switch (i3) {
                        case 0: block = 17; continue;
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 12; continue;
                        case 5: block = 9; continue;
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 6; continue;
                        case 9: block = 5; continue;
                        case 10: block = 4; continue;
                    }
                case 3:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 11; continue;
                case 4:
                    api.W5.LottieCompositionMoshiParser.f(o0, o13);
                    block = 11; continue;
                case 5:
                    api.W5.LottieCompositionMoshiParser.c(o0, o14, o11);
                    block = 11; continue;
                case 6:
                    api.W5.LottieCompositionMoshiParser.d(o0, o12);
                    block = 11; continue;
                case 7:
                    api.W5.LottieCompositionMoshiParser.b(o0, o14, o9, o10);
                    block = 11; continue;
                case 8:
                    api.W5.LottieCompositionMoshiParser.e(o0, o14, o7, o8);
                    block = 11; continue;
                case 9:
                    o3 = ((api.X5.JsonReader) arg1).s();
                    o0 = "\\.";
                    o0 = ((api.java.lang.String) o3).split(o0);
                    i3 = 0;
                    o3 = null;
                    o17 = ((Object[]) o0)[i3];
                    i18 = api.java.lang.Integer.parseInt(o17);
                    i3 = 1;
                    o3 = ((Object[]) o0)[i3];
                    i19 = api.java.lang.Integer.parseInt(o3);
                    i3 = 2;
                    o0 = ((Object[]) o0)[i3];
                    i20 = api.java.lang.Integer.parseInt(o0);
                    i22 = 4;
                    i23 = 0;
                    o23 = null;
                    i21 = 4;
                    i0 = api.Y5.Utils.j(i18, i19, i20, i21, i22, i23);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o0 = "Lottie only supports bodymovin >= 4.4.0";
                    ((api.com.airbnb.lottie.LottieComposition) o14).a(o0);
                case 11:
                    o0 = arg1;
                    block = 1; continue;
                case 12:
                    o0 = o12;
                    o17 = o13;
                    l12 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                case 13:
                    o12 = o0;
                    o13 = o17;
                    block = 11; continue;
                case 14:
                    o0 = o12;
                    o17 = o13;
                    l12 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l12));
                    i5 = 0x3c23d70a;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    block = 13; continue;
                case 15:
                    o0 = o12;
                    o17 = o13;
                    l3 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 11; continue;
                case 16:
                    o0 = o12;
                    o17 = o13;
                    i15 = ((api.X5.JsonReader) arg1).e0();
                    block = 11; continue;
                case 17:
                    o0 = o12;
                    o17 = o13;
                    i2 = ((api.X5.JsonReader) arg1).e0();
                    block = 11; continue;
                case 18:
                    o0 = o12;
                    o17 = o13;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits((float) i15);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i3);
                    o3 = api.android.graphics.Rect.$allocate();
                    i12 = 0;
                    o12 = null;
                    ((api.android.graphics.Rect) o3).$init(i12, i12, i2, i1);
                    o2 = o14;
                    o12 = o0;
                    ((api.com.airbnb.lottie.LottieComposition) o2).s(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7, o8, o9, o10, o11, o12, o13);
                    return o14;
            }
        }
    }

    /** b(LX5/c;Lcom/airbnb/lottie/h;Ljava/util/Map;Ljava/util/Map;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 23; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) o1).$init();
                    ((api.X5.JsonReader) arg1).m();
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = i2;
                    i6 = i5;
                    o7 = o3;
                    o8 = o7;
                    o9 = o8;
                case 3:
                    i2 = ((api.X5.JsonReader) arg1).p();
                    if (i2 == 0) { block = 20; continue; }
                case 4:
                    o2 = api.W5.LottieCompositionMoshiParser.b;
                    i2 = ((api.X5.JsonReader) arg1).R(o2);
                    if (i2 == 0) { block = 19; continue; }
                case 5:
                    i3 = 1;
                    if (i2 == i3) { block = 15; continue; }
                case 6:
                    i3 = 2;
                    if (i2 == i3) { block = 14; continue; }
                case 7:
                    i3 = 3;
                    if (i2 == i3) { block = 13; continue; }
                case 8:
                    i3 = 4;
                    if (i2 == i3) { block = 12; continue; }
                case 9:
                    i3 = 5;
                    if (i2 == i3) { block = 11; continue; }
                case 10:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 3; continue;
                case 11:
                    o9 = ((api.X5.JsonReader) arg1).s();
                    block = 3; continue;
                case 12:
                    o8 = ((api.X5.JsonReader) arg1).s();
                    block = 3; continue;
                case 13:
                    i6 = ((api.X5.JsonReader) arg1).e0();
                    block = 3; continue;
                case 14:
                    i5 = ((api.X5.JsonReader) arg1).e0();
                    block = 3; continue;
                case 15:
                    ((api.X5.JsonReader) arg1).i();
                case 16:
                    i2 = ((api.X5.JsonReader) arg1).p();
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = api.W5.LayerParser.a(arg1, arg2);
                    l3 = ((api.U5.Layer) o2).d();
                    ((api.androidx.collection.LongSparseArray) o1).put(l3, o2);
                    ((api.java.util.List) o0).add(o2);
                    block = 16; continue;
                case 18:
                    ((api.X5.JsonReader) arg1).n();
                    block = 3; continue;
                case 19:
                    o7 = ((api.X5.JsonReader) arg1).s();
                    block = 3; continue;
                case 20:
                    ((api.X5.JsonReader) arg1).k();
                    if (o8 == null) { block = 22; continue; }
                case 21:
                    o0 = api.com.airbnb.lottie.LottieImageAsset.$allocate();
                    o4 = o0;
                    ((api.com.airbnb.lottie.LottieImageAsset) o4).$init(i5, i6, o7, o8, o9);
                    o1 = ((api.com.airbnb.lottie.LottieImageAsset) o0).d();
                    ((api.java.util.Map) arg4).put(o1, o0);
                    block = 1; continue;
                case 22:
                    ((api.java.util.Map) arg3).put(o7, o0);
                    block = 1; continue;
                case 23:
                    ((api.X5.JsonReader) arg1).n();
                    return;
            }
        }
    }

    /** c(LX5/c;Lcom/airbnb/lottie/h;Landroidx/collection/SparseArrayCompat;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.W5.FontCharacterParser.a(arg1, arg2);
                    i1 = ((api.R5.FontCharacter) o0).$hashCode();
                    ((api.androidx.collection.SparseArrayCompat) arg3).put(i1, o0);
                    block = 1; continue;
                case 3:
                    ((api.X5.JsonReader) arg1).n();
                    return;
            }
        }
    }

    /** d(LX5/c;Ljava/util/Map;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).m();
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 8; continue; }
                case 2:
                    o0 = api.W5.LottieCompositionMoshiParser.c;
                    i0 = ((api.X5.JsonReader) arg1).R(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 1; continue;
                case 4:
                    ((api.X5.JsonReader) arg1).i();
                case 5:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.W5.FontParser.a(arg1);
                    o1 = ((api.R5.Font) o0).b();
                    ((api.java.util.Map) arg2).put(o1, o0);
                    block = 5; continue;
                case 7:
                    ((api.X5.JsonReader) arg1).n();
                    block = 1; continue;
                case 8:
                    ((api.X5.JsonReader) arg1).k();
                    return;
            }
        }
    }

    /** e(LX5/c;Lcom/airbnb/lottie/h;Ljava/util/List;Landroidx/collection/LongSparseArray;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.X5.JsonReader) arg1).p();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = api.W5.LayerParser.a(arg1, arg2);
                    o2 = ((api.U5.Layer) o1).f();
                    o3 = api.U5.Layer$a.IMAGE;
                    if (o2 != o3) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    ((api.java.util.List) arg3).add(o1);
                    l2 = ((api.U5.Layer) o1).d();
                    ((api.androidx.collection.LongSparseArray) arg4).put(l2, o1);
                    i1 = 4;
                    if (i0 <= i1) { block = 1; continue; }
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "You have ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o2 = " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.Y5.Logger.c(o1);
                    block = 1; continue;
                case 6:
                    ((api.X5.JsonReader) arg1).n();
                    return;
            }
        }
    }

    /** f(LX5/c;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.X5.JsonReader) arg1).i();
                case 1:
                    i0 = ((api.X5.JsonReader) arg1).p();
                    if (i0 == 0) { block = 12; continue; }
                case 2:
                    ((api.X5.JsonReader) arg1).m();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                    i1 = i0;
                case 3:
                    i3 = ((api.X5.JsonReader) arg1).p();
                    if (i3 == 0) { block = 11; continue; }
                case 4:
                    o3 = api.W5.LottieCompositionMoshiParser.d;
                    i3 = ((api.X5.JsonReader) arg1).R(o3);
                    if (i3 == 0) { block = 10; continue; }
                case 5:
                    i4 = 1;
                    if (i3 == i4) { block = 9; continue; }
                case 6:
                    i4 = 2;
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    ((api.X5.JsonReader) arg1).X();
                    ((api.X5.JsonReader) arg1).x();
                    block = 3; continue;
                case 8:
                    l3 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 3; continue;
                case 9:
                    l3 = Double.doubleToRawLongBits(((api.X5.JsonReader) arg1).O());
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 3; continue;
                case 10:
                    o2 = ((api.X5.JsonReader) arg1).s();
                    block = 3; continue;
                case 11:
                    ((api.X5.JsonReader) arg1).k();
                    o3 = api.R5.Marker.$allocate();
                    ((api.R5.Marker) o3).$init(o2, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    ((api.java.util.List) arg2).add(o3);
                    block = 1; continue;
                case 12:
                    ((api.X5.JsonReader) arg1).n();
                    return;
            }
        }
    }
}
