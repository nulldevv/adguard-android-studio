package io.sentry;

/** DeduplicateMultithreadedEventProcessor.java */
public final class k implements io.sentry.y {
    public final java.util.Map e;
    public final io.sentry.q2 i;

    public k(io.sentry.q2 item) {
        java.util.HashMap hashMap = new java.util.HashMap();
        java.util.Map map = java.util.Collections.synchronizedMap((java.util.Map) hashMap);
        this.e = map;
        this.i = item;
    }

    public io.sentry.a2 i(io.sentry.a2 item, io.sentry.C item2) {
        Class type = io.sentry.UncaughtExceptionHandlerIntegration$a.class;
        boolean flag = io.sentry.util.j.h(item2, type);
        if (flag) {
            io.sentry.protocol.q item3 = item.w0();
            if (item3 != null) {
                String text = item3.k();
                if (text != null) {
                    Long item4 = item3.j();
                    if (item4 != null) {
                        java.util.Map map = this.e;
                        Object object = map.get((Object) text);
                        Long item5 = (Long) object;
                        if (item5 == null) {
                            java.util.Map map2 = this.e;
                            map2.put((Object) text, (Object) item4);
                            return item;
                        }
                        boolean flag2 = item5.equals((Object) item4);
                        if (flag2) {
                            java.util.Map map3 = this.e;
                            map3.put((Object) text, (Object) item4);
                            return item;
                        }
                        io.sentry.q2 item6 = this.i;
                        io.sentry.ILogger iLogger = item6.getLogger();
                        io.sentry.h2 item7 = io.sentry.h2.INFO;
                        io.sentry.protocol.r item8 = ((io.sentry.u1) item).G();
                        Object[] array = new Object[] {item8};
                        iLogger.c(item7, "Event %s has been dropped due to multi-threaded deduplication", array);
                        io.sentry.hints.h item9 = io.sentry.hints.h.MULTITHREADED_DEDUPLICATION;
                        io.sentry.util.j.r(item2, item9);
                        return null;
                    }
                    return item;
                }
                return item;
            }
            return item;
        }
        return item;
    }
}
