package lowered.io.sentry;

/** EnvelopeReader.java (io.sentry.t) */
public final class EnvelopeReader {
    /** Ljava/nio/charset/Charset; */
    public static Object b;
    /** Lio/sentry/Z; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        api.io.sentry.EnvelopeReader.b = o0;
        return;
    }

    /** <init>(Lio/sentry/Z;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.EnvelopeReader) self).a = arg1;
        return;
    }

    /** a(Ljava/io/InputStream;)Lio/sentry/B1; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1024;
                    o0 = new byte[i0];
                    o1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o1).$init();
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    i5 = i2;
                    i4 = i3;
                case 1:
                    try {
                        i6 = ((api.java.io.InputStream) arg1).read(o0);
                        i7 = 10;
                        if (i6 <= 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        i8 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        if (i4 != i3) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        if (i8 >= i6) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i9 = ((byte[]) o0)[i8];
                        if (i9 != i7) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i4 = i5 + i8;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        i8 = i8 + 1;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o1).write(o0, i2, i6);
                        i5 = i5 + i6;
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        arg1 = ((api.java.io.ByteArrayOutputStream) o1).toByteArray();
                        i0 = java.lang.reflect.Array.getLength(arg1);
                        if (i0 == 0) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        if (i4 == i3) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.io.sentry.EnvelopeReader) self).b(arg1, i2, i4);
                        if (o0 == null) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i4 = i4 + 1;
                        o2 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o2).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i5 = i4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        i6 = java.lang.reflect.Array.getLength(arg1);
                        if (i5 >= i6) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        i6 = ((byte[]) arg1)[i5];
                        if (i6 != i7) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        i5 = i5 + 1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i5 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        if (i5 == i3) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        i6 = i5 - i4;
                        o4 = ((api.io.sentry.EnvelopeReader) self).c(arg1, i4, i6);
                        if (o4 == null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        i6 = ((api.io.sentry.SentryEnvelopeItemHeader) o4).a();
                        if (i6 <= 0) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        i6 = ((api.io.sentry.SentryEnvelopeItemHeader) o4).a();
                        i6 = i6 + i5;
                        i8 = i6 + 1;
                        i9 = java.lang.reflect.Array.getLength(arg1);
                        if (i8 > i9) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        i5 = i5 + 1;
                        o5 = api.java.util.Arrays.copyOfRange(arg1, i5, i8);
                        o9 = api.io.sentry.SentryEnvelopeItem.$allocate();
                        ((api.io.sentry.SentryEnvelopeItem) o9).$init$2(o4, o5);
                        ((api.java.util.List) o2).add(o9);
                        i4 = java.lang.reflect.Array.getLength(arg1);
                        if (i8 != i4) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        i4 = i6 + 2;
                        i5 = java.lang.reflect.Array.getLength(arg1);
                        if (i4 != i5) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    try {
                        iA1 = ((byte[]) arg1)[i8];
                        if (iA1 != i7) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 28:
                    try {
                        arg1 = api.io.sentry.SentryEnvelope.$allocate();
                        ((api.io.sentry.SentryEnvelope) arg1).$init(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 29:
                    ((api.java.io.ByteArrayOutputStream) o1).close();
                    return arg1;
                case 30:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Envelope has invalid data following an item.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 31:
                    try {
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Invalid length for item at index \'";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        i2 = ((api.java.util.List) o2).size();
                        ((api.java.lang.StringBuilder) o3).append(i2);
                        o2 = "\'. Item is \'";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        ((api.java.lang.StringBuilder) o3).append(i8);
                        o2 = "\' bytes. There are \'";
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        iA1 = java.lang.reflect.Array.getLength(arg1);
                        ((api.java.lang.StringBuilder) o3).append(iA1);
                        arg1 = "\' in the buffer.";
                        ((api.java.lang.StringBuilder) o3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 32:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o3 = "Item header at index \'";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        i2 = ((api.java.util.List) o2).size();
                        ((api.java.lang.StringBuilder) o0).append(i2);
                        o2 = "\' is null or empty.";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 33:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o3 = "Invalid envelope. Item at index \'";
                        ((api.java.lang.StringBuilder) o0).append(o3);
                        i2 = ((api.java.util.List) o2).size();
                        ((api.java.lang.StringBuilder) o0).append(i2);
                        o2 = "\'. has no header delimiter.";
                        ((api.java.lang.StringBuilder) o0).append(o2);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 34:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Envelope header is null.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 35:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Envelope contains no header.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 36:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Empty stream.";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 37:
                    try {
                        ((api.java.io.ByteArrayOutputStream) o1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 39; continue;
                    }
                case 38:
                    block = 40; continue;
                case 39:
                    o0 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(o0);
                case 40:
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([BII)Lio/sentry/C1; */
    public static Object b(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.$allocate();
                    o1 = api.io.sentry.EnvelopeReader.b;
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3, o1);
                    arg1 = api.java.io.StringReader.$allocate();
                    ((api.java.io.StringReader) arg1).$init(o0);
                case 1:
                    try {
                        oA2 = ((api.io.sentry.EnvelopeReader) self).a;
                        oA3 = api.io.sentry.SentryEnvelopeHeader.class;
                        oA2 = ((api.io.sentry.ISerializer) oA2).c(arg1, oA3);
                        oA2 = bridge.Runtime.cast(oA2, api.io.sentry.SentryEnvelopeHeader.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.StringReader) arg1).close();
                    return oA2;
                case 3:
                    oA2 = caughtError;
                case 4:
                    try {
                        ((api.java.io.StringReader) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) oA2).addSuppressed(arg1);
                case 7:
                    throw (Throwable) oA2;
            }
        }
    }

    /** c([BII)Lio/sentry/Z1; */
    public static Object c(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.$allocate();
                    o1 = api.io.sentry.EnvelopeReader.b;
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3, o1);
                    arg1 = api.java.io.StringReader.$allocate();
                    ((api.java.io.StringReader) arg1).$init(o0);
                case 1:
                    try {
                        oA2 = ((api.io.sentry.EnvelopeReader) self).a;
                        oA3 = api.io.sentry.SentryEnvelopeItemHeader.class;
                        oA2 = ((api.io.sentry.ISerializer) oA2).c(arg1, oA3);
                        oA2 = bridge.Runtime.cast(oA2, api.io.sentry.SentryEnvelopeItemHeader.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.io.StringReader) arg1).close();
                    return oA2;
                case 3:
                    oA2 = caughtError;
                case 4:
                    try {
                        ((api.java.io.StringReader) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) oA2).addSuppressed(arg1);
                case 7:
                    throw (Throwable) oA2;
            }
        }
    }
}
