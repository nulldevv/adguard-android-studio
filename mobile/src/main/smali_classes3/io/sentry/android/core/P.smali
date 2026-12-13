.class public final synthetic Lio/sentry/android/core/P;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/AppLifecycleIntegration;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AppLifecycleIntegration;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/P;->e:Lio/sentry/android/core/AppLifecycleIntegration;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/P;->e:Lio/sentry/android/core/AppLifecycleIntegration;

    .line 2
    .line 3
    invoke-static {v0}, Lio/sentry/android/core/AppLifecycleIntegration;->i(Lio/sentry/android/core/AppLifecycleIntegration;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
