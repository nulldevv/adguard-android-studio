.class public final LL2/f$q;
.super Lkotlin/jvm/internal/r;
.source "DnsServersViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/f;->E(Ljava/lang/String;)LL2/f$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LL2/f$f;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LL2/f$f;",
        "a",
        "()LL2/f$f;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LL2/f;


# direct methods
.method public constructor <init>(Ljava/lang/String;LL2/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LL2/f$q;->i:LL2/f;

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
.method public final a()LL2/f$f;
    .locals 5

    .line 1
    invoke-static {}, LL2/f;->i()LC3/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, "Receive \'select dns server with address\' request with address "

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LL2/f$q;->i:LL2/f;

    .line 28
    .line 29
    invoke-static {v0}, LL2/f;->g(LL2/f;)Ly/c;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v2, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v0, v1, v2}, LL2/f;->d(LL2/f;Ly/c;Ljava/lang/String;)LL2/f$f;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_0
    iget-object v0, p0, LL2/f$q;->i:LL2/f;

    .line 43
    .line 44
    invoke-static {v0}, LL2/f;->g(LL2/f;)Ly/c;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iget-object v2, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0, v1, v2}, LL2/f;->f(LL2/f;Ly/c;Ljava/lang/String;)Le7/n;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "Server with address: "

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    iget-object v2, p0, LL2/f$q;->i:LL2/f;

    .line 59
    .line 60
    iget-object v3, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0}, Le7/n;->d()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, LI3/b;

    .line 67
    .line 68
    invoke-static {v2, v4}, LL2/f;->o(LL2/f;LI3/b;)V

    .line 69
    .line 70
    .line 71
    invoke-static {}, LL2/f;->i()LC3/n;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    new-instance v4, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, " was selected from providers"

    .line 87
    .line 88
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v2, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    new-instance v1, LL2/f$f$b;

    .line 99
    .line 100
    invoke-virtual {v0}, Le7/n;->c()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, LI3/a;

    .line 105
    .line 106
    invoke-direct {v1, v0}, LL2/f$f$b;-><init>(LI3/a;)V

    .line 107
    .line 108
    .line 109
    return-object v1

    .line 110
    :cond_1
    iget-object v0, p0, LL2/f$q;->i:LL2/f;

    .line 111
    .line 112
    invoke-static {v0}, LL2/f;->g(LL2/f;)Ly/c;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    iget-object v3, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v0, v2, v3}, LL2/f;->e(LL2/f;Ly/c;Ljava/lang/String;)LI3/b;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    iget-object v2, p0, LL2/f$q;->i:LL2/f;

    .line 125
    .line 126
    iget-object v3, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v2, v0}, LL2/f;->H(LI3/b;)V

    .line 129
    .line 130
    .line 131
    invoke-static {}, LL2/f;->i()LC3/n;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    new-instance v4, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v1, " was selected from custom servers"

    .line 147
    .line 148
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-interface {v2, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    new-instance v1, LL2/f$f$a;

    .line 159
    .line 160
    invoke-direct {v1, v0}, LL2/f$f$a;-><init>(LI3/b;)V

    .line 161
    .line 162
    .line 163
    return-object v1

    .line 164
    :cond_2
    invoke-static {}, LL2/f;->i()LC3/n;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    iget-object v2, p0, LL2/f$q;->e:Ljava/lang/String;

    .line 169
    .line 170
    new-instance v3, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v1, " wasn\'t selected. Server with this name not found"

    .line 182
    .line 183
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    sget-object v0, LL2/f$f$c;->a:LL2/f$f$c;

    .line 194
    .line 195
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL2/f$q;->a()LL2/f$f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
