package lowered.S4;

/** ContentModelParser.java (S4.h) */
public final class ContentModelParser {
    /** LT4/c$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "ty";
        o1 = "d";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        o0 = api.T4.JsonReader$a.a(o0);
        api.S4.ContentModelParser.a = o0;
        return;
    }

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/c; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.JsonReader) arg1).l();
                    i0 = 2;
                    i1 = i0;
                case 1:
                    i2 = ((api.T4.JsonReader) arg1).o();
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = api.S4.ContentModelParser.a;
                    i2 = ((api.T4.JsonReader) arg1).S(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    if (i2 == i3) { block = 5; continue; }
                case 4:
                    ((api.T4.JsonReader) arg1).T();
                    ((api.T4.JsonReader) arg1).w();
                    block = 1; continue;
                case 5:
                    i1 = ((api.T4.JsonReader) arg1).e0();
                    block = 1; continue;
                case 6:
                    o2 = ((api.T4.JsonReader) arg1).q();
                    block = 8; continue;
                case 7:
                    o2 = o4;
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    return o4;
                case 10:
                    i5 = ((api.java.lang.String) o2).$hashCode();
                    i6 = -1;
                    switch (i5) {
                        case 3239: block = 50; continue;
                        case 3270: block = 47; continue;
                        case 3295: block = 45; continue;
                        case 3307: block = 42; continue;
                        case 3308: block = 39; continue;
                        case 3488: block = 36; continue;
                        case 3633: block = 33; continue;
                        case 3634: block = 30; continue;
                        case 3646: block = 27; continue;
                        case 3669: block = 24; continue;
                        case 3679: block = 21; continue;
                        case 3681: block = 18; continue;
                        case 3705: block = 15; continue;
                        case 3710: block = 12; continue;
                    }
                case 11:
                    i0 = i6;
                    block = 53; continue;
                case 12:
                    o0 = "tr";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 11; continue;
                case 14:
                    i0 = 13;
                    block = 53; continue;
                case 15:
                    o0 = "tm";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 11; continue;
                case 17:
                    i0 = 12;
                    block = 53; continue;
                case 18:
                    o0 = "st";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 11; continue;
                case 20:
                    i0 = 11;
                    block = 53; continue;
                case 21:
                    o0 = "sr";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 11; continue;
                case 23:
                    i0 = 10;
                    block = 53; continue;
                case 24:
                    o0 = "sh";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 11; continue;
                case 26:
                    i0 = 9;
                    block = 53; continue;
                case 27:
                    o0 = "rp";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 11; continue;
                case 29:
                    i0 = 8;
                    block = 53; continue;
                case 30:
                    o0 = "rd";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    block = 11; continue;
                case 32:
                    i0 = 7;
                    block = 53; continue;
                case 33:
                    o0 = "rc";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 11; continue;
                case 35:
                    i0 = 6;
                    block = 53; continue;
                case 36:
                    o0 = "mm";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 11; continue;
                case 38:
                    i0 = 5;
                    block = 53; continue;
                case 39:
                    o0 = "gs";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    block = 11; continue;
                case 41:
                    i0 = 4;
                    block = 53; continue;
                case 42:
                    o0 = "gr";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 11; continue;
                case 44:
                    i0 = 3;
                    block = 53; continue;
                case 45:
                    o3 = "gf";
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 != 0) { block = 53; continue; }
                case 46:
                    block = 11; continue;
                case 47:
                    o0 = "fl";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    block = 11; continue;
                case 49:
                    i0 = i3;
                    block = 53; continue;
                case 50:
                    o0 = "el";
                    i0 = ((api.java.lang.String) o2).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 11; continue;
                case 52:
                    i0 = 0;
                    o0 = null;
                case 53:
                    switch (i0) {
                        case 0: block = 68; continue;
                        case 1: block = 67; continue;
                        case 2: block = 66; continue;
                        case 3: block = 65; continue;
                        case 4: block = 64; continue;
                        case 5: block = 63; continue;
                        case 6: block = 62; continue;
                        case 7: block = 61; continue;
                        case 8: block = 60; continue;
                        case 9: block = 59; continue;
                        case 10: block = 58; continue;
                        case 11: block = 57; continue;
                        case 12: block = 56; continue;
                        case 13: block = 55; continue;
                    }
                case 54:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unknown shape type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    api.U4.Logger.c(arg2);
                    block = 69; continue;
                case 55:
                    o4 = api.S4.AnimatableTransformParser.g(arg1, arg2);
                    block = 69; continue;
                case 56:
                    o4 = api.S4.ShapeTrimPathParser.a(arg1, arg2);
                    block = 69; continue;
                case 57:
                    o4 = api.S4.ShapeStrokeParser.a(arg1, arg2);
                    block = 69; continue;
                case 58:
                    o4 = api.S4.PolystarShapeParser.a(arg1, arg2, i1);
                    block = 69; continue;
                case 59:
                    o4 = api.S4.ShapePathParser.a(arg1, arg2);
                    block = 69; continue;
                case 60:
                    o4 = api.S4.RepeaterParser.a(arg1, arg2);
                    block = 69; continue;
                case 61:
                    o4 = api.S4.RoundedCornersParser.a(arg1, arg2);
                    block = 69; continue;
                case 62:
                    o4 = api.S4.RectangleShapeParser.a(arg1, arg2);
                    block = 69; continue;
                case 63:
                    o4 = api.S4.MergePathsParser.a(arg1);
                    o0 = "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().";
                    ((api.com.airbnb.lottie.LottieComposition) arg2).a(o0);
                    block = 69; continue;
                case 64:
                    o4 = api.S4.GradientStrokeParser.a(arg1, arg2);
                    block = 69; continue;
                case 65:
                    o4 = api.S4.ShapeGroupParser.a(arg1, arg2);
                    block = 69; continue;
                case 66:
                    o4 = api.S4.GradientFillParser.a(arg1, arg2);
                    block = 69; continue;
                case 67:
                    o4 = api.S4.ShapeFillParser.a(arg1, arg2);
                    block = 69; continue;
                case 68:
                    o4 = api.S4.CircleShapeParser.a(arg1, arg2, i1);
                case 69:
                    iA1 = ((api.T4.JsonReader) arg1).o();
                    if (iA1 == 0) { block = 71; continue; }
                case 70:
                    ((api.T4.JsonReader) arg1).w();
                    block = 69; continue;
                case 71:
                    ((api.T4.JsonReader) arg1).j();
                    return o4;
            }
        }
    }
}
