package lowered.o2;

/** OutcomeDelivery.kt (o2.c0) */
public final class OutcomeDelivery$c0 {
    /** LC3/a; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = "settings-catalog-writes";
        o1 = ((api.C3.LoggerFactory) o1).a(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.o2.OutcomeDelivery$c0.LOG = o0;
        return;
    }

    /** a(Lo2/N0;Lo2/A0;Lo2/z0;)V */
    public static void a(Object outcome, Object key, Object host) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outcome";
                    api.kotlin.jvm.internal.Intrinsics.g(outcome, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(host, o0);
                    i0 = (outcome instanceof api.o2.ToggleOutcome$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.o2.OutcomeDelivery$c0.b(host, key, outcome);
                    block = 10; continue;
                case 2:
                    i0 = (outcome instanceof api.o2.ToggleOutcome$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    api.o2.OutcomeDelivery$c0.b(host, key, outcome);
                    outcome = bridge.Runtime.cast(outcome, api.o2.ToggleOutcome$b.class);
                    outcome = ((api.o2.ToggleOutcome$b) outcome).a();
                    ((api.o2.SettingHost) host).d(outcome);
                    block = 10; continue;
                case 4:
                    i0 = (outcome instanceof api.o2.ToggleOutcome$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    api.o2.OutcomeDelivery$c0.b(host, key, outcome);
                    outcome = bridge.Runtime.cast(outcome, api.o2.ToggleOutcome$c.class);
                    outcome = ((api.o2.ToggleOutcome$c) outcome).a();
                    ((api.o2.SettingHost) host).d(outcome);
                    block = 10; continue;
                case 6:
                    i0 = (outcome instanceof api.o2.ToggleOutcome$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    outcome = bridge.Runtime.cast(outcome, api.o2.ToggleOutcome$d.class);
                    outcome = ((api.o2.ToggleOutcome$d) outcome).a();
                    o0 = api.o2.OutcomeDelivery$a$c0$a.$allocate();
                    ((api.o2.OutcomeDelivery$a$c0$a) o0).$init(key, host);
                    ((api.kotlin.jvm.functions.Function1) outcome).invoke(o0);
                    block = 10; continue;
                case 8:
                    i0 = (outcome instanceof api.o2.ToggleOutcome$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.o2.OutcomeDelivery$c0.LOG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The setting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(key);
                    o2 = " could not be written";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = outcome;
                    o2 = bridge.Runtime.cast(o2, api.o2.ToggleOutcome$e.class);
                    o2 = ((api.o2.ToggleOutcome$e) o2).a();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1, o2);
                    api.o2.OutcomeDelivery$c0.b(host, key, outcome);
                case 10:
                    return;
            }
        }
    }

    /** b(Lo2/z0;Lo2/A0;Lo2/N0;)V */
    public static void b(Object host, Object key, Object outcome) throws Throwable {
        Object o0 = null;
        o0 = "host";
        api.kotlin.jvm.internal.Intrinsics.g(host, o0);
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "outcome";
        api.kotlin.jvm.internal.Intrinsics.g(outcome, o0);
        host = ((api.o2.SettingHost) host).g();
        o0 = api.o2.SettingsEvents.$allocate();
        ((api.o2.SettingsEvents) o0).$init(key, outcome);
        key = api.o2.SettingsEvents.class;
        key = api.kotlin.jvm.internal.Reflection.b(key);
        ((api.m3.Bus$e) host).a(key, o0);
        return;
    }

    /** c(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V */
    public static void c(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = ((api.o2.SettingHost) arg4).j();
                    o0 = ((api.o2.CatalogStore) o0).b();
                    ((api.o2.CatalogGenerations) o0).b(arg2);
                    o0 = ((api.o2.SettingHost) arg4).j();
                    o0 = ((api.o2.CatalogStore) o0).a();
                    o0 = ((api.o2.CatalogChoices) o0).b(arg2, arg3);
                    arg1 = ((api.o2.SettingBehavior$f) arg1).a();
                    oA2 = api.java.lang.Boolean.valueOf(arg3);
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(oA2, arg4);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.ToggleOutcome.class);
                    arg3 = (arg1 instanceof api.o2.ToggleOutcome$d ? 1 : 0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.o2.ToggleOutcome$d.$allocate();
                    o1 = api.o2.OutcomeDelivery$b.$allocate();
                    ((api.o2.OutcomeDelivery$b) o1).$init(arg1, arg4, arg2, o0);
                    ((api.o2.ToggleOutcome$d) oA2).$init(o1);
                    api.o2.OutcomeDelivery$c0.a(oA2, arg2, arg4);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.o2.SettingHost) arg4).j();
                    oA2 = ((api.o2.CatalogStore) oA2).a();
                    ((api.o2.CatalogChoices) oA2).a(arg2, o0);
                    api.o2.OutcomeDelivery$c0.a(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** d(Lt7/a;)Lo2/N0; */
    public static Object d(Object write) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "write";
        api.kotlin.jvm.internal.Intrinsics.g(write, o0);
        o0 = api.o2.ToggleOutcome$d.$allocate();
        o1 = api.o2.OutcomeDelivery$c.$allocate();
        ((api.o2.OutcomeDelivery$c) o1).$init(write);
        ((api.o2.ToggleOutcome$d) o0).$init(o1);
        return o0;
    }
}
