package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.SimpleRuleStore */
public final class SimpleRuleStore {
    public static String KLEENE_STAR;
    /** Ljava/util/HashMap; */
    public Object rules;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules = o0;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).setContext(arg1);
        return;
    }

    /** isKleeneStar(Ljava/lang/String;)Z */
    public static int isKleeneStar(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.ch.qos.logback.core.joran.spi.SimpleRuleStore.KLEENE_STAR;
        iA1 = ((api.java.lang.String) o0).$equals(arg1);
        return iA1;
    }

    /** isSuffixPattern(Lch/qos/logback/core/joran/spi/ElementSelector;)Z */
    public static int isSuffixPattern(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= i2) { block = 3; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).get(i1);
                    o0 = api.ch.qos.logback.core.joran.spi.SimpleRuleStore.KLEENE_STAR;
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
            }
        }
    }

    /** addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Lch/qos/logback/core/joran/action/Action;)V */
    public static void addRule(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) arg2).setContext(o0);
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                case 2:
                    ((api.java.util.List) o0).add(arg2);
                    return;
            }
        }
    }

    /** addRule(Lch/qos/logback/core/joran/spi/ElementSelector;Ljava/lang/String;)V */
    public static void addRule$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.ch.qos.logback.core.joran.action.Action.class;
                        o1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o0 = api.ch.qos.logback.core.util.OptionHelper.instantiateByClassName(arg2, o0, o1);
                        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.action.Action.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not instantiate class [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).addRule(arg1, o0);
                case 5:
                    return;
            }
        }
    }

    /** fullPathMatch(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List; */
    public static Object fullPathMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.joran.spi.ElementSelector.class);
                    i2 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) o1).fullPathMatch(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    arg1 = ((api.java.util.HashMap) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** matchActions(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List; */
    public static Object matchActions(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).fullPathMatch(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).suffixMatch(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).prefixMatch(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).middleMatch(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** middleMatch(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List; */
    public static Object middleMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i4 = i1;
                    o3 = o2;
                case 1:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 14; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.ch.qos.logback.core.joran.spi.ElementSelector.class);
                    o6 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o5).peekLast();
                    i7 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o5).size();
                    i8 = 1;
                    if (i7 <= i8) { block = 4; continue; }
                case 3:
                    o7 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o5).get(i1);
                    block = 5; continue;
                case 4:
                    o7 = o2;
                case 5:
                    i6 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).isKleeneStar(o6);
                    if (i6 == 0) { block = 1; continue; }
                case 6:
                    i6 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).isKleeneStar(o7);
                    if (i6 == 0) { block = 1; continue; }
                case 7:
                    o6 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o5).getCopyOfPartList();
                    i7 = ((api.java.util.List) o6).size();
                    i9 = 2;
                    if (i7 <= i9) { block = 9; continue; }
                case 8:
                    ((api.java.util.List) o6).remove(i1);
                    i7 = ((api.java.util.List) o6).size();
                    i7 = i7 - i8;
                    ((api.java.util.List) o6).remove(i7);
                case 9:
                    o7 = api.ch.qos.logback.core.joran.spi.ElementSelector.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.ElementSelector) o7).$init$2(o6);
                    i6 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) o7).isContainedIn(arg1);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    i6 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o7).size();
                    block = 12; continue;
                case 11:
                    i6 = i1;
                case 12:
                    if (i6 <= i4) { block = 1; continue; }
                case 13:
                    o3 = o5;
                    i4 = i6;
                    block = 1; continue;
                case 14:
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    arg1 = ((api.java.util.HashMap) arg1).get(o3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 16:
                    return o2;
            }
        }
    }

    /** prefixMatch(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List; */
    public static Object prefixMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.joran.spi.ElementSelector.class);
                    o5 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o4).peekLast();
                    i5 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).isKleeneStar(o5);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    i5 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) o4).getPrefixMatchLength(arg1);
                    i6 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o4).size();
                    i6 = i6 + -1;
                    if (i5 != i6) { block = 1; continue; }
                case 4:
                    if (i5 <= i1) { block = 1; continue; }
                case 5:
                    o3 = o4;
                    i1 = i5;
                    block = 1; continue;
                case 6:
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    arg1 = ((api.java.util.HashMap) arg1).get(o3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 8:
                    return o2;
            }
        }
    }

    /** suffixMatch(Lch/qos/logback/core/joran/spi/ElementPath;)Ljava/util/List; */
    public static Object suffixMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = o2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.joran.spi.ElementSelector.class);
                    i5 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).isSuffixPattern(o4);
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    i5 = ((api.ch.qos.logback.core.joran.spi.ElementSelector) o4).getTailMatchLength(arg1);
                    if (i5 <= i1) { block = 1; continue; }
                case 4:
                    o3 = o4;
                    i1 = i5;
                    block = 1; continue;
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
                    arg1 = ((api.java.util.HashMap) arg1).get(o3);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    return arg1;
                case 7:
                    return o2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "SimpleRuleStore ( ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "rules = ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.ch.qos.logback.core.joran.spi.SimpleRuleStore) self).rules;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "  ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " )";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
