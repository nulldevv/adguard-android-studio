package lowered.S4;

/** MaskParser.java (S4.x) */
public final class MaskParser {

    /** a(LT4/c;Lcom/airbnb/lottie/h;)LP4/h; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.JsonReader) arg1).l();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    o3 = o2;
                    i4 = i1;
                case 1:
                    i5 = ((api.T4.JsonReader) arg1).o();
                    if (i5 == 0) { block = 40; continue; }
                case 2:
                    o5 = ((api.T4.JsonReader) arg1).Z();
                    ((api.java.lang.String) o5).$hashCode();
                    i6 = ((api.java.lang.String) o5).$hashCode();
                    i7 = 3;
                    i8 = 2;
                    i9 = 1;
                    i10 = -1;
                    switch (i6) {
                        case 111: block = 13; continue;
                        case 3588: block = 10; continue;
                        case 104433: block = 7; continue;
                        case 3357091: block = 4; continue;
                    }
                case 3:
                    i6 = i10;
                    block = 16; continue;
                case 4:
                    o6 = "mode";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    i6 = i7;
                    block = 16; continue;
                case 7:
                    o6 = "inv";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    i6 = i8;
                    block = 16; continue;
                case 10:
                    o6 = "pt";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 12; continue; }
                case 11:
                    block = 3; continue;
                case 12:
                    i6 = i9;
                    block = 16; continue;
                case 13:
                    o6 = "o";
                    i6 = ((api.java.lang.String) o5).$equals(o6);
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    block = 3; continue;
                case 15:
                    i6 = i1;
                case 16:
                    switch (i6) {
                        case 0: block = 39; continue;
                        case 1: block = 38; continue;
                        case 2: block = 37; continue;
                        case 3: block = 18; continue;
                    }
                case 17:
                    ((api.T4.JsonReader) arg1).w();
                    block = 1; continue;
                case 18:
                    o0 = ((api.T4.JsonReader) arg1).q();
                    ((api.java.lang.String) o0).$hashCode();
                    i6 = ((api.java.lang.String) o0).$hashCode();
                    switch (i6) {
                        case 97: block = 28; continue;
                        case 105: block = 25; continue;
                        case 110: block = 22; continue;
                        case 115: block = 20; continue;
                    }
                case 19:
                    i7 = i10;
                    block = 31; continue;
                case 20:
                    o6 = "s";
                    i0 = ((api.java.lang.String) o0).$equals(o6);
                    if (i0 != 0) { block = 31; continue; }
                case 21:
                    block = 19; continue;
                case 22:
                    o6 = "n";
                    i0 = ((api.java.lang.String) o0).$equals(o6);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 19; continue;
                case 24:
                    i7 = i8;
                    block = 31; continue;
                case 25:
                    o6 = "i";
                    i0 = ((api.java.lang.String) o0).$equals(o6);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 19; continue;
                case 27:
                    i7 = i9;
                    block = 31; continue;
                case 28:
                    o6 = "a";
                    i0 = ((api.java.lang.String) o0).$equals(o6);
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    block = 19; continue;
                case 30:
                    i7 = i1;
                case 31:
                    switch (i7) {
                        case 0: block = 36; continue;
                        case 1: block = 35; continue;
                        case 2: block = 34; continue;
                        case 3: block = 33; continue;
                    }
                case 32:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o6 = "Unknown mask mode ";
                    ((api.java.lang.StringBuilder) o0).append(o6);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o5 = ". Defaulting to Add.";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.U4.Logger.c(o0);
                    o0 = api.P4.Mask$a.MASK_MODE_ADD;
                    block = 1; continue;
                case 33:
                    o0 = api.P4.Mask$a.MASK_MODE_SUBTRACT;
                    block = 1; continue;
                case 34:
                    o0 = api.P4.Mask$a.MASK_MODE_NONE;
                    block = 1; continue;
                case 35:
                    o0 = "Animation contains intersect masks. They are not supported but will be treated like add masks.";
                    ((api.com.airbnb.lottie.LottieComposition) arg2).a(o0);
                    o0 = api.P4.Mask$a.MASK_MODE_INTERSECT;
                    block = 1; continue;
                case 36:
                    o0 = api.P4.Mask$a.MASK_MODE_ADD;
                    block = 1; continue;
                case 37:
                    i4 = ((api.T4.JsonReader) arg1).u();
                    block = 1; continue;
                case 38:
                    o2 = api.S4.AnimatableValueParser.k(arg1, arg2);
                    block = 1; continue;
                case 39:
                    o3 = api.S4.AnimatableValueParser.h(arg1, arg2);
                    block = 1; continue;
                case 40:
                    ((api.T4.JsonReader) arg1).j();
                    arg1 = api.P4.Mask.$allocate();
                    ((api.P4.Mask) arg1).$init(o0, o2, o3, i4);
                    return arg1;
            }
        }
    }
}
