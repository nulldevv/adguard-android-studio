package lowered.io.sentry.transport;

/** RateLimiter.java (io.sentry.transport.z) */
public final class RateLimiter {
    /** Lio/sentry/transport/p; */
    public Object e;
    /** Lio/sentry/q2; */
    public Object i;
    /** Ljava/util/Map; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Ljava/util/Timer; */
    public Object l;
    /** Ljava/lang/Object; */
    public Object m;

    /** <init>(Lio/sentry/q2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.transport.CurrentDateProvider.b();
        ((api.io.sentry.transport.RateLimiter) self).$init(o0, arg1);
        return;
    }

    /** <init>(Lio/sentry/transport/p;Lio/sentry/q2;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.io.sentry.transport.RateLimiter) self).j = o0;
        o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
        ((api.io.sentry.transport.RateLimiter) self).k = o0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.transport.RateLimiter) self).l = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.transport.RateLimiter) self).m = o0;
        ((api.io.sentry.transport.RateLimiter) self).e = arg1;
        ((api.io.sentry.transport.RateLimiter) self).i = arg2;
        return;
    }

    /** f(Lio/sentry/hints/p;)V */
    public static void f(Object arg1) throws Throwable {
        api.io.sentry.transport.RateLimiter.f0(arg1);
        return;
    }

    /** f0(Lio/sentry/hints/p;)V */
    public static void f0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.hints.SubmissionResult) arg1).b(i0);
        return;
    }

    /** i(ZLio/sentry/hints/k;)V */
    public static void i(int arg1, Object arg2) throws Throwable {
        api.io.sentry.transport.RateLimiter.l0(arg1, arg2);
        return;
    }

    /** l0(ZLio/sentry/hints/k;)V */
    public static void l0(int arg1, Object arg2) throws Throwable {
        ((api.io.sentry.hints.Retryable) arg2).c(arg1);
        return;
    }

    /** n(Lio/sentry/transport/z;)V */
    public static void n(Object arg1) throws Throwable {
        ((api.io.sentry.transport.RateLimiter) arg1).s0();
        return;
    }

    /** p0(Lio/sentry/C;Z)V */
    public static void p0(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.io.sentry.transport.x.$allocate();
        ((api.io.sentry.transport.x) o0).$init();
        o1 = api.io.sentry.hints.SubmissionResult.class;
        api.io.sentry.util.HintUtils.o(arg1, o1, o0);
        o0 = api.io.sentry.transport.y.$allocate();
        ((api.io.sentry.transport.y) o0).$init(arg2);
        oA1 = api.io.sentry.hints.Retryable.class;
        api.io.sentry.util.HintUtils.o(arg1, oA1, o0);
        return;
    }

    /** D(Lio/sentry/B1;Lio/sentry/C;)Lio/sentry/B1; */
    public static Object D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.SentryEnvelope) arg1).c();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.io.sentry.SentryEnvelopeItem.class);
                    o4 = ((api.io.sentry.SentryEnvelopeItem) o3).F();
                    o4 = ((api.io.sentry.SentryEnvelopeItemHeader) o4).b();
                    o4 = ((api.io.sentry.SentryItemType) o4).getItemType();
                    i4 = ((api.io.sentry.transport.RateLimiter) self).X(o4);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                case 5:
                    ((api.java.util.List) o2).add(o3);
                    o4 = ((api.io.sentry.transport.RateLimiter) self).i;
                    o4 = ((api.io.sentry.SentryOptions) o4).getClientReportRecorder();
                    o5 = api.io.sentry.clientreport.DiscardReason.RATELIMIT_BACKOFF;
                    ((api.io.sentry.clientreport.IClientReportRecorder) o4).e(o5, o3);
                    block = 1; continue;
                case 6:
                    if (o2 == null) { block = 14; continue; }
                case 7:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).i;
                    o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                    o3 = api.io.sentry.SentryLevel.INFO;
                    i4 = ((api.java.util.List) o2).size();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    o5 = "%d items will be dropped due rate limiting.";
                    ((api.io.sentry.ILogger) o0).c(o3, o5, o4);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o3 = ((api.io.sentry.SentryEnvelope) arg1).c();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 8:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.io.sentry.SentryEnvelopeItem.class);
                    i5 = ((api.java.util.List) o2).contains(o4);
                    if (i5 != 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.List) o0).add(o4);
                    block = 8; continue;
                case 11:
                    i2 = ((api.java.util.List) o0).isEmpty();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.io.sentry.transport.RateLimiter) self).i;
                    arg1 = ((api.io.sentry.SentryOptions) arg1).getLogger();
                    o0 = api.io.sentry.SentryLevel.INFO;
                    o2 = "Envelope discarded due all items rate limited.";
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.Object[i3];
                    ((api.io.sentry.ILogger) arg1).c(o0, o2, o4);
                    api.io.sentry.transport.RateLimiter.p0(arg2, i3);
                    return o1;
                case 13:
                    arg2 = api.io.sentry.SentryEnvelope.$allocate();
                    arg1 = ((api.io.sentry.SentryEnvelope) arg1).b();
                    ((api.io.sentry.SentryEnvelope) arg2).$init(arg1, o0);
                    return arg2;
                case 14:
                    return arg1;
            }
        }
    }

    /** E0(Lio/sentry/transport/z$b;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.RateLimiter) self).k;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** I0(Ljava/lang/String;Ljava/lang/String;I)V */
    public static void I0(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l2 = 0L, l4 = 0L, l9 = 0L, l12 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = arg1;
                    if (o0 == null) { block = 36; continue; }
                case 1:
                    o2 = ",";
                    i3 = -1;
                    o2 = ((api.java.lang.String) o0).split(o2, i3);
                    i4 = java.lang.reflect.Array.getLength(o2);
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 2:
                    if (i6 >= i4) { block = 38; continue; }
                case 3:
                    o0 = ((Object[]) o2)[i6];
                    o7 = " ";
                    o8 = "";
                    o0 = ((api.java.lang.String) o0).replace(o7, o8);
                    o7 = ":";
                    o0 = ((api.java.lang.String) o0).split(o7, i3);
                    i7 = java.lang.reflect.Array.getLength(o0);
                    i9 = 4;
                    if (i7 <= i9) { block = 5; continue; }
                case 4:
                    o7 = ((Object[]) o0)[i9];
                    block = 6; continue;
                case 5:
                    i7 = 0;
                    o7 = null;
                case 6:
                    i9 = java.lang.reflect.Array.getLength(o0);
                    if (i9 <= 0) { block = 33; continue; }
                case 7:
                    o9 = ((Object[]) o0)[i5];
                    l9 = ((api.io.sentry.transport.RateLimiter) o1).x0(o9);
                    i11 = java.lang.reflect.Array.getLength(o0);
                    i12 = 1;
                    if (i11 <= i12) { block = 33; continue; }
                case 8:
                    o0 = ((Object[]) o0)[i12];
                    o11 = api.java.util.Date.$allocate();
                    o12 = ((api.io.sentry.transport.RateLimiter) o1).e;
                    l12 = ((api.io.sentry.transport.ICurrentDateProvider) o12).a();
                    l12 = l12 + l9;
                    ((api.java.util.Date) o11).$init(l12);
                    if (o0 == null) { block = 34; continue; }
                case 9:
                    i9 = ((api.java.lang.String) o0).isEmpty();
                    if (i9 != 0) { block = 34; continue; }
                case 10:
                    o9 = ";";
                    o10 = ((api.java.lang.String) o0).split(o9, i3);
                    i12 = java.lang.reflect.Array.getLength(o10);
                    i13 = i5;
                case 11:
                    if (i13 >= i12) { block = 33; continue; }
                case 12:
                    o14 = ((Object[]) o10)[i13];
                    o15 = api.io.sentry.DataCategory.Unknown;
                case 13:
                    try {
                        o0 = api.io.sentry.util.StringUtils.c(o14);
                        if (o0 == null) { block = 16; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        o15 = api.io.sentry.DataCategory.valueOf(o0);
                        oA3 = o2;
                        block = 22; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = caughtError;
                        oA3 = o2;
                        block = 21; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        o0 = ((api.io.sentry.transport.RateLimiter) o1).i;
                        o0 = ((api.io.sentry.SentryOptions) o0).getLogger();
                        o5 = api.io.sentry.SentryLevel.ERROR;
                        o3 = "Couldn\'t capitalize: %s";
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    oA3 = o2;
                case 18:
                    try {
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o14};
                        ((api.io.sentry.ILogger) o0).c(o5, o3, o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 19:
                    block = 22; continue;
                case 20:
                    o0 = caughtError;
                case 21:
                    o2 = ((api.io.sentry.transport.RateLimiter) o1).i;
                    o2 = ((api.io.sentry.SentryOptions) o2).getLogger();
                    o3 = api.io.sentry.SentryLevel.INFO;
                    o5 = "Unknown category: %s";
                    o14 = new api.java.lang.Object[] {(api.java.lang.Object) o14};
                    ((api.io.sentry.ILogger) o2).a(o3, o0, o5, o14);
                case 22:
                    o0 = api.io.sentry.DataCategory.Unknown;
                    i0 = ((api.java.lang.Object) o0).$equals(o15);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    i2 = -1;
                    block = 32; continue;
                case 24:
                    o0 = api.io.sentry.DataCategory.MetricBucket;
                    i0 = ((api.java.lang.Object) o0).$equals(o15);
                    if (i0 == 0) { block = 30; continue; }
                case 25:
                    if (o7 == null) { block = 30; continue; }
                case 26:
                    i0 = ((api.java.lang.String) o7).$equals(o8);
                    if (i0 != 0) { block = 30; continue; }
                case 27:
                    i2 = -1;
                    o0 = ((api.java.lang.String) o7).split(o9, i2);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i3 <= 0) { block = 31; continue; }
                case 28:
                    o3 = "custom";
                    i0 = api.io.sentry.util.CollectionUtils.a(o0, o3);
                    if (i0 != 0) { block = 31; continue; }
                case 29:
                    block = 32; continue;
                case 30:
                    i2 = -1;
                case 31:
                    ((api.io.sentry.transport.RateLimiter) o1).v(o15, o11);
                case 32:
                    i13 = i13 + 1;
                    i3 = i2;
                    i5 = 0;
                    o5 = null;
                    o2 = oA3;
                    block = 11; continue;
                case 33:
                    oA3 = o2;
                    i2 = i3;
                    block = 35; continue;
                case 34:
                    oA3 = o2;
                    i2 = i3;
                    o0 = api.io.sentry.DataCategory.All;
                    ((api.io.sentry.transport.RateLimiter) o1).v(o0, o11);
                case 35:
                    i6 = i6 + 1;
                    i3 = i2;
                    i5 = 0;
                    o5 = null;
                    o2 = oA3;
                    block = 2; continue;
                case 36:
                    i0 = 429;
                    i2 = arg3;
                    if (i2 != i0) { block = 38; continue; }
                case 37:
                    o0 = arg2;
                    l2 = ((api.io.sentry.transport.RateLimiter) o1).x0(o0);
                    o0 = api.java.util.Date.$allocate();
                    o4 = ((api.io.sentry.transport.RateLimiter) o1).e;
                    l4 = ((api.io.sentry.transport.ICurrentDateProvider) o4).a();
                    l4 = l4 + l2;
                    ((api.java.util.Date) o0).$init(l4);
                    o2 = api.io.sentry.DataCategory.All;
                    ((api.io.sentry.transport.RateLimiter) o1).v(o2, o0);
                case 38:
                    return;
            }
        }
    }

    /** K(Ljava/lang/String;)Lio/sentry/i; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1963501277: block = 23; continue;
                        case -1639516637: block = 20; continue;
                        case -892481627: block = 17; continue;
                        case -309425751: block = 14; continue;
                        case 96891546: block = 11; continue;
                        case 1536888764: block = 8; continue;
                        case 1984987798: block = 5; continue;
                        case 2141246174: block = 2; continue;
                    }
                case 1:
                    block = 26; continue;
                case 2:
                    o0 = "transaction";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 26; continue;
                case 4:
                    i1 = 7;
                    block = 26; continue;
                case 5:
                    o0 = "session";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 26; continue;
                case 7:
                    i1 = 6;
                    block = 26; continue;
                case 8:
                    o0 = "check_in";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 26; continue;
                case 10:
                    i1 = 5;
                    block = 26; continue;
                case 11:
                    o0 = "event";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 26; continue;
                case 13:
                    i1 = 4;
                    block = 26; continue;
                case 14:
                    o0 = "profile";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 26; continue;
                case 16:
                    i1 = 3;
                    block = 26; continue;
                case 17:
                    o0 = "statsd";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 26; continue;
                case 19:
                    i1 = 2;
                    block = 26; continue;
                case 20:
                    o0 = "replay_video";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 26; continue;
                case 22:
                    i1 = 1;
                    block = 26; continue;
                case 23:
                    o0 = "attachment";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i1 = 0;
                    o1 = null;
                case 26:
                    switch (i1) {
                        case 0: block = 35; continue;
                        case 1: block = 34; continue;
                        case 2: block = 33; continue;
                        case 3: block = 32; continue;
                        case 4: block = 31; continue;
                        case 5: block = 30; continue;
                        case 6: block = 29; continue;
                        case 7: block = 28; continue;
                    }
                case 27:
                    arg1 = api.io.sentry.DataCategory.Unknown;
                    return arg1;
                case 28:
                    arg1 = api.io.sentry.DataCategory.Transaction;
                    return arg1;
                case 29:
                    arg1 = api.io.sentry.DataCategory.Session;
                    return arg1;
                case 30:
                    arg1 = api.io.sentry.DataCategory.Monitor;
                    return arg1;
                case 31:
                    arg1 = api.io.sentry.DataCategory.Error;
                    return arg1;
                case 32:
                    arg1 = api.io.sentry.DataCategory.Profile;
                    return arg1;
                case 33:
                    arg1 = api.io.sentry.DataCategory.MetricBucket;
                    return arg1;
                case 34:
                    arg1 = api.io.sentry.DataCategory.Replay;
                    return arg1;
                case 35:
                    arg1 = api.io.sentry.DataCategory.Attachment;
                    return arg1;
            }
        }
    }

    /** N(Lio/sentry/i;)Z */
    public static int N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Date.$allocate();
                    o1 = ((api.io.sentry.transport.RateLimiter) self).e;
                    l1 = ((api.io.sentry.transport.ICurrentDateProvider) o1).a();
                    ((api.java.util.Date) o0).$init(l1);
                    o1 = ((api.io.sentry.transport.RateLimiter) self).j;
                    o2 = api.io.sentry.DataCategory.All;
                    o1 = ((api.java.util.Map) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Date.class);
                    i2 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Date) o0).after(o1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    o1 = api.io.sentry.DataCategory.Unknown;
                    i1 = ((api.java.lang.Object) o1).$equals(arg1);
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return i3;
                case 5:
                    o1 = ((api.io.sentry.transport.RateLimiter) self).j;
                    arg1 = ((api.java.util.Map) o1).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Date.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.util.Date) o0).after(arg1);
                    iA1 = iA1 ^ i2;
                    return iA1;
                case 7:
                    return i3;
            }
        }
    }

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Date.$allocate();
                    o1 = ((api.io.sentry.transport.RateLimiter) self).e;
                    l1 = ((api.io.sentry.transport.ICurrentDateProvider) o1).a();
                    ((api.java.util.Date) o0).$init(l1);
                    o1 = ((api.io.sentry.transport.RateLimiter) self).j;
                    o1 = ((api.java.util.Map) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.io.sentry.DataCategory.class);
                    o3 = ((api.io.sentry.transport.RateLimiter) self).j;
                    o2 = ((api.java.util.Map) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.util.Date.class);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    i2 = ((api.java.util.Date) o0).after(o2);
                    if (i2 != 0) { block = 1; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** X(Ljava/lang/String;)Z */
    public static int X(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.io.sentry.transport.RateLimiter) self).K(arg1);
        iA1 = ((api.io.sentry.transport.RateLimiter) self).N(arg1);
        return iA1;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).m;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.io.sentry.transport.RateLimiter) self).l;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.Timer) o1).cancel();
                        i1 = 0;
                        o1 = null;
                        ((api.io.sentry.transport.RateLimiter) self).l = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).k;
                    ((api.java.util.List) o0).clear();
                    return;
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) o1;
            }
        }
    }

    /** p(Lio/sentry/transport/z$b;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.transport.RateLimiter) self).k;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).k;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.io.sentry.transport.RateLimiter$b.class);
                    ((api.io.sentry.transport.RateLimiter$b) o1).p(self);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** v(Lio/sentry/i;Ljava/util/Date;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).j;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Date) arg2).after(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.io.sentry.transport.RateLimiter) self).j;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    ((api.io.sentry.transport.RateLimiter) self).s0();
                    arg1 = ((api.io.sentry.transport.RateLimiter) self).m;
                    bridge.Runtime.lock(arg1);
                case 3:
                    try {
                        o0 = ((api.io.sentry.transport.RateLimiter) self).l;
                        if (o0 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.java.util.Timer.$allocate();
                        i1 = 1;
                        ((api.java.util.Timer) o0).$init(i1);
                        ((api.io.sentry.transport.RateLimiter) self).l = o0;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg2 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.io.sentry.transport.RateLimiter) self).l;
                        o1 = api.io.sentry.transport.RateLimiter$a.$allocate();
                        ((api.io.sentry.transport.RateLimiter$a) o1).$init(self);
                        ((api.java.util.Timer) o0).schedule(o1, arg2);
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        bridge.Runtime.unlock(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    throw (Throwable) arg2;
            }
        }
    }

    /** x0(Ljava/lang/String;)J */
    public static long x0(Object self, Object arg1) throws Throwable {
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    l2 = 4652007308841189376L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    block = 4; continue;
                case 3:
                    l0 = 60000L;
                case 4:
                    return l0;
            }
        }
    }
}
