.class public final synthetic Lio/sentry/android/core/G;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/android/core/c$a;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/AnrIntegration;

.field public final synthetic b:Lio/sentry/O;

.field public final synthetic c:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/G;->a:Lio/sentry/android/core/AnrIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/G;->b:Lio/sentry/O;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/G;->c:Lio/sentry/android/core/SentryAndroidOptions;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/android/core/ApplicationNotResponding;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/G;->a:Lio/sentry/android/core/AnrIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/G;->b:Lio/sentry/O;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/android/core/G;->c:Lio/sentry/android/core/SentryAndroidOptions;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lio/sentry/android/core/AnrIntegration;->f(Lio/sentry/android/core/AnrIntegration;Lio/sentry/O;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/ApplicationNotResponding;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
