package lowered.j9;

/** DataUtil.java (j9.b) */
public final class DataUtil {
    /** Ljava/util/regex/Pattern; */
    public static Object a;
    /** [C */
    public static char[] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "(?i)\\bcharset=\\s*(?:[\"\'])?([^\\s,;\"\']*)";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.j9.DataUtil.a = o0;
        o0 = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        o0 = ((api.java.lang.String) o0).toCharArray();
        api.j9.DataUtil.b = o0;
        return;
    }

    /** a(Ljava/io/InputStream;Ljava/io/OutputStream;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32768;
                    o0 = new byte[i0];
                case 1:
                    i1 = ((api.java.io.InputStream) arg1).read(o0);
                    i2 = -1;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    ((api.java.io.OutputStream) arg2).write(o0, i2, i1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/nio/ByteBuffer;)Lj9/b$a; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.nio.Buffer) arg1).mark();
                    i0 = 4;
                    o1 = new byte[i0];
                    i2 = ((api.java.nio.Buffer) arg1).remaining();
                    if (i2 < i0) { block = 2; continue; }
                case 1:
                    ((api.java.nio.ByteBuffer) arg1).get(o1);
                    ((api.java.nio.Buffer) arg1).rewind();
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    i0 = ((byte[]) o1)[iA0];
                    i2 = 3;
                    i3 = 2;
                    i4 = -1;
                    i5 = -2;
                    i6 = 1;
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i7 = ((byte[]) o1)[i6];
                    if (i7 != 0) { block = 6; continue; }
                case 4:
                    i7 = ((byte[]) o1)[i3];
                    if (i7 != i5) { block = 6; continue; }
                case 5:
                    i7 = ((byte[]) o1)[i2];
                    if (i7 == i4) { block = 10; continue; }
                case 6:
                    if (i0 != i4) { block = 11; continue; }
                case 7:
                    i7 = ((byte[]) o1)[i6];
                    if (i7 != i5) { block = 11; continue; }
                case 8:
                    i7 = ((byte[]) o1)[i3];
                    if (i7 != 0) { block = 11; continue; }
                case 9:
                    i2 = ((byte[]) o1)[i2];
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o0 = api.j9.DataUtil$a.$allocate();
                    o1 = "UTF-32";
                    ((api.j9.DataUtil$a) o0).$init(o1, iA0);
                    return o0;
                case 11:
                    if (i0 != i5) { block = 13; continue; }
                case 12:
                    i2 = ((byte[]) o1)[i6];
                    if (i2 == i4) { block = 15; continue; }
                case 13:
                    if (i0 != i4) { block = 16; continue; }
                case 14:
                    i2 = ((byte[]) o1)[i6];
                    if (i2 != i5) { block = 16; continue; }
                case 15:
                    o0 = api.j9.DataUtil$a.$allocate();
                    o1 = "UTF-16";
                    ((api.j9.DataUtil$a) o0).$init(o1, iA0);
                    return o0;
                case 16:
                    iA0 = -17;
                    if (i0 != iA0) { block = 20; continue; }
                case 17:
                    iA0 = ((byte[]) o1)[i6];
                    i0 = -69;
                    if (iA0 != i0) { block = 20; continue; }
                case 18:
                    iA0 = ((byte[]) o1)[i3];
                    i0 = -65;
                    if (iA0 != i0) { block = 20; continue; }
                case 19:
                    arg1 = api.j9.DataUtil$a.$allocate();
                    o0 = "UTF-8";
                    ((api.j9.DataUtil$a) arg1).$init(o0, i6);
                    return arg1;
                case 20:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** c()Ljava/nio/ByteBuffer; */
    public static Object c() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        return o0;
    }

    /** d(Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.j9.DataUtil.a;
                    arg1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    i1 = ((api.java.util.regex.Matcher) arg1).find();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i0);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o0 = "charset=";
                    o1 = "";
                    arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
                    arg1 = api.j9.DataUtil.h(arg1);
                    return arg1;
                case 4:
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/String; */
    public static Object e() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                    o1 = api.java.util.Random.$allocate();
                    ((api.java.util.Random) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 32;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.j9.DataUtil.b;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i4 = ((api.java.util.Random) o1).nextInt(i4);
                    i3 = ((char[]) o3)[i4];
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.k9.StringUtil.n(o0);
                    return o0;
            }
        }
    }

    /** f(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;Lorg/jsoup/parser/g;)Ll9/f; */
    public static Object f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l6 = 0L, l11 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg3;
                    o2 = arg4;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.l9.Document.$allocate();
                    ((api.l9.Document) o0).$init(o1);
                    return o0;
                case 2:
                    i3 = 32768;
                    i4 = 0;
                    o4 = null;
                    o0 = api.k9.ConstrainableInputStream.p(o0, i3, i4);
                    ((api.java.io.InputStream) o0).mark(i3);
                    i5 = 5119;
                    o5 = api.j9.DataUtil.g(o0, i5);
                    i6 = ((api.java.io.InputStream) o0).read();
                    i7 = -1;
                    i8 = 1;
                    if (i6 != i7) { block = 4; continue; }
                case 3:
                    i6 = i8;
                    block = 5; continue;
                case 4:
                    i6 = i4;
                case 5:
                    ((api.java.io.InputStream) o0).reset();
                    o7 = api.j9.DataUtil.b(o5);
                    if (o7 == null) { block = 7; continue; }
                case 6:
                    o9 = api.j9.DataUtil$a.a(o7);
                    block = 8; continue;
                case 7:
                    o9 = arg2;
                case 8:
                    o10 = "UTF-8";
                    i11 = 0;
                    o11 = null;
                    if (o9 != null) { block = 39; continue; }
                case 9:
                    try {
                        o12 = api.java.nio.charset.Charset.forName(o10);
                        o5 = ((api.java.nio.charset.Charset) o12).decode(o5);
                        i12 = ((api.java.nio.CharBuffer) o5).hasArray();
                        if (i12 == 0) { block = 12; continue; }
                    } catch (caught.i9.UncheckedIOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        o12 = api.java.io.CharArrayReader.$allocate();
                        o5 = ((api.java.nio.CharBuffer) o5).array();
                        ((api.java.io.CharArrayReader) o12).$init(o5);
                        o5 = ((api.org.jsoup.parser.Parser) o2).c(o12, o1);
                        block = 13; continue;
                    } catch (caught.i9.UncheckedIOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 38; continue;
                    } catch (caught.i9.UncheckedIOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o5 = ((api.java.nio.CharBuffer) o5).$toString();
                        o5 = ((api.org.jsoup.parser.Parser) o2).d(o5, o1);
                    } catch (caught.i9.UncheckedIOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    o12 = "meta[http-equiv=content-type], meta[charset]";
                    o12 = ((api.l9.Element) o5).E0(o12);
                    o12 = ((api.java.util.AbstractCollection) o12).iterator();
                    o13 = o11;
                case 14:
                    i14 = ((api.java.util.Iterator) o12).hasNext();
                    if (i14 == 0) { block = 21; continue; }
                case 15:
                    o14 = ((api.java.util.Iterator) o12).next();
                    o14 = bridge.Runtime.cast(o14, api.l9.Element.class);
                    o15 = "http-equiv";
                    i15 = ((api.l9.Node) o14).p(o15);
                    if (i15 == 0) { block = 17; continue; }
                case 16:
                    o13 = "content";
                    o13 = ((api.l9.Node) o14).c(o13);
                    o13 = api.j9.DataUtil.d(o13);
                case 17:
                    if (o13 != null) { block = 20; continue; }
                case 18:
                    o15 = "charset";
                    i16 = ((api.l9.Node) o14).p(o15);
                    if (i16 == 0) { block = 20; continue; }
                case 19:
                    o13 = ((api.l9.Node) o14).c(o15);
                case 20:
                    if (o13 == null) { block = 14; continue; }
                case 21:
                    if (o13 != null) { block = 32; continue; }
                case 22:
                    i12 = ((api.l9.Element) o5).i();
                    if (i12 <= 0) { block = 32; continue; }
                case 23:
                    o12 = ((api.l9.Node) o5).h(i4);
                    i14 = (o12 instanceof api.l9.XmlDeclaration ? 1 : 0);
                    if (i14 == 0) { block = 25; continue; }
                case 24:
                    o12 = bridge.Runtime.cast(o12, api.l9.XmlDeclaration.class);
                    block = 29; continue;
                case 25:
                    i14 = (o12 instanceof api.l9.Comment ? 1 : 0);
                    if (i14 == 0) { block = 28; continue; }
                case 26:
                    o12 = bridge.Runtime.cast(o12, api.l9.Comment.class);
                    i14 = ((api.l9.Comment) o12).Y();
                    if (i14 == 0) { block = 28; continue; }
                case 27:
                    o12 = ((api.l9.Comment) o12).U();
                    block = 29; continue;
                case 28:
                    o12 = o11;
                case 29:
                    if (o12 == null) { block = 32; continue; }
                case 30:
                    o14 = ((api.l9.XmlDeclaration) o12).W();
                    o15 = "xml";
                    i14 = ((api.java.lang.String) o14).equalsIgnoreCase(o15);
                    if (i14 == 0) { block = 32; continue; }
                case 31:
                    o13 = "encoding";
                    o13 = ((api.l9.XmlDeclaration) o12).c(o13);
                case 32:
                    o12 = api.j9.DataUtil.h(o13);
                    if (o12 == null) { block = 35; continue; }
                case 33:
                    i13 = ((api.java.lang.String) o12).equalsIgnoreCase(o10);
                    if (i13 != 0) { block = 35; continue; }
                case 34:
                    o5 = ((api.java.lang.String) o12).trim();
                    o6 = "[\"\']";
                    o9 = "";
                    o9 = ((api.java.lang.String) o5).replaceAll(o6, o9);
                    block = 40; continue;
                case 35:
                    if (i6 != 0) { block = 37; continue; }
                case 36:
                    block = 40; continue;
                case 37:
                    o11 = o5;
                    block = 40; continue;
                case 38:
                    o0 = ((api.i9.UncheckedIOException) o0).a();
                    throw (Throwable) o0;
                case 39:
                    o5 = "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML";
                    api.j9.Validate.i(o9, o5);
                case 40:
                    if (o11 != null) { block = 52; continue; }
                case 41:
                    if (o9 != null) { block = 43; continue; }
                case 42:
                    o9 = o10;
                case 43:
                    o5 = api.java.io.BufferedReader.$allocate();
                    o6 = api.java.io.InputStreamReader.$allocate();
                    ((api.java.io.InputStreamReader) o6).$init$2(o0, o9);
                    ((api.java.io.BufferedReader) o5).$init(o6, i3);
                    if (o7 == null) { block = 48; continue; }
                case 44:
                    i3 = api.j9.DataUtil$a.b(o7);
                    if (i3 == 0) { block = 48; continue; }
                case 45:
                    l6 = 1L;
                    l11 = ((api.java.io.BufferedReader) o5).skip(l6);
                    i3 = Long.compare(l11, l6);
                    if (i3 != 0) { block = 47; continue; }
                case 46:
                    i4 = i8;
                case 47:
                    api.j9.Validate.d(i4);
                case 48:
                    try {
                        o11 = ((api.org.jsoup.parser.Parser) o2).c(o5, o1);
                    } catch (caught.i9.UncheckedIOException error) {
                        caughtError = error;
                        block = 51; continue;
                    }
                case 49:
                    o1 = api.java.nio.charset.Charset.forName(o9);
                    o2 = ((api.l9.Document) o11).R0();
                    ((api.l9.Document$a) o2).c(o1);
                    i1 = ((api.java.nio.charset.Charset) o1).canEncode();
                    if (i1 != 0) { block = 52; continue; }
                case 50:
                    o1 = api.java.nio.charset.Charset.forName(o10);
                    ((api.l9.Document) o11).M0(o1);
                    block = 52; continue;
                case 51:
                    o0 = caughtError;
                    o1 = o0;
                    o0 = ((api.i9.UncheckedIOException) o1).a();
                    throw (Throwable) o0;
                case 52:
                    ((api.java.io.InputStream) o0).close();
                    return o11;
            }
        }
    }

    /** g(Ljava/io/InputStream;I)Ljava/nio/ByteBuffer; */
    public static Object g(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "maxSize must be 0 (unlimited) or larger";
                    api.j9.Validate.e(i0, o1);
                    i0 = 32768;
                    arg1 = api.k9.ConstrainableInputStream.p(arg1, i0, arg2);
                    arg1 = ((api.k9.ConstrainableInputStream) arg1).i(arg2);
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    o1 = "[\"\']";
                    o2 = "";
                    arg1 = ((api.java.lang.String) arg1).replaceAll(o1, o2);
                case 4:
                    try {
                        i1 = api.java.nio.charset.Charset.isSupported(arg1);
                        if (i1 == 0) { block = 6; continue; }
                    } catch (caught.api.java.nio.charset.IllegalCharsetNameException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        return arg1;
                    } catch (caught.api.java.nio.charset.IllegalCharsetNameException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        o1 = api.java.util.Locale.ENGLISH;
                        arg1 = ((api.java.lang.String) arg1).toUpperCase(o1);
                        i1 = api.java.nio.charset.Charset.isSupported(arg1);
                    } catch (caught.api.java.nio.charset.IllegalCharsetNameException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    return o0;
            }
        }
    }
}
