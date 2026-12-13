.class public Lio/sentry/util/u$b;
.super Ljava/lang/ThreadLocal;
.source "SentryRandom.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/util/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ThreadLocal<",
        "Lio/sentry/util/s;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/ThreadLocal;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lio/sentry/util/u$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lio/sentry/util/u$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lio/sentry/util/s;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/util/s;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/util/s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic initialValue()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lio/sentry/util/u$b;->a()Lio/sentry/util/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
