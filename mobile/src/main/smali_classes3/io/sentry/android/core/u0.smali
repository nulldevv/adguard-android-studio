.class public final Lio/sentry/android/core/u0;
.super Ljava/lang/Object;
.source "SentryAndroidDateProvider.java"

# interfaces
.implements Lio/sentry/A1;


# instance fields
.field public a:Lio/sentry/A1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lio/sentry/l2;

    .line 5
    .line 6
    invoke-direct {v0}, Lio/sentry/l2;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lio/sentry/android/core/u0;->a:Lio/sentry/A1;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public now()Lio/sentry/z1;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/u0;->a:Lio/sentry/A1;

    .line 2
    .line 3
    invoke-interface {v0}, Lio/sentry/A1;->now()Lio/sentry/z1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
