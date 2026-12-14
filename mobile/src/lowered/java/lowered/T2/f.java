package lowered.T2;

/** T2.f */
public final class f {
    /** Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate; */
    public Object a;
    public String b;

    /** <init>(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "template";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T2.f) self).a = arg1;
        arg1 = ((api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate) arg1).$toString();
        o0 = "toString(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.T2.f) self).b = arg1;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).b;
        return o0;
    }

    /** b(Ljava/util/Collection;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "options";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.T2.i.class);
                    i2 = ((api.T2.i) o2).a();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) arg1).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.T2.i.class);
                    i2 = (o1 instanceof api.T2.i$a ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.ALL_DOMAINS;
                    block = 16; continue;
                case 8:
                    i2 = (o1 instanceof api.T2.i$b ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.APPNAME;
                    block = 16; continue;
                case 10:
                    i2 = (o1 instanceof api.T2.i$c ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.IMPORTANT;
                    block = 16; continue;
                case 12:
                    i2 = (o1 instanceof api.T2.i$d ? 1 : 0);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.REMOVEPARAM;
                    block = 16; continue;
                case 14:
                    i1 = (o1 instanceof api.T2.i$e ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    o1 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.THIRDPARTY;
                case 16:
                    ((api.java.util.Collection) arg1).add(o1);
                    block = 5; continue;
                case 17:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 18:
                    o0 = api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.class;
                    o0 = api.java.util.EnumSet.noneOf(o0);
                    ((api.java.util.AbstractCollection) o0).addAll(arg1);
                    arg1 = ((api.T2.f) self).a;
                    arg1 = ((api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate) arg1).generateRuleWithOptions(o0);
                    o0 = "generateRuleWithOptions(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
            }
        }
    }
}
