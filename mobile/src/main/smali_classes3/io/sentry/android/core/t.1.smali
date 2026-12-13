.class public final Lio/sentry/android/core/t;
.super Ljava/lang/Object;
.source "AndroidDateUtils.java"


# static fields
.field public static final a:Lio/sentry/A1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/android/core/u0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/android/core/u0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/android/core/t;->a:Lio/sentry/A1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()Lio/sentry/z1;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/android/core/t;->a:Lio/sentry/A1;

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
