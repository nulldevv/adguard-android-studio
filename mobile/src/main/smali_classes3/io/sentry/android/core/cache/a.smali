.class public final synthetic Lio/sentry/android/core/cache/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/util/j$a;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/cache/b;

.field public final synthetic b:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/cache/b;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/cache/a;->a:Lio/sentry/android/core/cache/b;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/cache/a;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/cache/a;->a:Lio/sentry/android/core/cache/b;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/cache/a;->b:Lio/sentry/android/core/SentryAndroidOptions;

    .line 4
    .line 5
    check-cast p1, Lio/sentry/android/core/AnrV2Integration$b;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Lio/sentry/android/core/cache/b;->K(Lio/sentry/android/core/cache/b;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/AnrV2Integration$b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
