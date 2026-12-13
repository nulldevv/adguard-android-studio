.class public final synthetic Lio/sentry/android/core/M;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

.field public final synthetic i:J


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/M;->e:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    .line 5
    .line 6
    iput-wide p2, p0, Lio/sentry/android/core/M;->i:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/M;->e:Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    .line 2
    .line 3
    iget-wide v1, p0, Lio/sentry/android/core/M;->i:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->n(Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
