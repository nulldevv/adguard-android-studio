.class public final Lv1/d$c$d2;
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
        "Lu/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lu/a;",
        "a",
        "()Lu/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;

.field public final synthetic i:Lv3/g;


# direct methods
.method public constructor <init>(Lv3/e;Lv3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$d2;->i:Lv3/g;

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
.method public final a()Lu/a;
    .locals 10

    .line 1
    new-instance v8, Lu/a;

    .line 2
    .line 3
    new-instance v1, Lu/b;

    .line 4
    .line 5
    iget-object v0, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 6
    .line 7
    const-class v2, LE1/e;

    .line 8
    .line 9
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {v0, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, LE1/e;

    .line 19
    .line 20
    iget-object v2, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 21
    .line 22
    const-class v4, La1/a;

    .line 23
    .line 24
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v2, v4, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, La1/a;

    .line 33
    .line 34
    iget-object v4, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 35
    .line 36
    const-class v5, LD1/a;

    .line 37
    .line 38
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    invoke-virtual {v4, v6, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    check-cast v4, LD1/a;

    .line 47
    .line 48
    iget-object v6, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 49
    .line 50
    const-class v7, Lp4/a;

    .line 51
    .line 52
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-virtual {v6, v7, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    check-cast v6, Lp4/a;

    .line 61
    .line 62
    invoke-direct {v1, v0, v2, v4, v6}, Lu/b;-><init>(LE1/e;La1/a;LD1/a;Lp4/a;)V

    .line 63
    .line 64
    .line 65
    new-instance v2, Lu/f;

    .line 66
    .line 67
    iget-object v0, p0, Lv1/d$c$d2;->i:Lv3/g;

    .line 68
    .line 69
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-direct {v2, v0}, Lu/f;-><init>(Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lv1/d$c$d2;->i:Lv3/g;

    .line 77
    .line 78
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    iget-object v0, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 83
    .line 84
    const-class v6, Lm3/e;

    .line 85
    .line 86
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v0, v6, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    move-object v6, v0

    .line 95
    check-cast v6, Lm3/e;

    .line 96
    .line 97
    iget-object v0, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 98
    .line 99
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v0, v5, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    move-object v5, v0

    .line 108
    check-cast v5, LD1/a;

    .line 109
    .line 110
    iget-object v0, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 111
    .line 112
    const-class v7, Lx5/c;

    .line 113
    .line 114
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {v0, v7, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    move-object v7, v0

    .line 123
    check-cast v7, Lx5/c;

    .line 124
    .line 125
    iget-object v0, p0, Lv1/d$c$d2;->e:Lv3/e;

    .line 126
    .line 127
    const-class v9, Lm3/N;

    .line 128
    .line 129
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    invoke-virtual {v0, v9, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    move-object v9, v0

    .line 138
    check-cast v9, Lm3/N;

    .line 139
    .line 140
    move-object v0, v8

    .line 141
    move-object v3, v4

    .line 142
    move-object v4, v6

    .line 143
    move-object v6, v7

    .line 144
    move-object v7, v9

    .line 145
    invoke-direct/range {v0 .. v7}, Lu/a;-><init>(Lt3/c;Lt3/e;Landroid/content/Context;Lm3/e;LD1/a;Lx5/c;Lm3/N;)V

    .line 146
    .line 147
    .line 148
    return-object v8
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$d2;->a()Lu/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
