package lowered.o5;

/** MultiFormatWriter.java (o5.e) */
public final class MultiFormatWriter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o5.MultiFormatWriter$a.a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "No encoder available for format ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    o0 = api.p5.AztecWriter.$allocate();
                    ((api.p5.AztecWriter) o0).$init();
                case 3:
                    o1 = o0;
                    block = 16; continue;
                case 4:
                    o0 = api.t5.DataMatrixWriter.$allocate();
                    ((api.t5.DataMatrixWriter) o0).$init();
                    block = 3; continue;
                case 5:
                    o0 = api.v5.CodaBarWriter.$allocate();
                    ((api.v5.CodaBarWriter) o0).$init();
                    block = 3; continue;
                case 6:
                    o0 = api.w5.PDF417Writer.$allocate();
                    ((api.w5.PDF417Writer) o0).$init();
                    block = 3; continue;
                case 7:
                    o0 = api.v5.ITFWriter.$allocate();
                    ((api.v5.ITFWriter) o0).$init();
                    block = 3; continue;
                case 8:
                    o0 = api.v5.Code128Writer.$allocate();
                    ((api.v5.Code128Writer) o0).$init();
                    block = 3; continue;
                case 9:
                    o0 = api.v5.Code93Writer.$allocate();
                    ((api.v5.Code93Writer) o0).$init();
                    block = 3; continue;
                case 10:
                    o0 = api.v5.Code39Writer.$allocate();
                    ((api.v5.Code39Writer) o0).$init();
                    block = 3; continue;
                case 11:
                    o0 = api.y5.QRCodeWriter.$allocate();
                    ((api.y5.QRCodeWriter) o0).$init();
                    block = 3; continue;
                case 12:
                    o0 = api.v5.UPCAWriter.$allocate();
                    ((api.v5.UPCAWriter) o0).$init();
                    block = 3; continue;
                case 13:
                    o0 = api.v5.EAN13Writer.$allocate();
                    ((api.v5.EAN13Writer) o0).$init();
                    block = 3; continue;
                case 14:
                    o0 = api.v5.UPCEWriter.$allocate();
                    ((api.v5.UPCEWriter) o0).$init();
                    block = 3; continue;
                case 15:
                    o0 = api.v5.EAN8Writer.$allocate();
                    ((api.v5.EAN8Writer) o0).$init();
                    block = 3; continue;
                case 16:
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    o6 = arg5;
                    arg1 = ((api.o5.Writer) o1).a(o2, o3, i4, i5, o6);
                    return arg1;
            }
        }
    }
}
