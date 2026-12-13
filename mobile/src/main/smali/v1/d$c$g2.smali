.class public final Lv1/d$c$g2;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lh4/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lh4/a;",
        "a",
        "()Lh4/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lh4/c;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(Lh4/c;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$g2;->e:Lh4/c;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$g2;->i:Lv3/e;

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
.method public final a()Lh4/a;
    .locals 8

    .line 1
    new-instance v0, Lh4/b;

    .line 2
    .line 3
    iget-object v1, p0, Lv1/d$c$g2;->e:Lh4/c;

    .line 4
    .line 5
    iget-object v2, p0, Lv1/d$c$g2;->i:Lv3/e;

    .line 6
    .line 7
    const-class v3, Ll4/c;

    .line 8
    .line 9
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-virtual {v2, v3, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Ll4/c;

    .line 19
    .line 20
    iget-object v3, p0, Lv1/d$c$g2;->i:Lv3/e;

    .line 21
    .line 22
    const-class v5, Le4/f;

    .line 23
    .line 24
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v3, v5, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Le4/f;

    .line 33
    .line 34
    iget-object v5, p0, Lv1/d$c$g2;->i:Lv3/e;

    .line 35
    .line 36
    const-class v6, Lm3/N;

    .line 37
    .line 38
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    invoke-virtual {v5, v7, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Lm3/N;

    .line 47
    .line 48
    invoke-direct {v0, v1, v2, v3, v5}, Lh4/b;-><init>(Lh4/c;Ll4/c;Le4/f;Lm3/N;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, p0, Lv1/d$c$g2;->i:Lv3/e;

    .line 52
    .line 53
    const-class v2, Lz1/d;

    .line 54
    .line 55
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v1, v2, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Lz1/d;

    .line 64
    .line 65
    new-instance v2, LB1/f;

    .line 66
    .line 67
    invoke-virtual {v1}, Lz1/d;->f()Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v1}, Lz1/d;->g()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iget-object v5, p0, Lv1/d$c$g2;->i:Lv3/e;

    .line 76
    .line 77
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v5, v6, v4}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lm3/N;

    .line 86
    .line 87
    invoke-direct {v2, v0, v3, v1, v4}, LB1/f;-><init>(Lh4/a;Ljava/util/Map;Ljava/util/Set;Lm3/N;)V

    .line 88
    .line 89
    .line 90
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$g2;->a()Lh4/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
