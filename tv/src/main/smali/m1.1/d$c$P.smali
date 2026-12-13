.class public final Lm1/d$c$P;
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
        "Lz2/f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lz2/f;",
        "a",
        "()Lz2/f;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ly2/e;


# direct methods
.method public constructor <init>(Ly2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lz2/f;
    .locals 9

    .line 1
    new-instance v7, LJ0/a;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 4
    .line 5
    const-class v1, Lz2/l;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lz2/l;

    .line 18
    .line 19
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 20
    .line 21
    const-class v3, LN0/g;

    .line 22
    .line 23
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, LN0/g;

    .line 33
    .line 34
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 35
    .line 36
    const-class v4, LS0/a;

    .line 37
    .line 38
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v0, v4, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    move-object v4, v0

    .line 47
    check-cast v4, LS0/a;

    .line 48
    .line 49
    new-instance v5, LB0/d;

    .line 50
    .line 51
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 52
    .line 53
    const-class v6, LB0/c;

    .line 54
    .line 55
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v0, v6, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, LB0/c;

    .line 64
    .line 65
    invoke-direct {v5, v0}, LB0/d;-><init>(LB0/c;)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 69
    .line 70
    const-class v6, Lp2/e;

    .line 71
    .line 72
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    invoke-virtual {v0, v6, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    move-object v6, v0

    .line 81
    check-cast v6, Lp2/e;

    .line 82
    .line 83
    iget-object v0, p0, Lm1/d$c$P;->e:Ly2/e;

    .line 84
    .line 85
    const-class v8, Lp2/M;

    .line 86
    .line 87
    invoke-static {v8}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    invoke-virtual {v0, v8, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    move-object v8, v0

    .line 96
    check-cast v8, Lp2/M;

    .line 97
    .line 98
    move-object v0, v7

    .line 99
    move-object v2, v3

    .line 100
    move-object v3, v4

    .line 101
    move-object v4, v5

    .line 102
    move-object v5, v6

    .line 103
    move-object v6, v8

    .line 104
    invoke-direct/range {v0 .. v6}, LJ0/a;-><init>(Lz2/l;LN0/g;LS0/a;Lz2/i;Lp2/e;Lp2/M;)V

    .line 105
    .line 106
    .line 107
    return-object v7
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$P;->a()Lz2/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
