.class public final Lv1/e$a$Y0;
.super Lkotlin/jvm/internal/r;
.source "PlatformRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/e$a;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LI2/D;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LI2/D;",
        "a",
        "()LI2/D;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/g;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/g;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$Y0;->e:Lv3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/e$a$Y0;->i:Lv3/e;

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
.method public final a()LI2/D;
    .locals 11

    .line 1
    new-instance v9, LI2/D;

    .line 2
    .line 3
    iget-object v0, p0, Lv1/e$a$Y0;->e:Lv3/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 10
    .line 11
    const-class v2, LH/x;

    .line 12
    .line 13
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, LH/x;

    .line 24
    .line 25
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 26
    .line 27
    const-class v4, Lh/d;

    .line 28
    .line 29
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v4, v0

    .line 38
    check-cast v4, Lh/d;

    .line 39
    .line 40
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 41
    .line 42
    const-class v5, Lcom/adguard/android/management/filtering/a;

    .line 43
    .line 44
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v5, v0

    .line 53
    check-cast v5, Lcom/adguard/android/management/filtering/a;

    .line 54
    .line 55
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 56
    .line 57
    const-class v6, LQ0/a;

    .line 58
    .line 59
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-virtual {v0, v6, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    move-object v6, v0

    .line 68
    check-cast v6, LQ0/a;

    .line 69
    .line 70
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 71
    .line 72
    const-class v7, LD1/h;

    .line 73
    .line 74
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v0, v7, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    move-object v7, v0

    .line 83
    check-cast v7, LD1/h;

    .line 84
    .line 85
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 86
    .line 87
    const-class v8, LJ3/t;

    .line 88
    .line 89
    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    invoke-virtual {v0, v8, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    move-object v8, v0

    .line 98
    check-cast v8, LJ3/t;

    .line 99
    .line 100
    iget-object v0, p0, Lv1/e$a$Y0;->i:Lv3/e;

    .line 101
    .line 102
    const-class v10, Lm3/N;

    .line 103
    .line 104
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    invoke-virtual {v0, v10, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    move-object v10, v0

    .line 113
    check-cast v10, Lm3/N;

    .line 114
    .line 115
    move-object v0, v9

    .line 116
    move-object v3, v4

    .line 117
    move-object v4, v5

    .line 118
    move-object v5, v6

    .line 119
    move-object v6, v7

    .line 120
    move-object v7, v8

    .line 121
    move-object v8, v10

    .line 122
    invoke-direct/range {v0 .. v8}, LI2/D;-><init>(Landroid/content/Context;LH/x;Lh/d;Lcom/adguard/android/management/filtering/a;LQ0/a;LD1/h;LJ3/t;Lm3/N;)V

    .line 123
    .line 124
    .line 125
    return-object v9
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$Y0;->a()LI2/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
