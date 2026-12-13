.class public final LD3/a$a$b;
.super LP3/e;
.source "DownloadProvider.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD3/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LD3/a$a$b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0012\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0008J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0008R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "LD3/a$a$b;",
        "LP3/e;",
        "<init>",
        "(LD3/a$a;)V",
        "LP3/f;",
        "state",
        "Le7/E;",
        "e",
        "(LP3/f;)V",
        "",
        "received",
        "",
        "array",
        "c",
        "(I[B)V",
        "size",
        "d",
        "(I)V",
        "g",
        "f",
        "b",
        "I",
        "attemptsCounter",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public b:I

.field public final synthetic c:LD3/a$a;


# direct methods
.method public constructor <init>(LD3/a$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, LP3/e;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, LD3/a$a$b;->b:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public c(I[B)V
    .locals 5

    .line 1
    const-string v0, "array"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 7
    .line 8
    invoke-static {v0}, LD3/a$a;->b(LD3/a$a;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    add-int/2addr v1, p1

    .line 13
    invoke-static {v0, v1}, LD3/a$a;->h(LD3/a$a;I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 17
    .line 18
    invoke-static {v0}, LD3/a$a;->f(LD3/a$a;)Ljava/io/OutputStream;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const-string v0, "stream"

    .line 25
    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    invoke-virtual {v0, p2, v1, p1}, Ljava/io/OutputStream;->write([BII)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 35
    .line 36
    invoke-static {p1}, LD3/a$a;->c(LD3/a$a;)I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 43
    .line 44
    invoke-static {p1}, LD3/a$a;->e(LD3/a$a;)Ljava/util/ArrayList;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    sget-object v0, LD3/a$a$b$g;->e:LD3/a$a$b$g;

    .line 49
    .line 50
    iget-object v1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 51
    .line 52
    invoke-static {v1}, LD3/a$a;->b(LD3/a$a;)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    int-to-double v1, v1

    .line 57
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 58
    .line 59
    mul-double/2addr v1, v3

    .line 60
    iget-object v3, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 61
    .line 62
    invoke-static {v3}, LD3/a$a;->c(LD3/a$a;)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    int-to-double v3, v3

    .line 67
    div-double/2addr v1, v3

    .line 68
    const/16 v3, 0x64

    .line 69
    .line 70
    int-to-double v3, v3

    .line 71
    mul-double/2addr v1, v3

    .line 72
    double-to-int v1, v1

    .line 73
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {p1, p2, v0, v1}, LD3/a$a;->g(LD3/a$a;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    return-void
.end method

.method public d(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 2
    .line 3
    invoke-static {v0}, LD3/a$a;->c(LD3/a$a;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 10
    .line 11
    invoke-static {v0, p1}, LD3/a$a;->i(LD3/a$a;I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public e(LP3/f;)V
    .locals 3

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LD3/a$a$b$a;->a:[I

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    aget v0, v0, v1

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    const/4 v1, 0x3

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1}, LD3/a$a$b;->g(LP3/f;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 34
    .line 35
    invoke-static {v0}, LD3/a$a;->e(LD3/a$a;)Ljava/util/ArrayList;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, LD3/a$a$b$h;->e:LD3/a$a$b$h;

    .line 40
    .line 41
    invoke-static {v0, v1, v2, p1}, LD3/a$a;->g(LD3/a$a;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p0, p1}, LD3/a$a$b;->f(LP3/f;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method

.method public final f(LP3/f;)V
    .locals 5

    .line 1
    sget-object v0, LD3/a;->a:LD3/a;

    .line 2
    .line 3
    iget-object v1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 4
    .line 5
    new-instance v2, LD3/a$a$b$b;

    .line 6
    .line 7
    invoke-static {}, LD3/a;->a()LC3/n;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-direct {v2, v3}, LD3/a$a$b$b;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v4, "Remove task from the tasks list due to the state: "

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-static {v0, v1, v2, v3}, LD3/a;->d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, LD3/a;->b()Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 39
    .line 40
    invoke-virtual {v1}, LD3/a$a;->p()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 52
    .line 53
    invoke-static {v0}, LD3/a$a;->a(LD3/a$a;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 57
    .line 58
    invoke-static {v0}, LD3/a$a;->e(LD3/a$a;)Ljava/util/ArrayList;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    sget-object v2, LD3/a$a$b$c;->e:LD3/a$a$b$c;

    .line 63
    .line 64
    invoke-static {v0, v1, v2, p1}, LD3/a$a;->g(LD3/a$a;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final g(LP3/f;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, LP3/f;->getCause()LP3/f$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LD3/a$a$b$a;->b:[I

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_2

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-eq v0, v2, :cond_2

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p1, Le7/l;

    .line 27
    .line 28
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, LD3/a$a$b;->f(LP3/f;)V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :cond_2
    sget-object v0, LD3/a;->a:LD3/a;

    .line 38
    .line 39
    iget-object v2, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 40
    .line 41
    new-instance v3, LD3/a$a$b$d;

    .line 42
    .line 43
    invoke-static {}, LD3/a;->a()LC3/n;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-direct {v3, v4}, LD3/a$a$b$d;-><init>(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget v4, p0, LD3/a$a$b;->b:I

    .line 51
    .line 52
    invoke-virtual {p1}, LP3/f;->getCause()LP3/f$a;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    new-instance v6, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const-string v7, "Attempt #"

    .line 62
    .line 63
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v4, " failed due to "

    .line 70
    .line 71
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v0, v2, v3, v4}, LD3/a;->d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget v2, p0, LD3/a$a$b;->b:I

    .line 85
    .line 86
    add-int/2addr v2, v1

    .line 87
    iput v2, p0, LD3/a$a$b;->b:I

    .line 88
    .line 89
    const/16 v1, 0xa

    .line 90
    .line 91
    if-lt v2, v1, :cond_3

    .line 92
    .line 93
    iget-object v1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 94
    .line 95
    new-instance v2, LD3/a$a$b$e;

    .line 96
    .line 97
    invoke-static {}, LD3/a;->a()LC3/n;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-direct {v2, v3}, LD3/a$a$b$e;-><init>(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const-string v3, "No needs to retry downloading file"

    .line 105
    .line 106
    invoke-static {v0, v1, v2, v3}, LD3/a;->d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0, p1}, LD3/a$a$b;->f(LP3/f;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_3
    iget-object p1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 114
    .line 115
    new-instance v1, LD3/a$a$b$f;

    .line 116
    .line 117
    invoke-static {}, LD3/a;->a()LC3/n;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-direct {v1, v2}, LD3/a$a$b$f;-><init>(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget v2, p0, LD3/a$a$b;->b:I

    .line 125
    .line 126
    new-instance v3, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    const-string v4, "Wait 2000 ms before "

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v2, " download attempt"

    .line 140
    .line 141
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-static {v0, p1, v1, v2}, LD3/a;->d(LD3/a;LD3/a$a;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-static {}, LD3/a;->c()Lx5/u;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    const-wide/16 v0, 0x7d0

    .line 156
    .line 157
    invoke-interface {p1, v0, v1}, Lx5/u;->b(J)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, LD3/a$a$b;->c:LD3/a$a;

    .line 161
    .line 162
    invoke-static {p1}, LD3/a$a;->b(LD3/a$a;)I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    invoke-static {p1, v0}, LD3/a$a;->j(LD3/a$a;I)V

    .line 167
    .line 168
    .line 169
    :goto_1
    return-void
.end method
