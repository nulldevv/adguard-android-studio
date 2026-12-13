.class public final synthetic Lio/sentry/android/core/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/e1$c;


# instance fields
.field public final synthetic a:Lio/sentry/b0;

.field public final synthetic b:Lio/sentry/V;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/b0;Lio/sentry/V;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/n;->a:Lio/sentry/b0;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/n;->b:Lio/sentry/V;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/b0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/n;->a:Lio/sentry/b0;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/n;->b:Lio/sentry/V;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->S(Lio/sentry/b0;Lio/sentry/V;Lio/sentry/b0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
