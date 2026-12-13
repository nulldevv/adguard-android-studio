.class public final Ln4/i$e;
.super Lkotlin/jvm/internal/r;
.source "MigrationManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln4/i;->a()Ln4/k$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ln4/k$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Ln4/k$a;",
        "a",
        "()Ln4/k$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ln4/i;


# direct methods
.method public constructor <init>(Ln4/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln4/i$e;->e:Ln4/i;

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
.method public final a()Ln4/k$a;
    .locals 6

    .line 1
    invoke-static {}, Ln4/i;->d()LC3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Request \'migrate if required\' received"

    .line 6
    .line 7
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Ln4/i$e;->e:Ln4/i;

    .line 11
    .line 12
    invoke-static {v0}, Ln4/i;->f(Ln4/i;)Ln4/k;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Ln4/k$a;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    check-cast v0, Ln4/k$a;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Ln4/i;->d()LC3/n;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0}, Ln4/k;->a()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v4, "Request \'migrate if required\' has already been processed, the result explanation: "

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-interface {v1, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_1
    iget-object v0, p0, Ln4/i$e;->e:Ln4/i;

    .line 56
    .line 57
    sget-object v1, Ln4/k$b$b;->b:Ln4/k$b$b;

    .line 58
    .line 59
    invoke-static {v0, v1}, Ln4/i;->i(Ln4/i;Ln4/k;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Ln4/i$e;->e:Ln4/i;

    .line 63
    .line 64
    invoke-static {v0}, Ln4/i;->e(Ln4/i;)Ln4/j;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Ln4/j;->a()Ll4/e;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const-string v1, "migration.lock"

    .line 73
    .line 74
    invoke-interface {v0, v1}, Ll4/e;->b(Ljava/lang/String;)Ll4/e;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, Ln4/i$e;->e:Ln4/i;

    .line 79
    .line 80
    invoke-static {v1}, Ln4/i;->c(Ln4/i;)Lm4/a;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v1, v0}, Lm4/a;->a(Ll4/e;)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    :try_start_0
    iget-object v1, p0, Ln4/i$e;->e:Ln4/i;

    .line 89
    .line 90
    invoke-static {v1}, Ln4/i;->h(Ln4/i;)Ln4/k$a;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object v2, p0, Ln4/i$e;->e:Ln4/i;

    .line 95
    .line 96
    invoke-static {v2, v1}, Ln4/i;->i(Ln4/i;Ln4/k;)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Ln4/i;->d()LC3/n;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v1}, Ln4/k;->a()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    new-instance v4, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 110
    .line 111
    .line 112
    const-string v5, "Request \'migrate if required\' is processed, result explanation: "

    .line 113
    .line 114
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    invoke-interface {v2, v3}, LC3/n;->info(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    .line 126
    .line 127
    if-eqz v0, :cond_2

    .line 128
    .line 129
    iget-object v2, p0, Ln4/i$e;->e:Ln4/i;

    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    invoke-static {v2}, Ln4/i;->c(Ln4/i;)Lm4/a;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-interface {v2, v0}, Lm4/a;->b(I)V

    .line 140
    .line 141
    .line 142
    :cond_2
    return-object v1

    .line 143
    :catchall_0
    move-exception v1

    .line 144
    if-eqz v0, :cond_3

    .line 145
    .line 146
    iget-object v2, p0, Ln4/i$e;->e:Ln4/i;

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    invoke-static {v2}, Ln4/i;->c(Ln4/i;)Lm4/a;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-interface {v2, v0}, Lm4/a;->b(I)V

    .line 157
    .line 158
    .line 159
    :cond_3
    throw v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ln4/i$e;->a()Ln4/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
