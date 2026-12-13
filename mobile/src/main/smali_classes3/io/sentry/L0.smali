.class public final Lio/sentry/L0;
.super Ljava/lang/Object;
.source "NoOpTransportFactory.java"

# interfaces
.implements Lio/sentry/d0;


# static fields
.field public static final a:Lio/sentry/L0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/L0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/L0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/L0;->a:Lio/sentry/L0;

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

.method public static b()Lio/sentry/L0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/L0;->a:Lio/sentry/L0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Lio/sentry/q2;Lio/sentry/b1;)Lio/sentry/transport/q;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/transport/t;->f()Lio/sentry/transport/t;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
