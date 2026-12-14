package io.sentry.android.replay.util;

/** Persistable.kt */
public final class l extends java.util.LinkedList {
    public final String e;
    public final io.sentry.q2 i;
    public final java.util.concurrent.ScheduledExecutorService j;
    public final t7.a k;

    public l(String propertyName, io.sentry.q2 options, java.util.concurrent.ScheduledExecutorService persistingExecutor, t7.a cacheProvider) {
        super();
        kotlin.jvm.internal.p.g((Object) propertyName, "propertyName");
        kotlin.jvm.internal.p.g((Object) options, "options");
        kotlin.jvm.internal.p.g((Object) persistingExecutor, "persistingExecutor");
        kotlin.jvm.internal.p.g((Object) cacheProvider, "cacheProvider");
        this.e = propertyName;
        this.i = options;
        this.j = persistingExecutor;
        this.k = cacheProvider;
    }

    public static void a(io.sentry.android.replay.util.l item, io.sentry.a1 item2, io.sentry.android.replay.h item3) {
        io.sentry.android.replay.util.l.j(item, item2, item3);
    }

    public static final void j(io.sentry.android.replay.util.l item, io.sentry.a1 item2, io.sentry.android.replay.h item3) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        kotlin.jvm.internal.p.g((Object) item2, "$recording");
        kotlin.jvm.internal.p.g((Object) item3, "$cache");
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        io.sentry.q2 item4 = item.i;
        io.sentry.Z item5 = item4.getSerializer();
        java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter((java.io.Writer) stringWriter);
        item5.a((Object) item2, (java.io.Writer) bufferedWriter);
        String text = item.e;
        String text2 = stringWriter.toString();
        item3.s0(text, text2);
    }

    public boolean add(Object object) {
        io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
        return this.b(item);
    }

    public boolean addAll(java.util.Collection elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        boolean flag = super.addAll(elements);
        this.h();
        return flag;
    }

    public boolean b(io.sentry.rrweb.b element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        boolean flag = super.add((Object) element);
        this.h();
        return flag;
    }

    public boolean c(io.sentry.rrweb.b item) {
        return super.contains((Object) item);
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof io.sentry.rrweb.b;
        if (flag) {
            io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
            return this.c(item);
        }
        return false;
    }

    public int d() {
        return super.size();
    }

    public int e(io.sentry.rrweb.b item) {
        return super.indexOf((Object) item);
    }

    public int g(io.sentry.rrweb.b item) {
        return super.lastIndexOf((Object) item);
    }

    public final void h() {
        t7.a item = this.k;
        Object object = item.invoke();
        io.sentry.android.replay.h item2 = (io.sentry.android.replay.h) object;
        if (item2 != null) {
            io.sentry.a1 item3 = new io.sentry.a1();
            java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) this);
            item3.b((java.util.List) arrayList);
            io.sentry.q2 item4 = this.i;
            io.sentry.util.thread.a item5 = item4.getMainThreadChecker();
            boolean flag = item5.a();
            if (!flag) {
                java.io.StringWriter stringWriter = new java.io.StringWriter();
                io.sentry.q2 item6 = this.i;
                io.sentry.Z item7 = item6.getSerializer();
                java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter((java.io.Writer) stringWriter);
                item7.a((Object) item3, (java.io.Writer) bufferedWriter);
                String text = this.e;
                String text2 = stringWriter.toString();
                item2.s0(text, text2);
                return;
            }
            java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.j;
            io.sentry.android.replay.util.k item8 = new io.sentry.android.replay.util.k(this, item3, item2);
            ((java.util.concurrent.ExecutorService) scheduledExecutorService).submit((Runnable) item8);
            return;
        }
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof io.sentry.rrweb.b;
        if (flag) {
            io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
            return this.e(item);
        }
        return -1;
    }

    public io.sentry.rrweb.b k() {
        Object object = super.remove();
        io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
        this.h();
        kotlin.jvm.internal.p.f((Object) item, "result");
        return item;
    }

    public boolean l(io.sentry.rrweb.b item) {
        return super.remove((Object) item);
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof io.sentry.rrweb.b;
        if (flag) {
            io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
            return this.g(item);
        }
        return -1;
    }

    public Object remove() {
        io.sentry.rrweb.b item = this.k();
        return item;
    }

    public final boolean remove(Object object) {
        boolean flag = object instanceof io.sentry.rrweb.b;
        if (flag) {
            io.sentry.rrweb.b item = (io.sentry.rrweb.b) object;
            return this.l(item);
        }
        return false;
    }

    public final int size() {
        return this.d();
    }
}
