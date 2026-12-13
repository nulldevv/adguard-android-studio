.class public final synthetic Lio/sentry/android/core/F;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/AnrIntegration;

.field public final synthetic i:Lio/sentry/O;

.field public final synthetic j:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/F;->e:Lio/sentry/android/core/AnrIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/F;->i:Lio/sentry/O;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/F;->j:Lio/sentry/android/core/SentryAndroidOptions;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/F;->e:Lio/sentry/android/core/AnrIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/F;->i:Lio/sentry/O;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/android/core/F;->j:Lio/sentry/android/core/SentryAndroidOptions;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lio/sentry/android/core/AnrIntegration;->i(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
