package lowered.x;

/** AdGuardEventsSender.kt (x.c) */
public final class AdGuardEventsSender {
    /** Lx/c$a; */
    public static Object e;
    /** LF2/n; */
    public static Object f;
    /** Lt1/e; */
    public Object storage;
    /** Ls1/h; */
    public Object links;
    /** LT2/a; */
    public Object httpClient;
    /** La3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x.AdGuardEventsSender$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x.AdGuardEventsSender$a) o0).$init(o1);
        api.x.AdGuardEventsSender.e = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.x.AdGuardEventsSender.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.x.AdGuardEventsSender.f = o0;
        return;
    }

    /** <init>(Lt1/e;Ls1/h;LT2/a;La3/c;)V */
    public static void initialize(Object self, Object storage, Object links, Object httpClient, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.f(links, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.f(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.f(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.x.AdGuardEventsSender) self).storage = storage;
        ((api.x.AdGuardEventsSender) self).links = links;
        ((api.x.AdGuardEventsSender) self).httpClient = httpClient;
        ((api.x.AdGuardEventsSender) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(LM2/c;)V */
    public static void a(Object self, Object eventInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.Intrinsics.f(eventInfo, o0);
                    o0 = ((api.x.AdGuardEventsSender) self).jsonSerializer;
                    o1 = ((api.x.AdGuardEventsSender) self).d(eventInfo);
                    o0 = ((api.a3.JsonSerializer) o0).c(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.x.AdGuardEventsSender.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Couldn\'t serialize event: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(eventInfo);
                    eventInfo = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).warn(eventInfo);
                    return;
                case 2:
                    eventInfo = ((api.x.AdGuardEventsSender) self).links;
                    o1 = ((api.x.AdGuardEventsSender) self).storage;
                    o1 = ((api.t1.DevSettingsStorage) o1).c();
                    o1 = api.A2.StringExtensions.d(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.x.AdGuardEventsSender) self).links;
                    o1 = ((api.s1.Links) o1).p();
                case 4:
                    eventInfo = ((api.s1.Links) eventInfo).f(o1);
                    o1 = ((api.x.AdGuardEventsSender) self).httpClient;
                    o2 = api.x.AdGuardEventsSender$b.$allocate();
                    ((api.x.AdGuardEventsSender$b) o2).$init(o0);
                    eventInfo = ((api.T2.HttpClient) o1).b(eventInfo, o2);
                    o0 = api.x.AdGuardEventsSender.f;
                    api.A2.HttpResponseExtensions.a(eventInfo, o0);
                    return;
            }
        }
    }

    /** b(LM2/c;Ljava/util/Map;)LN2/i; */
    public static Object b(Object self, Object eventInfo, Object tests) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.Intrinsics.f(eventInfo, o0);
                    o0 = "tests";
                    api.kotlin.jvm.internal.Intrinsics.f(tests, o0);
                    o0 = ((api.x.AdGuardEventsSender) self).links;
                    o1 = ((api.x.AdGuardEventsSender) self).storage;
                    o1 = ((api.t1.DevSettingsStorage) o1).c();
                    o1 = api.A2.StringExtensions.d(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.x.AdGuardEventsSender) self).links;
                    o1 = ((api.s1.Links) o1).p();
                case 2:
                    o0 = ((api.s1.Links) o0).d(o1);
                    o8 = api.y.SessionStartRequestDto.$allocate();
                    o2 = ((api.M2.EventInfo) eventInfo).e();
                    o3 = ((api.M2.EventInfo) eventInfo).a();
                    o4 = ((api.M2.EventInfo) eventInfo).g();
                    o1 = ((api.M2.EventInfo) eventInfo).f();
                    o5 = ((api.x.AdGuardEventsSender) self).f(o1);
                    eventInfo = ((api.M2.EventInfo) eventInfo).d();
                    if (eventInfo == null) { block = 5; continue; }
                case 3:
                    eventInfo = ((api.x.AdGuardEventsSender) self).e(eventInfo);
                case 4:
                    o6 = eventInfo;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    eventInfo = null;
                    block = 4; continue;
                case 6:
                    o1 = o8;
                    o7 = tests;
                    ((api.y.SessionStartRequestDto) o1).$init(o2, o3, o4, o5, o6, o7);
                    eventInfo = ((api.x.AdGuardEventsSender) self).jsonSerializer;
                    eventInfo = ((api.a3.JsonSerializer) eventInfo).c(o8);
                    if (eventInfo == null) { block = 12; continue; }
                case 7:
                    tests = ((api.x.AdGuardEventsSender) self).httpClient;
                    o1 = api.x.AdGuardEventsSender$d.$allocate();
                    ((api.x.AdGuardEventsSender$d) o1).$init(eventInfo);
                    eventInfo = ((api.T2.HttpClient) tests).b(o0, o1);
                    tests = api.x.AdGuardEventsSender.f;
                    api.A2.HttpResponseExtensions.a(eventInfo, tests);
                    eventInfo = ((api.T2.HttpResponse) eventInfo).a();
                    if (eventInfo == null) { block = 11; continue; }
                case 8:
                    tests = ((api.x.AdGuardEventsSender) self).jsonSerializer;
                    o0 = api.x.AdGuardEventsSender$c.e;
                    tests = ((api.a3.JsonSerializer) tests).b(eventInfo, o0);
                    tests = bridge.Runtime.cast(tests, api.y.SessionStartResponseDto$i.class);
                    if (tests == null) { block = 10; continue; }
                case 9:
                    eventInfo = ((api.y.SessionStartResponseDto$i) tests).a();
                    return eventInfo;
                case 10:
                    tests = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to deserialize session start response: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(eventInfo);
                    eventInfo = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) tests).$init(eventInfo);
                    throw (Throwable) tests;
                case 11:
                    eventInfo = api.java.lang.IllegalStateException.$allocate();
                    tests = "Couldn\'t get response for session start request";
                    ((api.java.lang.IllegalStateException) eventInfo).$init(tests);
                    throw (Throwable) eventInfo;
                case 12:
                    eventInfo = api.java.lang.IllegalStateException.$allocate();
                    tests = "Failed to serialize session start request";
                    ((api.java.lang.IllegalStateException) eventInfo).$init(tests);
                    throw (Throwable) eventInfo;
            }
        }
    }

    /** c(LM2/b;)Ly/a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.y.EventEntity.$allocate();
        o1 = ((api.M2.EventEntity) arg1).getName();
        arg1 = ((api.M2.EventEntity) arg1).getRefererPageName();
        ((api.y.EventEntity) o0).$init(o1, arg1);
        return o0;
    }

    /** d(LM2/c;)Ly/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.y.EventInfo.$allocate();
                    o1 = ((api.M2.EventInfo) arg1).e();
                    o2 = ((api.M2.EventInfo) arg1).a();
                    o3 = ((api.M2.EventInfo) arg1).g();
                    o0 = ((api.M2.EventInfo) arg1).f();
                    o4 = ((api.x.AdGuardEventsSender) self).f(o0);
                    ((api.M2.EventInfo) arg1).c();
                    o0 = ((api.M2.EventInfo) arg1).b();
                    i5 = 0;
                    o5 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.x.AdGuardEventsSender) self).c(o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = o5;
                case 3:
                    arg1 = ((api.M2.EventInfo) arg1).d();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.x.AdGuardEventsSender) self).e(arg1);
                    o7 = arg1;
                    block = 6; continue;
                case 5:
                    o7 = o5;
                case 6:
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    ((api.y.EventInfo) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** e(LM2/d;)Ly/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.y.EventInfoProperties.$allocate();
                    o1 = ((api.M2.EventInfoProperties) arg1).getAppLocale();
                    o2 = ((api.M2.EventInfoProperties) arg1).getSystemLocale();
                    o0 = ((api.M2.EventInfoProperties) arg1).getLicenseStatus();
                    i3 = 0;
                    o3 = null;
                    o4 = "toUpperCase(...)";
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o5 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o5);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o5 = o3;
                case 4:
                    o0 = ((api.M2.EventInfoProperties) arg1).getSubscriptionDuration();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o6 = o0;
                    block = 8; continue;
                case 7:
                    o6 = o3;
                case 8:
                    o0 = ((api.M2.EventInfoProperties) arg1).getTheme();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o7 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o7);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o7 = o0;
                    block = 12; continue;
                case 11:
                    o7 = o3;
                case 12:
                    o0 = ((api.M2.EventInfoProperties) arg1).getRetentionCohort();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o3 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o8 = o0;
                    block = 16; continue;
                case 15:
                    o8 = o3;
                case 16:
                    o9 = ((api.M2.EventInfoProperties) arg1).getExperiment1();
                    o11 = ((api.M2.EventInfoProperties) arg1).getExperiment2();
                    arg1 = ((api.M2.EventInfoProperties) arg1).getExperiment3();
                    o0 = o10;
                    o3 = o5;
                    o4 = o6;
                    o5 = o7;
                    o6 = o8;
                    o7 = o9;
                    o8 = o11;
                    o9 = arg1;
                    ((api.y.EventInfoProperties) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    return o10;
            }
        }
    }

    /** f(LM2/n;)Ly/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y.EventUserAgent.$allocate();
                    o1 = ((api.M2.EventUserAgent) arg1).a();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.x.AdGuardEventsSender) self).g(o1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.M2.EventUserAgent) arg1).b();
                    arg1 = ((api.x.AdGuardEventsSender) self).h(arg1);
                    ((api.y.EventUserAgent) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** g(LM2/o;)Ly/f; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.y.EventUserAgentDevice.$allocate();
        o1 = ((api.M2.EventUserAgentDevice) arg1).a();
        arg1 = ((api.M2.EventUserAgentDevice) arg1).b();
        ((api.y.EventUserAgentDevice) o0).$init(o1, arg1);
        return o0;
    }

    /** h(LM2/p;)Ly/g; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.y.EventUserAgentOs.$allocate();
        o1 = ((api.M2.EventUserAgentOs) arg1).a();
        o2 = ((api.M2.EventUserAgentOs) arg1).b();
        arg1 = ((api.M2.EventUserAgentOs) arg1).c();
        ((api.y.EventUserAgentOs) o0).$init(o1, o2, arg1);
        return o0;
    }
}
