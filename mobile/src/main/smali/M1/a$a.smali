.class public final LM1/a$a;
.super Ljava/lang/Object;
.source "Filter_N97_b4ffe63840.kt"

# interfaces
.implements LX3/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LX3/a<",
        "LM1/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LM1/a$a;",
        "LX3/a;",
        "LM1/a;",
        "<init>",
        "()V",
        "Lc4/a;",
        "view",
        "b",
        "(Lc4/a;)LM1/a;",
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
    invoke-direct {p0}, LM1/a$a;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lc4/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM1/a$a;->b(Lc4/a;)LM1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(Lc4/a;)LM1/a;
    .locals 11

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    new-instance v0, LM1/a;

    .line 8
    .line 9
    const-string v1, "id"

    .line 10
    .line 11
    invoke-interface {p1, v1}, Lc4/a;->b(Ljava/lang/String;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    move v3, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v3, v2

    .line 25
    :goto_0
    const-string v1, "title"

    .line 26
    .line 27
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v1, "description"

    .line 32
    .line 33
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const-string v1, "downloadUrl"

    .line 38
    .line 39
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v6, ""

    .line 44
    .line 45
    if-nez v1, :cond_1

    .line 46
    .line 47
    move-object v7, v6

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v7, v1

    .line 50
    :goto_1
    const-string v1, "isEnabled"

    .line 51
    .line 52
    invoke-interface {p1, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    move v8, v1

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move v8, v2

    .line 65
    :goto_2
    const-string v1, "isTrusted"

    .line 66
    .line 67
    invoke-interface {p1, v1}, Lc4/a;->g(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    move v9, v1

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    move v9, v2

    .line 80
    :goto_3
    const-string v1, "lastDownloadTime"

    .line 81
    .line 82
    invoke-interface {p1, v1}, Lc4/a;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 83
    .line 84
    .line 85
    move-result-object v10

    .line 86
    const-string v1, "filterBody"

    .line 87
    .line 88
    invoke-interface {p1, v1}, Lc4/a;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-nez p1, :cond_4

    .line 93
    .line 94
    move-object p1, v6

    .line 95
    :cond_4
    move-object v1, v0

    .line 96
    move v2, v3

    .line 97
    move-object v3, v4

    .line 98
    move-object v4, v5

    .line 99
    move-object v5, v7

    .line 100
    move v6, v8

    .line 101
    move v7, v9

    .line 102
    move-object v8, v10

    .line 103
    move-object v9, p1

    .line 104
    invoke-direct/range {v1 .. v9}, LM1/a;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Long;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    return-object v0
.end method
