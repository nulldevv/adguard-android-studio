package lowered.W5;

/** KeyframesParser.java (W5.u) */
public final class KeyframesParser {
    /** LX5/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "k";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        o0 = api.X5.JsonReader$a.a(o0);
        api.W5.KeyframesParser.a = o0;
        return;
    }

    /** a(LX5/c;Lcom/airbnb/lottie/h;FLW5/N;Z)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2, float arg3, Object arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.X5.JsonReader) arg1).K();
                    o2 = api.X5.JsonReader$b.STRING;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    arg1 = "Lottie doesn\'t support expressions.";
                    ((api.com.airbnb.lottie.LottieComposition) arg2).a(arg1);
                    return o0;
                case 2:
                    ((api.X5.JsonReader) arg1).m();
                case 3:
                    i1 = ((api.X5.JsonReader) arg1).p();
                    if (i1 == 0) { block = 13; continue; }
                case 4:
                    o1 = api.W5.KeyframesParser.a;
                    i1 = ((api.X5.JsonReader) arg1).R(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.X5.JsonReader) arg1).x();
                    block = 3; continue;
                case 6:
                    o1 = ((api.X5.JsonReader) arg1).K();
                    o2 = api.X5.JsonReader$b.BEGIN_ARRAY;
                    if (o1 != o2) { block = 12; continue; }
                case 7:
                    ((api.X5.JsonReader) arg1).i();
                    o1 = ((api.X5.JsonReader) arg1).K();
                    o2 = api.X5.JsonReader$b.NUMBER;
                    if (o1 != o2) { block = 9; continue; }
                case 8:
                    i7 = 0;
                    o7 = null;
                    o3 = arg1;
                    o4 = arg2;
                    i5 = bits2;
                    o6 = arg4;
                    i8 = arg5;
                    o1 = api.W5.KeyframeParser.c(o3, o4, Float.intBitsToFloat(i5), o6, i7, i8);
                    ((api.java.util.List) o0).add(o1);
                    block = 11; continue;
                case 9:
                    i1 = ((api.X5.JsonReader) arg1).p();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i6 = 1;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = bits2;
                    o5 = arg4;
                    i7 = arg5;
                    o1 = api.W5.KeyframeParser.c(o2, o3, Float.intBitsToFloat(i4), o5, i6, i7);
                    ((api.java.util.List) o0).add(o1);
                    block = 9; continue;
                case 11:
                    ((api.X5.JsonReader) arg1).n();
                    block = 3; continue;
                case 12:
                    i6 = 0;
                    o6 = null;
                    o2 = arg1;
                    o3 = arg2;
                    i4 = bits2;
                    o5 = arg4;
                    i7 = arg5;
                    o1 = api.W5.KeyframeParser.c(o2, o3, Float.intBitsToFloat(i4), o5, i6, i7);
                    ((api.java.util.List) o0).add(o1);
                    block = 3; continue;
                case 13:
                    ((api.X5.JsonReader) arg1).k();
                    api.W5.KeyframesParser.b(o0);
                    return o0;
            }
        }
    }

    /** b(Ljava/util/List;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 1;
                    i3 = i0 + -1;
                    if (i1 >= i3) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.Z5.Keyframe.class);
                    i1 = i1 + 1;
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.Z5.Keyframe.class);
                    i4 = Float.floatToRawIntBits(((api.Z5.Keyframe) o3).g);
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    ((api.Z5.Keyframe) o2).h = o4;
                    o4 = ((api.Z5.Keyframe) o2).c;
                    if (o4 != null) { block = 1; continue; }
                case 3:
                    o3 = ((api.Z5.Keyframe) o3).b;
                    if (o3 == null) { block = 1; continue; }
                case 4:
                    ((api.Z5.Keyframe) o2).c = o3;
                    i3 = (o2 instanceof api.P5.PathKeyframe ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.P5.PathKeyframe.class);
                    ((api.P5.PathKeyframe) o2).i();
                    block = 1; continue;
                case 6:
                    o0 = ((api.java.util.List) arg1).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.Z5.Keyframe.class);
                    o1 = ((api.Z5.Keyframe) o0).b;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.Z5.Keyframe) o0).c;
                    if (o1 != null) { block = 10; continue; }
                case 8:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i1 <= i2) { block = 10; continue; }
                case 9:
                    ((api.java.util.List) arg1).remove(o0);
                case 10:
                    return;
            }
        }
    }
}
