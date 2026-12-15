package lowered.z;

/** AdGuardEventsSender.kt (z.c) */
public final class AdGuardEventsSender {
    /** Lz/c$a; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** LE1/e; */
    public Object storage;
    /** LD1/h; */
    public Object links;
    /** LQ3/a; */
    public Object httpClient;
    /** LX3/c; */
    public Object jsonSerializer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z.AdGuardEventsSender$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z.AdGuardEventsSender$a) o0).$init(o1);
        api.z.AdGuardEventsSender.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.z.AdGuardEventsSender.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.z.AdGuardEventsSender.f = o0;
        return;
    }

    /** <init>(LE1/e;LD1/h;LQ3/a;LX3/c;)V */
    public static void initialize(Object self, Object storage, Object links, Object httpClient, Object jsonSerializer) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.Intrinsics.g(httpClient, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z.AdGuardEventsSender) self).storage = storage;
        ((api.z.AdGuardEventsSender) self).links = links;
        ((api.z.AdGuardEventsSender) self).httpClient = httpClient;
        ((api.z.AdGuardEventsSender) self).jsonSerializer = jsonSerializer;
        return;
    }

    /** a(LJ3/c;)V */
    public static void a(Object self, Object eventInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(eventInfo, o0);
                    o0 = ((api.z.AdGuardEventsSender) self).jsonSerializer;
                    o1 = ((api.z.AdGuardEventsSender) self).d(eventInfo);
                    o0 = ((api.X3.JsonSerializer) o0).c(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.z.AdGuardEventsSender.f;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Couldn\'t serialize event: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(eventInfo);
                    eventInfo = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(eventInfo);
                    return;
                case 2:
                    eventInfo = ((api.z.AdGuardEventsSender) self).links;
                    o1 = ((api.z.AdGuardEventsSender) self).storage;
                    o1 = ((api.E1.DevSettingsStorage) o1).c();
                    o1 = api.x3.StringExtensions.d(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = ((api.z.AdGuardEventsSender) self).links;
                    o1 = ((api.D1.Links) o1).B();
                case 4:
                    eventInfo = ((api.D1.Links) eventInfo).l(o1);
                    o1 = ((api.z.AdGuardEventsSender) self).httpClient;
                    o2 = api.z.AdGuardEventsSender$b.$allocate();
                    ((api.z.AdGuardEventsSender$b) o2).$init(o0);
                    eventInfo = ((api.Q3.HttpClient) o1).b(eventInfo, o2);
                    o0 = api.z.AdGuardEventsSender.f;
                    api.x3.HttpResponseExtensions.a(eventInfo, o0);
                    return;
            }
        }
    }

    /** b(LJ3/c;Ljava/util/Map;)LK3/i; */
    public static Object b(Object self, Object eventInfo, Object tests) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "eventInfo";
                    api.kotlin.jvm.internal.Intrinsics.g(eventInfo, o0);
                    o0 = "tests";
                    api.kotlin.jvm.internal.Intrinsics.g(tests, o0);
                    o0 = ((api.z.AdGuardEventsSender) self).links;
                    o1 = ((api.z.AdGuardEventsSender) self).storage;
                    o1 = ((api.E1.DevSettingsStorage) o1).c();
                    o1 = api.x3.StringExtensions.d(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z.AdGuardEventsSender) self).links;
                    o1 = ((api.D1.Links) o1).B();
                case 2:
                    o0 = ((api.D1.Links) o0).j(o1);
                    o8 = api.A.SessionStartRequestDto.$allocate();
                    o2 = ((api.J3.EventInfo) eventInfo).e();
                    o3 = ((api.J3.EventInfo) eventInfo).a();
                    o4 = ((api.J3.EventInfo) eventInfo).g();
                    o1 = ((api.J3.EventInfo) eventInfo).f();
                    o5 = ((api.z.AdGuardEventsSender) self).g(o1);
                    eventInfo = ((api.J3.EventInfo) eventInfo).d();
                    if (eventInfo == null) { block = 5; continue; }
                case 3:
                    eventInfo = ((api.z.AdGuardEventsSender) self).e(eventInfo);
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
                    ((api.A.SessionStartRequestDto) o1).$init(o2, o3, o4, o5, o6, o7);
                    eventInfo = ((api.z.AdGuardEventsSender) self).jsonSerializer;
                    eventInfo = ((api.X3.JsonSerializer) eventInfo).c(o8);
                    if (eventInfo == null) { block = 12; continue; }
                case 7:
                    tests = ((api.z.AdGuardEventsSender) self).httpClient;
                    o1 = api.z.AdGuardEventsSender$d.$allocate();
                    ((api.z.AdGuardEventsSender$d) o1).$init(eventInfo);
                    eventInfo = ((api.Q3.HttpClient) tests).b(o0, o1);
                    tests = api.z.AdGuardEventsSender.f;
                    api.x3.HttpResponseExtensions.a(eventInfo, tests);
                    eventInfo = ((api.Q3.HttpResponse) eventInfo).a();
                    if (eventInfo == null) { block = 11; continue; }
                case 8:
                    tests = ((api.z.AdGuardEventsSender) self).jsonSerializer;
                    o0 = api.z.AdGuardEventsSender$c.e;
                    tests = ((api.X3.JsonSerializer) tests).a(eventInfo, o0);
                    tests = bridge.Runtime.cast(tests, api.A.SessionStartResponseDto$i.class);
                    if (tests == null) { block = 10; continue; }
                case 9:
                    eventInfo = ((api.A.SessionStartResponseDto$i) tests).a();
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

    /** c(LJ3/b;)LA/a; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.EventEntity.$allocate();
        o1 = ((api.J3.EventEntity) arg1).getName();
        arg1 = ((api.J3.EventEntity) arg1).getRefererPageName();
        ((api.A.EventEntity) o0).$init(o1, arg1);
        return o0;
    }

    /** d(LJ3/c;)LA/b; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.A.EventInfo.$allocate();
                    o1 = ((api.J3.EventInfo) arg1).e();
                    o2 = ((api.J3.EventInfo) arg1).a();
                    o3 = ((api.J3.EventInfo) arg1).g();
                    o0 = ((api.J3.EventInfo) arg1).f();
                    o4 = ((api.z.AdGuardEventsSender) self).g(o0);
                    o0 = ((api.J3.EventInfo) arg1).c();
                    i5 = 0;
                    o5 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.z.AdGuardEventsSender) self).f(o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = o5;
                case 3:
                    o0 = ((api.J3.EventInfo) arg1).b();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.z.AdGuardEventsSender) self).c(o0);
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = o5;
                case 6:
                    arg1 = ((api.J3.EventInfo) arg1).d();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg1 = ((api.z.AdGuardEventsSender) self).e(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = o5;
                case 9:
                    o0 = o8;
                    o5 = o6;
                    o6 = o7;
                    o7 = arg1;
                    ((api.A.EventInfo) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** e(LJ3/d;)LA/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.A.EventInfoProperties.$allocate();
                    o1 = ((api.J3.EventInfoProperties) arg1).getAppLocale();
                    o2 = ((api.J3.EventInfoProperties) arg1).getSystemLocale();
                    o0 = ((api.J3.EventInfoProperties) arg1).getLicenseStatus();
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
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o5 = o3;
                case 4:
                    o0 = ((api.J3.EventInfoProperties) arg1).getSubscriptionDuration();
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o6 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o6 = o0;
                    block = 8; continue;
                case 7:
                    o6 = o3;
                case 8:
                    o0 = ((api.J3.EventInfoProperties) arg1).getTheme();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o7 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o7 = o0;
                    block = 12; continue;
                case 11:
                    o7 = o3;
                case 12:
                    o0 = ((api.J3.EventInfoProperties) arg1).getRetentionCohort();
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o0 = ((api.java.lang.Enum) o0).name();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o3 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) o0).toUpperCase(o3);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o8 = o0;
                    block = 16; continue;
                case 15:
                    o8 = o3;
                case 16:
                    o9 = ((api.J3.EventInfoProperties) arg1).getExperiment1();
                    o11 = ((api.J3.EventInfoProperties) arg1).getExperiment2();
                    arg1 = ((api.J3.EventInfoProperties) arg1).getExperiment3();
                    o0 = o10;
                    o3 = o5;
                    o4 = o6;
                    o5 = o7;
                    o6 = o8;
                    o7 = o9;
                    o8 = o11;
                    o9 = arg1;
                    ((api.A.EventInfoProperties) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    return o10;
            }
        }
    }

    /** f(LJ3/h;)LA/d; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.EventPageView.$allocate();
        o1 = ((api.J3.EventPageView) arg1).a();
        arg1 = ((api.J3.EventPageView) arg1).b();
        ((api.A.EventPageView) o0).$init(o1, arg1);
        return o0;
    }

    /** g(LJ3/o;)LA/e; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A.EventUserAgent.$allocate();
                    o1 = ((api.J3.EventUserAgent) arg1).a();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.z.AdGuardEventsSender) self).h(o1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = ((api.J3.EventUserAgent) arg1).b();
                    arg1 = ((api.z.AdGuardEventsSender) self).i(arg1);
                    ((api.A.EventUserAgent) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** h(LJ3/p;)LA/f; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.A.EventUserAgentDevice.$allocate();
        o1 = ((api.J3.EventUserAgentDevice) arg1).a();
        arg1 = ((api.J3.EventUserAgentDevice) arg1).b();
        ((api.A.EventUserAgentDevice) o0).$init(o1, arg1);
        return o0;
    }

    /** i(LJ3/q;)LA/g; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.A.EventUserAgentOs.$allocate();
        o1 = ((api.J3.EventUserAgentOs) arg1).a();
        o2 = ((api.J3.EventUserAgentOs) arg1).b();
        arg1 = ((api.J3.EventUserAgentOs) arg1).c();
        ((api.A.EventUserAgentOs) o0).$init(o1, o2, arg1);
        return o0;
    }
}
