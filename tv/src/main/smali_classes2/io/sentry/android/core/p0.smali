.class public final synthetic Lio/sentry/android/core/p0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

.field public final synthetic i:Lio/sentry/android/core/SentryAndroidOptions;

.field public final synthetic j:Lio/sentry/O;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/SendCachedEnvelopeIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/O;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/p0;->e:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/p0;->i:Lio/sentry/android/core/SentryAndroidOptions;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/p0;->j:Lio/sentry/O;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/p0;->e:Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/p0;->i:Lio/sentry/android/core/SentryAndroidOptions;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/android/core/p0;->j:Lio/sentry/O;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lio/sentry/android/core/SendCachedEnvelopeIntegration;->f(Lio/sentry/android/core/SendCachedEnvelopeIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/O;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
