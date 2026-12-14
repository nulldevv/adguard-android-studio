package lowered.ch.qos.logback.classic.util;

/** ch.qos.logback.classic.util.ContextSelectorStaticBinder */
public final class ContextSelectorStaticBinder {
    /** Lch/qos/logback/classic/util/ContextSelectorStaticBinder; */
    public static Object singleton;
    /** Lch/qos/logback/classic/selector/ContextSelector; */
    public Object contextSelector;
    /** Ljava/lang/Object; */
    public Object key;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.util.ContextSelectorStaticBinder.$allocate();
        ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) o0).$init();
        api.ch.qos.logback.classic.util.ContextSelectorStaticBinder.singleton = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** dynamicalContextSelector(Lch/qos/logback/classic/LoggerContext;Ljava/lang/String;)Lch/qos/logback/classic/selector/ContextSelector; */
    public static Object dynamicalContextSelector(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg2 = api.ch.qos.logback.core.util.Loader.loadClass(arg2);
        o0 = api.ch.qos.logback.classic.LoggerContext.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
        arg2 = ((api.java.lang.Class) arg2).getConstructor(o0);
        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        arg1 = ((api.java.lang.reflect.Constructor) arg2).newInstance(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.selector.ContextSelector.class);
        return arg1;
    }

    /** getSingleton()Lch/qos/logback/classic/util/ContextSelectorStaticBinder; */
    public static Object getSingleton() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.util.ContextSelectorStaticBinder.singleton;
        return o0;
    }

    /** getContextSelector()Lch/qos/logback/classic/selector/ContextSelector; */
    public static Object getContextSelector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) self).contextSelector;
        return o0;
    }

    /** init(Lch/qos/logback/classic/LoggerContext;Ljava/lang/Object;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) self).key;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) self).key = arg2;
                    block = 3; continue;
                case 2:
                    if (o0 != arg2) { block = 9; continue; }
                case 3:
                    arg2 = "logback.ContextSelector";
                    arg2 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperty(arg2);
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg2 = api.ch.qos.logback.classic.selector.DefaultContextSelector.$allocate();
                    ((api.ch.qos.logback.classic.selector.DefaultContextSelector) arg2).$init(arg1);
                    ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) self).contextSelector = arg2;
                    block = 7; continue;
                case 5:
                    o0 = "JNDI";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    arg1 = api.ch.qos.logback.classic.util.ContextSelectorStaticBinder.dynamicalContextSelector(arg1, arg2);
                    ((api.ch.qos.logback.classic.util.ContextSelectorStaticBinder) self).contextSelector = arg1;
                case 7:
                    return;
                case 8:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = "JNDI not supported";
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.lang.IllegalAccessException.$allocate();
                    arg2 = "Only certain classes can access this method.";
                    ((api.java.lang.IllegalAccessException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
