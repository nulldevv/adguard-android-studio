package lowered.com.google.crypto.tink.shaded.protobuf;

/** TextFormatEscaper.java (com.google.crypto.tink.shaded.protobuf.m0) */
public final class TextFormatEscaper {

    /** a(Lcom/google/crypto/tink/shaded/protobuf/h;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$a.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$a) o0).$init(arg1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.b(o0);
        return arg1;
    }

    /** b(Lcom/google/crypto/tink/shaded/protobuf/m0$b;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$b) arg1).size();
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$b) arg1).size();
                    if (i1 >= i2) { block = 21; continue; }
                case 2:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$b) arg1).a(i1);
                    i3 = 34;
                    if (i2 == i3) { block = 19; continue; }
                case 3:
                    i3 = 39;
                    if (i2 == i3) { block = 18; continue; }
                case 4:
                    i3 = 92;
                    if (i2 == i3) { block = 17; continue; }
                case 5:
                    switch (i2) {
                        case 7: block = 16; continue;
                        case 8: block = 15; continue;
                        case 9: block = 14; continue;
                        case 10: block = 13; continue;
                        case 11: block = 12; continue;
                        case 12: block = 11; continue;
                        case 13: block = 10; continue;
                    }
                case 6:
                    i4 = 32;
                    if (i2 < i4) { block = 9; continue; }
                case 7:
                    i4 = 126;
                    if (i2 > i4) { block = 9; continue; }
                case 8:
                    i2 = (char) i2;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    block = 20; continue;
                case 9:
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i3 = i2 >>> 6;
                    i3 = i3 & 3;
                    i3 = i3 + 48;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i3 = i2 >>> 3;
                    i3 = i3 & 7;
                    i3 = i3 + 48;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i2 = i2 & 7;
                    i2 = i2 + 48;
                    i2 = (char) i2;
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    block = 20; continue;
                case 10:
                    o2 = "\\r";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 11:
                    o2 = "\\f";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 12:
                    o2 = "\\v";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 13:
                    o2 = "\\n";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 14:
                    o2 = "\\t";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 15:
                    o2 = "\\b";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 16:
                    o2 = "\\a";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 17:
                    o2 = "\\\\";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 18:
                    o2 = "\\\'";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 20; continue;
                case 19:
                    o2 = "\\\"";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 20:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 21:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ByteString.h(arg1);
        arg1 = api.com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.a(arg1);
        return arg1;
    }
}
