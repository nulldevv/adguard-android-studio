.class public final synthetic Lio/sentry/android/core/internal/util/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/Window$OnFrameMetricsAvailableListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/internal/util/t;

.field public final synthetic b:Lio/sentry/android/core/T;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/t;Lio/sentry/android/core/T;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/internal/util/s;->a:Lio/sentry/android/core/internal/util/t;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/internal/util/s;->b:Lio/sentry/android/core/T;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onFrameMetricsAvailable(Landroid/view/Window;Landroid/view/FrameMetrics;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/util/s;->a:Lio/sentry/android/core/internal/util/t;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/internal/util/s;->b:Lio/sentry/android/core/T;

    .line 4
    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Lio/sentry/android/core/internal/util/t;->c(Lio/sentry/android/core/internal/util/t;Lio/sentry/android/core/T;Landroid/view/Window;Landroid/view/FrameMetrics;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
