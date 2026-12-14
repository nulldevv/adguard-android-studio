package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.ElementSelector */
public final class ElementSelector {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.ElementPath) self).$init();
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.ElementPath) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.ElementPath) self).$init$2(arg1);
        return;
    }

    /** equalityCheck(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int equalityCheck(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.String) arg1).equalsIgnoreCase(arg2);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i1 = (arg1 instanceof api.ch.qos.logback.core.joran.spi.ElementSelector ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.spi.ElementSelector.class);
                    i1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).size();
                    i2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    i2 = i0;
                case 6:
                    if (i2 >= i1) { block = 10; continue; }
                case 7:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).get(i2);
                    o4 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).get(i2);
                    i3 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) self).equalityCheck(o3, o4);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 10:
                    iA1 = 1;
                    return iA1;
                case 11:
                    return i0;
            }
        }
    }

    /** fullPathMatch(Lch/qos/logback/core/joran/spi/ElementPath;)Z */
    public static int fullPathMatch(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).size();
                    i1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    i1 = i2;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).get(i1);
                    o4 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).get(i1);
                    i3 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) self).equalityCheck(o3, o4);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getPrefixMatchLength(Lch/qos/logback/core/joran/spi/ElementPath;)I */
    public static int getPrefixMatchLength(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).partList;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    if (i1 > i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = i2;
                case 8:
                    i2 = i0;
                case 9:
                    if (i0 >= i1) { block = 12; continue; }
                case 10:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).partList;
                    o4 = ((api.java.util.ArrayList) o4).get(i0);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i3 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) self).equalityCheck(o3, o4);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    i2 = i2 + 1;
                    i0 = i0 + 1;
                    block = 9; continue;
                case 12:
                    return i2;
                case 13:
                    return i0;
            }
        }
    }

    /** getTailMatchLength(Lch/qos/logback/core/joran/spi/ElementPath;)I */
    public static int getTailMatchLength(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).partList;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i1 == 0) { block = 12; continue; }
                case 3:
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    if (i1 > i2) { block = 7; continue; }
                case 6:
                    i3 = i1;
                    block = 8; continue;
                case 7:
                    i3 = i2;
                case 8:
                    i4 = 1;
                case 9:
                    if (i4 > i3) { block = 12; continue; }
                case 10:
                    o5 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i6 = i1 - i4;
                    o5 = ((api.java.util.ArrayList) o5).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).partList;
                    i7 = i2 - i4;
                    o6 = ((api.java.util.ArrayList) o6).get(i7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i5 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) self).equalityCheck(o5, o6);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    i0 = i0 + 1;
                    i4 = i4 + 1;
                    block = 9; continue;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).get(i1);
                    o4 = api.java.util.Locale.US;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    i3 = ((api.java.lang.String) o3).$hashCode();
                    i2 = i2 ^ i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i2;
            }
        }
    }

    /** isContainedIn(Lch/qos/logback/core/joran/spi/ElementPath;)Z */
    public static int isContainedIn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).toStableString();
                    o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).toStableString();
                    iA1 = ((api.java.lang.String) arg1).contains(o0);
                    return iA1;
            }
        }
    }
}
