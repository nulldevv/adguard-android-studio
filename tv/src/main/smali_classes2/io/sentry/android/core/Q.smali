.class public final synthetic Lio/sentry/android/core/Q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/AppLifecycleIntegration;

.field public final synthetic i:Lio/sentry/O;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AppLifecycleIntegration;Lio/sentry/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/Q;->e:Lio/sentry/android/core/AppLifecycleIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/Q;->i:Lio/sentry/O;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/Q;->e:Lio/sentry/android/core/AppLifecycleIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/Q;->i:Lio/sentry/O;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/android/core/AppLifecycleIntegration;->f(Lio/sentry/android/core/AppLifecycleIntegration;Lio/sentry/O;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
