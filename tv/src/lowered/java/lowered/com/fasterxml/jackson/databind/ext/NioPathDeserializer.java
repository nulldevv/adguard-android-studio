package lowered.com.fasterxml.jackson.databind.ext;

/** NioPathDeserializer.java (com.fasterxml.jackson.databind.ext.NioPathDeserializer) */
public final class NioPathDeserializer {
    public static final boolean areWindowsFilePathsSupported = false;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.listRoots();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 7; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o4 = ((api.java.io.File) o4).getPath();
                    i5 = ((api.java.lang.String) o4).length();
                    i6 = 2;
                    if (i5 < i6) { block = 6; continue; }
                case 3:
                    i5 = ((api.java.lang.String) o4).charAt(i2);
                    i5 = api.java.lang.Character.isLetter(i5);
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    i5 = 1;
                    i4 = ((api.java.lang.String) o4).charAt(i5);
                    i6 = 58;
                    if (i4 != i6) { block = 6; continue; }
                case 5:
                    i2 = i5;
                    block = 7; continue;
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    api.com.fasterxml.jackson.databind.ext.NioPathDeserializer.areWindowsFilePathsSupported = i2;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.file.Path.class;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(o0);
        return;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ext.NioPathDeserializer) self).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/nio/file/Path; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.nio.file.Path.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnexpectedToken$2(o0, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.file.Path.class);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getText();
                    i0 = 58;
                    i1 = ((api.java.lang.String) arg1).indexOf(i0);
                    i2 = 0;
                    o2 = null;
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    arg2 = new api.java.lang.String[i2];
                    arg1 = api.java.nio.file.Paths.get(arg1, arg2);
                    return arg1;
                case 4:
                    i1 = api.com.fasterxml.jackson.databind.ext.NioPathDeserializer.areWindowsFilePathsSupported;
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    i1 = ((api.java.lang.String) arg1).length();
                    i3 = 2;
                    if (i1 < i3) { block = 9; continue; }
                case 6:
                    i1 = ((api.java.lang.String) arg1).charAt(i2);
                    i1 = api.java.lang.Character.isLetter(i1);
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    i1 = 1;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    if (i1 != i0) { block = 9; continue; }
                case 8:
                    arg2 = new api.java.lang.String[i2];
                    arg1 = api.java.nio.file.Paths.get(arg1, arg2);
                    return arg1;
                case 9:
                    try {
                        o0 = api.java.net.URI.$allocate();
                        ((api.java.net.URI) o0).$init(arg1);
                    } catch (caught.api.java.net.URISyntaxException error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 10:
                    try {
                        arg1 = api.java.nio.file.Paths.get(o0);
                    } catch (caught.api.java.nio.file.FileSystemNotFoundException error) {
                        caughtError = error;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.file.Path.class);
                    return arg1;
                case 13:
                    o1 = caughtError;
                case 14:
                    try {
                        o2 = ((api.java.net.URI) o0).getScheme();
                        o3 = api.java.nio.file.spi.FileSystemProvider.class;
                        o3 = api.java.util.ServiceLoader.load(o3);
                        o3 = ((api.java.util.ServiceLoader) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 15:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o4 = bridge.Runtime.cast(o4, api.java.nio.file.spi.FileSystemProvider.class);
                        o5 = ((api.java.nio.file.spi.FileSystemProvider) o4).getScheme();
                        i5 = ((api.java.lang.String) o5).equalsIgnoreCase(o2);
                        if (i5 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    try {
                        arg1 = ((api.java.nio.file.spi.FileSystemProvider) o4).getPath(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 19:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o0, arg1, o1);
                        o0 = bridge.Runtime.cast(o0, api.java.nio.file.Path.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 20:
                    return o0;
                case 21:
                    ((api.java.lang.Throwable) o0).addSuppressed(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.file.Path.class);
                    return arg1;
                case 22:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o1, arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.file.Path.class);
                    return arg1;
            }
        }
    }
}
