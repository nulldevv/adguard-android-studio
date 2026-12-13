.class public final LA/e$a;
.super Ljava/lang/Object;
.source "EventUserAgent.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LA/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LA/e$a;",
        "LX3/a;",
        "LA/e;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LA/e;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LA/e$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA/e$a;->b(Lc4/a;)LA/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LA/e;
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "device"

    .line 8
    .line 9
    sget-object v1, LA/f;->j:LA/f$a;

    .line 10
    .line 11
    invoke-interface {p1, v0, v1}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LA/f;

    .line 16
    .line 17
    const-string v1, "os"

    .line 18
    .line 19
    sget-object v2, LA/g;->k:LA/g$a;

    .line 20
    .line 21
    invoke-interface {p1, v1, v2}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, LA/g;

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    new-instance p1, LA/g;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    const-string v2, ""

    .line 33
    .line 34
    invoke-direct {p1, v2, v1, v2}, LA/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance v1, LA/e;

    .line 38
    .line 39
    invoke-direct {v1, v0, p1}, LA/e;-><init>(LA/f;LA/g;)V

    .line 40
    .line 41
    .line 42
    return-object v1
.end method
