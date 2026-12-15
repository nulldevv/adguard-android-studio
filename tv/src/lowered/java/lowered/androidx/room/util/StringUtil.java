package lowered.androidx.room.util;

/** StringUtil.kt (androidx.room.util.StringUtil) */
public final class StringUtil {
    /** [Ljava/lang/String; */
    public static String[] EMPTY_STRING_ARRAY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        api.androidx.room.util.StringUtil.EMPTY_STRING_ARRAY = o0;
        return;
    }

    /** appendPlaceholders(Ljava/lang/StringBuilder;I)V */
    public static void appendPlaceholders(Object builder, int count) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= count) { block = 5; continue; }
                case 2:
                    o1 = "?";
                    ((api.java.lang.StringBuilder) builder).append(o1);
                    i1 = count + -1;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ",";
                    ((api.java.lang.StringBuilder) builder).append(o1);
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** getEMPTY_STRING_ARRAY$annotations()V */
    public static void getEMPTY_STRING_ARRAY$annotations() throws Throwable {
        return;
    }

    /** joinIntoString(Ljava/util/List;)Ljava/lang/String; */
    public static Object joinIntoString(Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (input == null) { block = 2; continue; }
                case 1:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = ",";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = input;
                    input = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    input = null;
                case 3:
                    return input;
            }
        }
    }

    /** newStringBuilder()Ljava/lang/StringBuilder; */
    public static Object newStringBuilder() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        return o0;
    }

    /** splitToIntList(Ljava/lang/String;)Ljava/util/List; */
    public static Object splitToIntList(Object input) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (input == null) { block = 11; continue; }
                case 1:
                    i1 = 1;
                    o3 = new char[i1];
                    i1 = 44;
                    i2 = 0;
                    o2 = null;
                    ((char[]) o3)[i2] = (char) i1;
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = input;
                    input = api.V7.o.C0(o2, o3, i4, i5, i6, o7);
                    if (input == null) { block = 11; continue; }
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    input = ((api.java.lang.Iterable) input).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) input).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) input).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 5:
                    try {
                        i2 = api.java.lang.Integer.parseInt(o2);
                        o2 = api.java.lang.Integer.valueOf(i2);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = caughtError;
                    o3 = "ROOM";
                    o4 = "Malformed integer list";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o4, o2);
                    o2 = o0;
                case 8:
                    if (o2 == null) { block = 3; continue; }
                case 9:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 10:
                    o0 = o1;
                case 11:
                    return o0;
            }
        }
    }
}
