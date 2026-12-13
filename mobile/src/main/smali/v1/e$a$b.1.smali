.class public final Lv1/e$a$b;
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
        "Lcom/adguard/android/ui/viewmodel/onboarding/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/onboarding/a;",
        "a",
        "()Lcom/adguard/android/ui/viewmodel/onboarding/a;"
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


# direct methods
.method public constructor <init>(Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/e$a$b;->e:Lv3/e;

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
.method public final a()Lcom/adguard/android/ui/viewmodel/onboarding/a;
    .locals 14

    .line 1
    new-instance v12, Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 2
    .line 3
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 4
    .line 5
    const-class v1, LD1/h;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, LD1/h;

    .line 18
    .line 19
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 20
    .line 21
    const-class v3, La1/a;

    .line 22
    .line 23
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v0, v3, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, La1/a;

    .line 33
    .line 34
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 35
    .line 36
    const-class v4, Lj1/c;

    .line 37
    .line 38
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v0, v4, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    move-object v4, v0

    .line 47
    check-cast v4, Lj1/c;

    .line 48
    .line 49
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 50
    .line 51
    const-class v5, LJ/i;

    .line 52
    .line 53
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v0, v5, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    move-object v5, v0

    .line 62
    check-cast v5, LJ/i;

    .line 63
    .line 64
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 65
    .line 66
    const-class v6, Lcom/adguard/android/management/filtering/a;

    .line 67
    .line 68
    invoke-static {v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {v0, v6, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    move-object v6, v0

    .line 77
    check-cast v6, Lcom/adguard/android/management/filtering/a;

    .line 78
    .line 79
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 80
    .line 81
    const-class v7, Ly/c;

    .line 82
    .line 83
    invoke-static {v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-virtual {v0, v7, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object v7, v0

    .line 92
    check-cast v7, Ly/c;

    .line 93
    .line 94
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 95
    .line 96
    const-class v8, LY0/c;

    .line 97
    .line 98
    invoke-static {v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    invoke-virtual {v0, v8, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    move-object v8, v0

    .line 107
    check-cast v8, LY0/c;

    .line 108
    .line 109
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 110
    .line 111
    const-class v9, LK0/a;

    .line 112
    .line 113
    invoke-static {v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v0, v9, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    move-object v9, v0

    .line 122
    check-cast v9, LK0/a;

    .line 123
    .line 124
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 125
    .line 126
    const-class v10, Lx/a;

    .line 127
    .line 128
    invoke-static {v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    invoke-virtual {v0, v10, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    move-object v10, v0

    .line 137
    check-cast v10, Lx/a;

    .line 138
    .line 139
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 140
    .line 141
    const-class v11, LJ3/t;

    .line 142
    .line 143
    invoke-static {v11}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 144
    .line 145
    .line 146
    move-result-object v11

    .line 147
    invoke-virtual {v0, v11, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    move-object v11, v0

    .line 152
    check-cast v11, LJ3/t;

    .line 153
    .line 154
    iget-object v0, p0, Lv1/e$a$b;->e:Lv3/e;

    .line 155
    .line 156
    const-class v13, Lm3/N;

    .line 157
    .line 158
    invoke-static {v13}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 159
    .line 160
    .line 161
    move-result-object v13

    .line 162
    invoke-virtual {v0, v13, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    move-object v13, v0

    .line 167
    check-cast v13, Lm3/N;

    .line 168
    .line 169
    move-object v0, v12

    .line 170
    move-object v2, v3

    .line 171
    move-object v3, v4

    .line 172
    move-object v4, v5

    .line 173
    move-object v5, v6

    .line 174
    move-object v6, v7

    .line 175
    move-object v7, v8

    .line 176
    move-object v8, v9

    .line 177
    move-object v9, v10

    .line 178
    move-object v10, v11

    .line 179
    move-object v11, v13

    .line 180
    invoke-direct/range {v0 .. v11}, Lcom/adguard/android/ui/viewmodel/onboarding/a;-><init>(LD1/h;La1/a;Lj1/c;LJ/i;Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;LK0/a;Lx/a;LJ3/t;Lm3/N;)V

    .line 181
    .line 182
    .line 183
    return-object v12
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/e$a$b;->a()Lcom/adguard/android/ui/viewmodel/onboarding/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
