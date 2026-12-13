.class public final Lm1/d$c$z;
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
        "Li0/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Li0/c;",
        "a",
        "()Li0/c;"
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
    iput-object p1, p0, Lm1/d$c$z;->e:Ly2/g;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$z;->i:Ly2/e;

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
.method public final a()Li0/c;
    .locals 9

    .line 1
    new-instance v7, Li0/d;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/d$c$z;->e:Ly2/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Ly2/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, Lm1/d$c$z;->i:Ly2/e;

    .line 10
    .line 11
    const-class v2, Lp2/e;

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
    check-cast v2, Lp2/e;

    .line 24
    .line 25
    iget-object v0, p0, Lm1/d$c$z;->i:Ly2/e;

    .line 26
    .line 27
    const-class v4, Lt1/D;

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
    check-cast v4, Lt1/D;

    .line 39
    .line 40
    new-instance v5, Lm1/d$c$z$a;

    .line 41
    .line 42
    iget-object v0, p0, Lm1/d$c$z;->i:Ly2/e;

    .line 43
    .line 44
    invoke-direct {v5, v0}, Lm1/d$c$z$a;-><init>(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lm1/d$c$z;->i:Ly2/e;

    .line 48
    .line 49
    const-class v6, Li0/f;

    .line 50
    .line 51
    invoke-static {v6}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v0, v6, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    move-object v6, v0

    .line 60
    check-cast v6, Li0/f;

    .line 61
    .line 62
    iget-object v0, p0, Lm1/d$c$z;->i:Ly2/e;

    .line 63
    .line 64
    const-class v8, Lp2/M;

    .line 65
    .line 66
    invoke-static {v8}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 67
    .line 68
    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v0, v8, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    move-object v8, v0

    .line 75
    check-cast v8, Lp2/M;

    .line 76
    .line 77
    move-object v0, v7

    .line 78
    move-object v3, v4

    .line 79
    move-object v4, v5

    .line 80
    move-object v5, v6

    .line 81
    move-object v6, v8

    .line 82
    invoke-direct/range {v0 .. v6}, Li0/d;-><init>(Landroid/content/Context;Lp2/e;Lt1/D;LB6/a;Li0/f;Lp2/M;)V

    .line 83
    .line 84
    .line 85
    return-object v7
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$z;->a()Li0/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
