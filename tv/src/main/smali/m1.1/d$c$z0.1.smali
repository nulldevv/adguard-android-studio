.class public final Lm1/d$c$z0;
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
        "LH0/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LH0/e;",
        "a",
        "()LH0/e;"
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

.field public final synthetic i:Ly2/g;


# direct methods
.method public constructor <init>(Ly2/e;Ly2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$z0;->i:Ly2/g;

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
.method public final a()LH0/e;
    .locals 10

    .line 1
    new-instance v8, LH0/f;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 4
    .line 5
    const-class v1, Ls1/h;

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
    check-cast v1, Ls1/h;

    .line 18
    .line 19
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 20
    .line 21
    const-class v3, LU0/a;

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
    check-cast v3, LU0/a;

    .line 33
    .line 34
    iget-object v0, p0, Lm1/d$c$z0;->i:Ly2/g;

    .line 35
    .line 36
    invoke-virtual {v0}, Ly2/g;->a()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 41
    .line 42
    const-class v5, LB4/f;

    .line 43
    .line 44
    invoke-static {v5}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v5, v0

    .line 53
    check-cast v5, LB4/f;

    .line 54
    .line 55
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 56
    .line 57
    const-class v6, LH0/a;

    .line 58
    .line 59
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v0, v6, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v6, v0

    .line 68
    check-cast v6, LH0/a;

    .line 69
    .line 70
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 71
    .line 72
    const-class v7, LT2/a;

    .line 73
    .line 74
    invoke-static {v7}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v0, v7, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    move-object v7, v0

    .line 83
    check-cast v7, LT2/a;

    .line 84
    .line 85
    iget-object v0, p0, Lm1/d$c$z0;->e:Ly2/e;

    .line 86
    .line 87
    const-class v9, La3/c;

    .line 88
    .line 89
    invoke-static {v9}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    invoke-virtual {v0, v9, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    move-object v9, v0

    .line 98
    check-cast v9, La3/c;

    .line 99
    .line 100
    move-object v0, v8

    .line 101
    move-object v2, v3

    .line 102
    move-object v3, v4

    .line 103
    move-object v4, v5

    .line 104
    move-object v5, v6

    .line 105
    move-object v6, v7

    .line 106
    move-object v7, v9

    .line 107
    invoke-direct/range {v0 .. v7}, LH0/f;-><init>(Ls1/h;LU0/a;Landroid/content/Context;LB4/f;LH0/a;LT2/a;La3/c;)V

    .line 108
    .line 109
    .line 110
    return-object v8
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$z0;->a()LH0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
