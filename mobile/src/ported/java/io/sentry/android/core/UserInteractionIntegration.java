package io.sentry.android.core;

/** UserInteractionIntegration.java */
public final class UserInteractionIntegration implements io.sentry.f0, java.io.Closeable, android.app.Application.ActivityLifecycleCallbacks {
    public final android.app.Application e;
    public io.sentry.O i;
    public io.sentry.android.core.SentryAndroidOptions j;
    public final boolean k;

    public UserInteractionIntegration(android.app.Application application, io.sentry.android.core.h0 item) {
        Object object = io.sentry.util.p.c((Object) application, "Application is required");
        android.app.Application application2 = (android.app.Application) object;
        this.e = application2;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.j;
        boolean flag = item.b("androidx.core.view.GestureDetectorCompat", (io.sentry.q2) sentryAndroidOptions);
        this.k = flag;
    }

    public void close() {
        android.app.Application application = this.e;
        application.unregisterActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.j;
        if (sentryAndroidOptions == null) {
            return;
        }
        io.sentry.ILogger iLogger = ((io.sentry.q2) sentryAndroidOptions).getLogger();
        io.sentry.h2 item = io.sentry.h2.DEBUG;
        Object[] array = new Object[0];
        iLogger.c(item, "UserInteractionIntegration removed.", array);
    }

    public final void f(android.app.Activity activity) {
        android.view.Window window = activity.getWindow();
        if (window != null) {
            io.sentry.O item = this.i;
            if (item == null) {
                return;
            }
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.j;
            if (sentryAndroidOptions == null) {
                return;
            }
            android.view.Window.Callback callback = window.getCallback();
            if (callback != null) {
                io.sentry.O item2 = this.i;
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions2 = this.j;
                io.sentry.android.core.internal.gestures.g item3 = new io.sentry.android.core.internal.gestures.g(activity, item2, sentryAndroidOptions2);
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions3 = this.j;
                io.sentry.android.core.internal.gestures.h item4 = new io.sentry.android.core.internal.gestures.h(callback, (android.content.Context) activity, item3, (io.sentry.q2) sentryAndroidOptions3);
                window.setCallback((android.view.Window.Callback) item4);
                return;
            }
            io.sentry.android.core.internal.gestures.b item5 = new io.sentry.android.core.internal.gestures.b();
            io.sentry.O item6 = this.i;
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions4 = this.j;
            io.sentry.android.core.internal.gestures.g item7 = new io.sentry.android.core.internal.gestures.g(activity, item6, sentryAndroidOptions4);
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions5 = this.j;
            io.sentry.android.core.internal.gestures.h item8 = new io.sentry.android.core.internal.gestures.h((android.view.Window.Callback) item5, (android.content.Context) activity, item7, (io.sentry.q2) sentryAndroidOptions5);
            window.setCallback((android.view.Window.Callback) item8);
            return;
        }
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions6 = this.j;
        if (sentryAndroidOptions6 == null) {
            return;
        }
        io.sentry.ILogger iLogger = ((io.sentry.q2) sentryAndroidOptions6).getLogger();
        io.sentry.h2 item9 = io.sentry.h2.INFO;
        Object[] array = new Object[0];
        iLogger.c(item9, "Window was null in startTracking", array);
    }

    public final void i(android.app.Activity activity) {
        android.view.Window window = activity.getWindow();
        if (window != null) {
            android.view.Window.Callback callback = window.getCallback();
            boolean flag = callback instanceof io.sentry.android.core.internal.gestures.h;
            if (!flag) {
                return;
            }
            io.sentry.android.core.internal.gestures.h item = (io.sentry.android.core.internal.gestures.h) callback;
            item.c();
            android.view.Window.Callback callback2 = item.a();
            boolean flag2 = callback2 instanceof io.sentry.android.core.internal.gestures.b;
            if (!flag2) {
                android.view.Window.Callback callback3 = item.a();
                window.setCallback(callback3);
                return;
            }
            window.setCallback((android.view.Window.Callback) null);
            return;
        }
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = this.j;
        if (sentryAndroidOptions == null) {
            return;
        }
        io.sentry.ILogger iLogger = ((io.sentry.q2) sentryAndroidOptions).getLogger();
        io.sentry.h2 item2 = io.sentry.h2.INFO;
        Object[] array = new Object[0];
        iLogger.c(item2, "Window was null in stopTracking", array);
    }

    public void onActivityCreated(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityDestroyed(android.app.Activity activity) {

    }

    public void onActivityPaused(android.app.Activity activity) {
        this.i(activity);
    }

    public void onActivityResumed(android.app.Activity activity) {
        this.f(activity);
    }

    public void onActivitySaveInstanceState(android.app.Activity activity, android.os.Bundle bundle) {

    }

    public void onActivityStarted(android.app.Activity activity) {

    }

    public void onActivityStopped(android.app.Activity activity) {

    }

    public void v(io.sentry.O item, io.sentry.q2 item2) {
        boolean flag = item2 instanceof io.sentry.android.core.SentryAndroidOptions;
        if (!flag) {
            Object object = io.sentry.util.p.c((Object) null, "SentryAndroidOptions is required");
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions = (io.sentry.android.core.SentryAndroidOptions) object;
            this.j = sentryAndroidOptions;
            Object object2 = io.sentry.util.p.c((Object) item, "Hub is required");
            io.sentry.O item3 = (io.sentry.O) object2;
            this.i = item3;
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions2 = this.j;
            boolean flag2 = ((io.sentry.q2) sentryAndroidOptions2).isEnableUserInteractionBreadcrumbs();
            if (flag2) {
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions3 = this.j;
                io.sentry.ILogger iLogger = ((io.sentry.q2) sentryAndroidOptions3).getLogger();
                io.sentry.h2 item4 = io.sentry.h2.DEBUG;
                Boolean item5 = Boolean.valueOf(true);
                Object[] array = new Object[] {item5};
                iLogger.c(item4, "UserInteractionIntegration enabled: %s", array);
                if (1 == 0) {
                    return;
                }
                boolean flag3 = this.k;
                if (!flag3) {
                    io.sentry.ILogger iLogger2 = item2.getLogger();
                    io.sentry.h2 item6 = io.sentry.h2.INFO;
                    Object[] array2 = new Object[0];
                    iLogger2.c(item6, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array2);
                    return;
                }
                android.app.Application application = this.e;
                application.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions4 = this.j;
                io.sentry.ILogger iLogger3 = ((io.sentry.q2) sentryAndroidOptions4).getLogger();
                Object[] array3 = new Object[0];
                iLogger3.c(item4, "UserInteractionIntegration installed.", array3);
                io.sentry.util.k.a("UserInteraction");
                return;
            }
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions5 = this.j;
            boolean flag4 = ((io.sentry.q2) sentryAndroidOptions5).isEnableUserInteractionTracing();
            if (!flag4) {
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions6 = this.j;
                io.sentry.ILogger iLogger4 = ((io.sentry.q2) sentryAndroidOptions6).getLogger();
                io.sentry.h2 item7 = io.sentry.h2.DEBUG;
                Boolean item8 = Boolean.valueOf(false);
                Object[] array4 = new Object[] {item8};
                iLogger4.c(item7, "UserInteractionIntegration enabled: %s", array4);
                if (0 == 0) {
                    return;
                }
                boolean flag5 = this.k;
                if (!flag5) {
                    io.sentry.ILogger iLogger5 = item2.getLogger();
                    io.sentry.h2 item9 = io.sentry.h2.INFO;
                    Object[] array5 = new Object[0];
                    iLogger5.c(item9, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array5);
                    return;
                }
                android.app.Application application2 = this.e;
                application2.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
                io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions7 = this.j;
                io.sentry.ILogger iLogger6 = ((io.sentry.q2) sentryAndroidOptions7).getLogger();
                Object[] array6 = new Object[0];
                iLogger6.c(item7, "UserInteractionIntegration installed.", array6);
                io.sentry.util.k.a("UserInteraction");
                return;
            }
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions8 = this.j;
            io.sentry.ILogger iLogger7 = ((io.sentry.q2) sentryAndroidOptions8).getLogger();
            io.sentry.h2 item10 = io.sentry.h2.DEBUG;
            Boolean item11 = Boolean.valueOf(true);
            Object[] array7 = new Object[] {item11};
            iLogger7.c(item10, "UserInteractionIntegration enabled: %s", array7);
            if (1 == 0) {
                return;
            }
            boolean flag6 = this.k;
            if (!flag6) {
                io.sentry.ILogger iLogger8 = item2.getLogger();
                io.sentry.h2 item12 = io.sentry.h2.INFO;
                Object[] array8 = new Object[0];
                iLogger8.c(item12, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array8);
                return;
            }
            android.app.Application application3 = this.e;
            application3.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions9 = this.j;
            io.sentry.ILogger iLogger9 = ((io.sentry.q2) sentryAndroidOptions9).getLogger();
            Object[] array9 = new Object[0];
            iLogger9.c(item10, "UserInteractionIntegration installed.", array9);
            io.sentry.util.k.a("UserInteraction");
            return;
        }
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions10 = (io.sentry.android.core.SentryAndroidOptions) item2;
        Object object3 = io.sentry.util.p.c((Object) sentryAndroidOptions10, "SentryAndroidOptions is required");
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions11 = (io.sentry.android.core.SentryAndroidOptions) object3;
        this.j = sentryAndroidOptions11;
        Object object4 = io.sentry.util.p.c((Object) item, "Hub is required");
        io.sentry.O item13 = (io.sentry.O) object4;
        this.i = item13;
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions12 = this.j;
        boolean flag7 = ((io.sentry.q2) sentryAndroidOptions12).isEnableUserInteractionBreadcrumbs();
        if (flag7) {
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions13 = this.j;
            io.sentry.ILogger iLogger10 = ((io.sentry.q2) sentryAndroidOptions13).getLogger();
            io.sentry.h2 item14 = io.sentry.h2.DEBUG;
            Boolean item15 = Boolean.valueOf(true);
            Object[] array10 = new Object[] {item15};
            iLogger10.c(item14, "UserInteractionIntegration enabled: %s", array10);
            if (1 == 0) {
                return;
            }
            boolean flag8 = this.k;
            if (!flag8) {
                io.sentry.ILogger iLogger11 = item2.getLogger();
                io.sentry.h2 item16 = io.sentry.h2.INFO;
                Object[] array11 = new Object[0];
                iLogger11.c(item16, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array11);
                return;
            }
            android.app.Application application4 = this.e;
            application4.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions14 = this.j;
            io.sentry.ILogger iLogger12 = ((io.sentry.q2) sentryAndroidOptions14).getLogger();
            Object[] array12 = new Object[0];
            iLogger12.c(item14, "UserInteractionIntegration installed.", array12);
            io.sentry.util.k.a("UserInteraction");
            return;
        }
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions15 = this.j;
        boolean flag9 = ((io.sentry.q2) sentryAndroidOptions15).isEnableUserInteractionTracing();
        if (!flag9) {
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions16 = this.j;
            io.sentry.ILogger iLogger13 = ((io.sentry.q2) sentryAndroidOptions16).getLogger();
            io.sentry.h2 item17 = io.sentry.h2.DEBUG;
            Boolean item18 = Boolean.valueOf(false);
            Object[] array13 = new Object[] {item18};
            iLogger13.c(item17, "UserInteractionIntegration enabled: %s", array13);
            if (0 == 0) {
                return;
            }
            boolean flag10 = this.k;
            if (!flag10) {
                io.sentry.ILogger iLogger14 = item2.getLogger();
                io.sentry.h2 item19 = io.sentry.h2.INFO;
                Object[] array14 = new Object[0];
                iLogger14.c(item19, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array14);
                return;
            }
            android.app.Application application5 = this.e;
            application5.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
            io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions17 = this.j;
            io.sentry.ILogger iLogger15 = ((io.sentry.q2) sentryAndroidOptions17).getLogger();
            Object[] array15 = new Object[0];
            iLogger15.c(item17, "UserInteractionIntegration installed.", array15);
            io.sentry.util.k.a("UserInteraction");
            return;
        }
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions18 = this.j;
        io.sentry.ILogger iLogger16 = ((io.sentry.q2) sentryAndroidOptions18).getLogger();
        io.sentry.h2 item20 = io.sentry.h2.DEBUG;
        Boolean item21 = Boolean.valueOf(true);
        Object[] array16 = new Object[] {item21};
        iLogger16.c(item20, "UserInteractionIntegration enabled: %s", array16);
        if (1 == 0) {
            return;
        }
        boolean flag11 = this.k;
        if (!flag11) {
            io.sentry.ILogger iLogger17 = item2.getLogger();
            io.sentry.h2 item22 = io.sentry.h2.INFO;
            Object[] array17 = new Object[0];
            iLogger17.c(item22, "androidx.core is not available, UserInteractionIntegration won\'t be installed", array17);
            return;
        }
        android.app.Application application6 = this.e;
        application6.registerActivityLifecycleCallbacks((android.app.Application.ActivityLifecycleCallbacks) this);
        io.sentry.android.core.SentryAndroidOptions sentryAndroidOptions19 = this.j;
        io.sentry.ILogger iLogger18 = ((io.sentry.q2) sentryAndroidOptions19).getLogger();
        Object[] array18 = new Object[0];
        iLogger18.c(item20, "UserInteractionIntegration installed.", array18);
        io.sentry.util.k.a("UserInteraction");
    }
}
