package lowered.com.fasterxml.jackson.core.util;

/** JacksonFeatureSet.java (com.fasterxml.jackson.core.util.JacksonFeatureSet) */
public final class JacksonFeatureSet {
    public int _enabled;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled = arg1;
        return;
    }

    /** fromBitmask(I)Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object fromBitmask(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.$allocate();
        ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).$init(arg1);
        return o0;
    }

    /** fromDefaults([Lcom/fasterxml/jackson/core/util/JacksonFeature;)Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object fromDefaults(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 31;
                    i2 = 0;
                    o2 = null;
                    if (i0 > i1) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i2;
                case 2:
                    if (i2 >= i0) { block = 6; continue; }
                case 3:
                    o3 = ((Object[]) arg1)[i2];
                    i4 = ((api.com.fasterxml.jackson.core.util.JacksonFeature) o3).enabledByDefault();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.com.fasterxml.jackson.core.util.JacksonFeature) o3).getMask();
                    i1 = i1 | i3;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.$allocate();
                    ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) arg1).$init(i1);
                    return arg1;
                case 7:
                    o0 = ((Object[]) arg1)[i2];
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    o0 = "Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalArgumentException) o1).$init(arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** asBitmask()I */
    public static int asBitmask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
        return i0;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/util/JacksonFeature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.core.util.JacksonFeature) arg1).getMask();
                    i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/util/JacksonFeature;)Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
                    iA1 = ((api.com.fasterxml.jackson.core.util.JacksonFeature) arg1).getMask();
                    iA1 = iA1 | i0;
                    i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.$allocate();
                    ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).$init(iA1);
                case 3:
                    return o0;
            }
        }
    }

    /** without(Lcom/fasterxml/jackson/core/util/JacksonFeature;)Lcom/fasterxml/jackson/core/util/JacksonFeatureSet; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
                    iA1 = ((api.com.fasterxml.jackson.core.util.JacksonFeature) arg1).getMask();
                    iA1 = ~iA1;
                    iA1 = iA1 & i0;
                    i0 = ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) self)._enabled;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.JacksonFeatureSet.$allocate();
                    ((api.com.fasterxml.jackson.core.util.JacksonFeatureSet) o0).$init(iA1);
                case 3:
                    return o0;
            }
        }
    }
}
