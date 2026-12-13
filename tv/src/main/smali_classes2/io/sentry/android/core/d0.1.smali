.class public final synthetic Lio/sentry/android/core/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/EnvelopeFileObserverIntegration;

.field public final synthetic i:Lio/sentry/O;

.field public final synthetic j:Lio/sentry/q2;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/EnvelopeFileObserverIntegration;Lio/sentry/O;Lio/sentry/q2;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/d0;->e:Lio/sentry/android/core/EnvelopeFileObserverIntegration;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/d0;->i:Lio/sentry/O;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/android/core/d0;->j:Lio/sentry/q2;

    .line 9
    .line 10
    iput-object p4, p0, Lio/sentry/android/core/d0;->k:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/d0;->e:Lio/sentry/android/core/EnvelopeFileObserverIntegration;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/d0;->i:Lio/sentry/O;

    .line 4
    .line 5
    iget-object v2, p0, Lio/sentry/android/core/d0;->j:Lio/sentry/q2;

    .line 6
    .line 7
    iget-object v3, p0, Lio/sentry/android/core/d0;->k:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lio/sentry/android/core/EnvelopeFileObserverIntegration;->f(Lio/sentry/android/core/EnvelopeFileObserverIntegration;Lio/sentry/O;Lio/sentry/q2;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
