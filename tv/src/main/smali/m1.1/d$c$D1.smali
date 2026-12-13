.class public final Lm1/d$c$D1;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/d$c;->a(Ly2/e;Ly2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LJ/m;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LJ/m;",
        "a",
        "()LJ/m;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ly2/g;

.field public final synthetic i:Ly2/e;


# direct methods
.method public constructor <init>(Ly2/g;Ly2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$D1;->e:Ly2/g;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$D1;->i:Ly2/e;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LJ/m;
    .locals 8

    .line 1
    new-instance v6, LJ/m;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/d$c$D1;->e:Ly2/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Ly2/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, Lm1/d$c$D1;->i:Ly2/e;

    .line 10
    .line 11
    const-class v2, Lt3/a;

    .line 12
    .line 13
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v2, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, Lt3/a;

    .line 24
    .line 25
    iget-object v0, p0, Lm1/d$c$D1;->i:Ly2/e;

    .line 26
    .line 27
    const-class v4, Lu3/b;

    .line 28
    .line 29
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v4, v0

    .line 38
    check-cast v4, Lu3/b;

    .line 39
    .line 40
    iget-object v0, p0, Lm1/d$c$D1;->i:Ly2/e;

    .line 41
    .line 42
    const-class v5, La3/c;

    .line 43
    .line 44
    invoke-static {v5}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v5, v0

    .line 53
    check-cast v5, La3/c;

    .line 54
    .line 55
    iget-object v0, p0, Lm1/d$c$D1;->i:Ly2/e;

    .line 56
    .line 57
    const-class v7, Lp2/M;

    .line 58
    .line 59
    invoke-static {v7}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-virtual {v0, v7, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v7, v0

    .line 68
    check-cast v7, Lp2/M;

    .line 69
    .line 70
    move-object v0, v6

    .line 71
    move-object v3, v4

    .line 72
    move-object v4, v5

    .line 73
    move-object v5, v7

    .line 74
    invoke-direct/range {v0 .. v5}, LJ/m;-><init>(Landroid/content/Context;Lt3/a;Lu3/b;La3/c;Lp2/M;)V

    .line 75
    .line 76
    .line 77
    return-object v6
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$D1;->a()LJ/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
