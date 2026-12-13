.class public final Lio/sentry/C0;
.super Ljava/lang/Object;
.source "NoOpReplayController.java"

# interfaces
.implements Lio/sentry/Z0;


# static fields
.field public static final e:Lio/sentry/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/C0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/C0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/C0;->e:Lio/sentry/C0;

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

.method public static b()Lio/sentry/C0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/C0;->e:Lio/sentry/C0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public J()Lio/sentry/Y0;
    .locals 1

    .line 1
    invoke-static {}, Lio/sentry/B0;->b()Lio/sentry/B0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    return-void
.end method

.method public start()V
    .locals 0

    .line 1
    return-void
.end method

.method public stop()V
    .locals 0

    .line 1
    return-void
.end method
