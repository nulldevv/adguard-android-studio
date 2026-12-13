.class public final synthetic Lio/sentry/android/core/Y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/Z;

.field public final synthetic i:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/Z;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/Y;->e:Lio/sentry/android/core/Z;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/Y;->i:Lio/sentry/android/core/SentryAndroidOptions;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/Y;->e:Lio/sentry/android/core/Z;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/Y;->i:Lio/sentry/android/core/SentryAndroidOptions;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/android/core/Z;->a(Lio/sentry/android/core/Z;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/a0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
