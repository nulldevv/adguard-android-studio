.class public final Lm1/d$c$g2;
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
        "Lk3/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lk3/a;",
        "a",
        "()Lk3/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lk3/c;

.field public final synthetic i:Ly2/e;


# direct methods
.method public constructor <init>(Lk3/c;Ly2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$g2;->e:Lk3/c;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$g2;->i:Ly2/e;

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
.method public final a()Lk3/a;
    .locals 8

    .line 1
    new-instance v0, Lk3/b;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/d$c$g2;->e:Lk3/c;

    .line 4
    .line 5
    iget-object v2, p0, Lm1/d$c$g2;->i:Ly2/e;

    .line 6
    .line 7
    const-class v3, Lo3/a;

    .line 8
    .line 9
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-virtual {v2, v3, v4}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lo3/a;

    .line 19
    .line 20
    iget-object v3, p0, Lm1/d$c$g2;->i:Ly2/e;

    .line 21
    .line 22
    const-class v5, Lh3/f;

    .line 23
    .line 24
    invoke-static {v5}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v3, v5, v4}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lh3/f;

    .line 33
    .line 34
    iget-object v5, p0, Lm1/d$c$g2;->i:Ly2/e;

    .line 35
    .line 36
    const-class v6, Lp2/M;

    .line 37
    .line 38
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {v5, v7, v4}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Lp2/M;

    .line 47
    .line 48
    invoke-direct {v0, v1, v2, v3, v5}, Lk3/b;-><init>(Lk3/c;Lo3/a;Lh3/f;Lp2/M;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lm1/d$c$g2;->i:Ly2/e;

    .line 52
    .line 53
    const-class v2, Lo1/d;

    .line 54
    .line 55
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v2, v4}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lo1/d;

    .line 64
    .line 65
    new-instance v2, Lq1/f;

    .line 66
    .line 67
    invoke-virtual {v1}, Lo1/d;->e()Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v1}, Lo1/d;->f()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v5, p0, Lm1/d$c$g2;->i:Ly2/e;

    .line 76
    .line 77
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v5, v6, v4}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lp2/M;

    .line 86
    .line 87
    invoke-direct {v2, v0, v3, v1, v4}, Lq1/f;-><init>(Lk3/a;Ljava/util/Map;Ljava/util/Set;Lp2/M;)V

    .line 88
    .line 89
    .line 90
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$g2;->a()Lk3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
