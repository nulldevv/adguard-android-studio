.class public final Lt1/b$a;
.super Ljava/lang/Object;
.source "CompaniesJson.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "Lt1/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lt1/b$a;",
        "LX3/a;",
        "Lt1/b;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)Lt1/b;",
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
    invoke-direct {p0}, Lt1/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lt1/b$a;->b(Lc4/a;)Lt1/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)Lt1/b;
    .locals 5

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "timeUpdated"

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-string v0, ""

    .line 16
    .line 17
    :cond_0
    sget-object v1, Lb4/d;->j:Lb4/d$a;

    .line 18
    .line 19
    invoke-virtual {v1}, Lb4/d$a;->d()LX3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "categories"

    .line 24
    .line 25
    invoke-interface {p1, v3, v2}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/util/Map;

    .line 30
    .line 31
    new-instance v3, Lb4/b;

    .line 32
    .line 33
    sget-object v4, Lt1/b$a$a;->e:Lt1/b$a$a;

    .line 34
    .line 35
    invoke-direct {v3, v4}, Lb4/b;-><init>(Lt7/a;)V

    .line 36
    .line 37
    .line 38
    const-string/jumbo v4, "trackers"

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v4, v3}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Ljava/util/Map;

    .line 46
    .line 47
    const-string/jumbo v4, "trackerDomains"

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Lb4/d$a;->d()LX3/a;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {p1, v4, v1}, Lc4/a;->q(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, Ljava/util/Map;

    .line 59
    .line 60
    new-instance v1, Lt1/b;

    .line 61
    .line 62
    invoke-direct {v1, v0, v2, v3, p1}, Lt1/b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    .line 63
    .line 64
    .line 65
    return-object v1
.end method
