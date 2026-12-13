.class public final Lcom/adguard/kit/integration/b$g;
.super Lkotlin/jvm/internal/r;
.source "MegazordConnection.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/kit/integration/b;->m()Lcom/adguard/kit/integration/Megazord;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ly4/b<",
        "Lcom/adguard/kit/integration/Megazord;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Ly4/b;",
        "Lcom/adguard/kit/integration/Megazord;",
        "a",
        "()Ly4/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/kit/integration/b;


# direct methods
.method public constructor <init>(Lcom/adguard/kit/integration/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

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
.method public final a()Ly4/b;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly4/b<",
            "Lcom/adguard/kit/integration/Megazord;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LF2/a;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, "Request \'provide Megazord synchronously\' is starting to process..."

    .line 9
    .line 10
    invoke-virtual {v2, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 14
    .line 15
    invoke-static {v2}, Lcom/adguard/kit/integration/b;->h(Lcom/adguard/kit/integration/b;)Lcom/adguard/kit/integration/Megazord;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LF2/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v3, "Actual Megazord found"

    .line 26
    .line 27
    invoke-virtual {v1, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Ly4/b;

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ly4/b;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_0
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LF2/a;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const-string v3, "Actual Megazord hasn\'t been found, let\'s try to connect to it"

    .line 41
    .line 42
    invoke-virtual {v2, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 46
    .line 47
    invoke-static {v2}, Lcom/adguard/kit/integration/b;->c(Lcom/adguard/kit/integration/b;)Lp2/e;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const-class v3, Lcom/adguard/kit/integration/b$c;

    .line 52
    .line 53
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-interface {v2, v4}, Lp2/e;->e(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 61
    .line 62
    invoke-static {v2}, Lcom/adguard/kit/integration/b;->c(Lcom/adguard/kit/integration/b;)Lp2/e;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-class v4, Lcom/adguard/kit/integration/b$a;

    .line 67
    .line 68
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v2, v5}, Lp2/e;->e(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance v15, Lcom/adguard/kit/integration/b$g$a;

    .line 76
    .line 77
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 78
    .line 79
    invoke-direct {v15, v2}, Lcom/adguard/kit/integration/b$g$a;-><init>(Lcom/adguard/kit/integration/b;)V

    .line 80
    .line 81
    .line 82
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 83
    .line 84
    invoke-static {v2}, Lcom/adguard/kit/integration/b;->c(Lcom/adguard/kit/integration/b;)Lp2/e;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    iget-object v2, v0, Lcom/adguard/kit/integration/b$g;->e:Lcom/adguard/kit/integration/b;

    .line 89
    .line 90
    invoke-static {v2}, Lcom/adguard/kit/integration/b;->b(Lcom/adguard/kit/integration/b;)Lp2/O;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    const/4 v4, 0x2

    .line 103
    new-array v10, v4, [Lkotlin/reflect/KClass;

    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    aput-object v2, v10, v4

    .line 107
    .line 108
    aput-object v3, v10, v1

    .line 109
    .line 110
    const/16 v16, 0xd0

    .line 111
    .line 112
    const/16 v17, 0x0

    .line 113
    .line 114
    const-wide/16 v8, 0x1388

    .line 115
    .line 116
    const/4 v11, 0x0

    .line 117
    const/4 v12, 0x1

    .line 118
    const/4 v13, 0x0

    .line 119
    const/4 v14, 0x0

    .line 120
    invoke-static/range {v6 .. v17}, Lp2/g;->b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    instance-of v3, v2, Lcom/adguard/kit/integration/b$c;

    .line 125
    .line 126
    if-eqz v3, :cond_1

    .line 127
    .line 128
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LF2/a;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v3, "Actual Megazord received after it has been connected"

    .line 133
    .line 134
    invoke-virtual {v1, v3}, LF2/a;->info(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    new-instance v1, Ly4/b;

    .line 138
    .line 139
    check-cast v2, Lcom/adguard/kit/integration/b$c;

    .line 140
    .line 141
    invoke-virtual {v2}, Lcom/adguard/kit/integration/b$c;->a()Lcom/adguard/kit/integration/Megazord;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-direct {v1, v2}, Ly4/b;-><init>(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    return-object v1

    .line 149
    :cond_1
    invoke-static {}, Lcom/adguard/kit/integration/b;->e()LF2/a;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const-string v3, "Can\'t get Megazord, it won\'t be provided"

    .line 154
    .line 155
    invoke-virtual {v2, v3}, LF2/a;->error(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v2, Ly4/b;

    .line 159
    .line 160
    const/4 v3, 0x0

    .line 161
    invoke-direct {v2, v3, v1, v3}, Ly4/b;-><init>(Ljava/lang/Object;ILkotlin/jvm/internal/h;)V

    .line 162
    .line 163
    .line 164
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/kit/integration/b$g;->a()Ly4/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
