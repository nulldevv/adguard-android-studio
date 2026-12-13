.class public final Lv1/d$c$p;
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
        "Lcom/adguard/android/management/filtering/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/a;",
        "a",
        "()Lcom/adguard/android/management/filtering/a;"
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
    iput-object p1, p0, Lv1/d$c$p;->e:Lv3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$p;->i:Lv3/e;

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
.method public final a()Lcom/adguard/android/management/filtering/a;
    .locals 14

    .line 1
    new-instance v12, Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    iget-object v0, p0, Lv1/d$c$p;->e:Lv3/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 10
    .line 11
    const-class v2, LE1/r;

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
    check-cast v2, LE1/r;

    .line 24
    .line 25
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 26
    .line 27
    const-class v4, LE1/t;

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
    check-cast v4, LE1/t;

    .line 39
    .line 40
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 41
    .line 42
    const-class v5, LF/b;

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
    check-cast v5, LF/b;

    .line 54
    .line 55
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 56
    .line 57
    const-class v6, Lh/d;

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
    check-cast v6, Lh/d;

    .line 69
    .line 70
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 71
    .line 72
    const-class v7, LF5/f;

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
    check-cast v7, LF5/f;

    .line 84
    .line 85
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 86
    .line 87
    const-class v8, Lm3/e;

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
    check-cast v8, Lm3/e;

    .line 99
    .line 100
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 101
    .line 102
    const-class v9, LE/d;

    .line 103
    .line 104
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    invoke-virtual {v0, v9, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    move-object v9, v0

    .line 113
    check-cast v9, LE/d;

    .line 114
    .line 115
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 116
    .line 117
    const-class v10, LE/f;

    .line 118
    .line 119
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 120
    .line 121
    .line 122
    move-result-object v10

    .line 123
    invoke-virtual {v0, v10, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    move-object v10, v0

    .line 128
    check-cast v10, LE/f;

    .line 129
    .line 130
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 131
    .line 132
    const-class v11, LQ3/a;

    .line 133
    .line 134
    invoke-static {v11}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    invoke-virtual {v0, v11, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    move-object v11, v0

    .line 143
    check-cast v11, LQ3/a;

    .line 144
    .line 145
    iget-object v0, p0, Lv1/d$c$p;->i:Lv3/e;

    .line 146
    .line 147
    const-class v13, Lm3/N;

    .line 148
    .line 149
    invoke-static {v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    invoke-virtual {v0, v13, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    move-object v13, v0

    .line 158
    check-cast v13, Lm3/N;

    .line 159
    .line 160
    move-object v0, v12

    .line 161
    move-object v3, v4

    .line 162
    move-object v4, v5

    .line 163
    move-object v5, v6

    .line 164
    move-object v6, v7

    .line 165
    move-object v7, v8

    .line 166
    move-object v8, v9

    .line 167
    move-object v9, v10

    .line 168
    move-object v10, v11

    .line 169
    move-object v11, v13

    .line 170
    invoke-direct/range {v0 .. v11}, Lcom/adguard/android/management/filtering/b;-><init>(Landroid/content/Context;LE1/r;LE1/t;LF/b;Lh/d;LF5/f;Lm3/e;LE/d;LE/f;LQ3/a;Lm3/N;)V

    .line 171
    .line 172
    .line 173
    return-object v12
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$p;->a()Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
