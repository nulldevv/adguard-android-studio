.class public final LH3/a$e$a;
.super Ljava/lang/Object;
.source "DnsProvidersParser.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH3/a$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LH3/a$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LH3/a$e$a;",
        "LX3/a;",
        "LH3/a$e;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LH3/a$e;",
        "dns_servers_release"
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
    invoke-direct {p0}, LH3/a$e$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LH3/a$e$a;->b(Lc4/a;)LH3/a$e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LH3/a$e;
    .locals 8

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LH3/a$e;

    .line 7
    .line 8
    const-string v1, "providerId"

    .line 9
    .line 10
    invoke-interface {p1, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :goto_0
    move v2, v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    goto :goto_0

    .line 24
    :goto_1
    const-string v1, "name"

    .line 25
    .line 26
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-string v3, ""

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    move-object v4, v3

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    move-object v4, v1

    .line 37
    :goto_2
    const-string v1, "description"

    .line 38
    .line 39
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    move-object v5, v3

    .line 46
    goto :goto_3

    .line 47
    :cond_2
    move-object v5, v1

    .line 48
    :goto_3
    const-string v1, "logo"

    .line 49
    .line 50
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    const-string v1, "homepage"

    .line 55
    .line 56
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    const-string v1, "servers"

    .line 61
    .line 62
    sget-object v3, LH3/a$g;->g:LH3/a$g$a;

    .line 63
    .line 64
    invoke-interface {p1, v1, v3}, Lc4/a;->f(Ljava/lang/String;LX3/a;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-nez p1, :cond_3

    .line 69
    .line 70
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    :cond_3
    move-object v1, v0

    .line 75
    move-object v3, v4

    .line 76
    move-object v4, v5

    .line 77
    move-object v5, v6

    .line 78
    move-object v6, v7

    .line 79
    move-object v7, p1

    .line 80
    invoke-direct/range {v1 .. v7}, LH3/a$e;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method
