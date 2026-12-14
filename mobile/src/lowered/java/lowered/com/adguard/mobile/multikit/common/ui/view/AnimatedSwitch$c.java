package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c */
public final class AnimatedSwitch$c {
    public String a;
    /** Ljava/util/Map; */
    public Object b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).b = o0;
        return;
    }

    /** a(Ljava/util/Map;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "map";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).b;
                    ((api.java.util.Map) o0).clear();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.l5.g.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).b;
                    ((api.java.util.Map) o2).put(o1, o0);
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).a = arg1;
        return;
    }

    /** c(Ll5/g;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "slot";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).a;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) self).b;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }
}
