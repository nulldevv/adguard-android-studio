.class public final synthetic Lio/sentry/android/core/performance/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/performance/e;

.field public final synthetic i:Landroid/app/Application;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/performance/e;Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/performance/d;->e:Lio/sentry/android/core/performance/e;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/performance/d;->i:Landroid/app/Application;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/performance/d;->e:Lio/sentry/android/core/performance/e;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/performance/d;->i:Landroid/app/Application;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/android/core/performance/e;->b(Lio/sentry/android/core/performance/e;Landroid/app/Application;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
