.class public final LF0/a;
.super Ln4/a;
.source "Adaptation_N99.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "LF0/a;",
        "Ln4/a;",
        "Lr0/a;",
        "appAdapterFactory",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Lr0/a;LX3/c;)V",
        "Ln4/b;",
        "a",
        "()Ln4/b;",
        "d",
        "Lr0/a;",
        "e",
        "LX3/c;",
        "f",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:LF0/a$a;

.field public static final g:LC3/n;


# instance fields
.field public final d:Lr0/a;

.field public final e:LX3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LF0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LF0/a;->f:LF0/a$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, LF0/a;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LF0/a;->g:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Lr0/a;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "appAdapterFactory"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Ln4/a;-><init>(Ln4/g;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LF0/a;->d:Lr0/a;

    .line 15
    .line 16
    iput-object p2, p0, LF0/a;->e:LX3/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Ln4/b;
    .locals 9

    .line 1
    iget-object v0, p0, LF0/a;->d:Lr0/a;

    .line 2
    .line 3
    const-string v1, "base"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lr0/a;->b(Ljava/lang/String;)Lo4/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Le4/d;

    .line 10
    .line 11
    const-string v2, "https_allow_list"

    .line 12
    .line 13
    invoke-direct {v1, v2}, Le4/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_4

    .line 22
    .line 23
    invoke-static {v2}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    goto/16 :goto_0

    .line 30
    .line 31
    :cond_0
    iget-object v3, p0, LF0/a;->e:LX3/c;

    .line 32
    .line 33
    sget-object v4, LF0/a$c;->e:LF0/a$c;

    .line 34
    .line 35
    invoke-interface {v3, v2, v4}, LX3/c;->a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/util/List;

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    sget-object v0, LF0/a;->g:LC3/n;

    .line 44
    .line 45
    const-string v1, "Leaving the HTTPS allow list as it is: the value is not a JSON array of strings"

    .line 46
    .line 47
    invoke-interface {v0, v1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_1
    invoke-static {v2}, Lf7/q;->c0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-ne v4, v5, :cond_2

    .line 66
    .line 67
    sget-object v0, LF0/a;->g:LC3/n;

    .line 68
    .line 69
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    new-instance v2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v3, "The HTTPS allow list has no duplicates ("

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v1, " entries)"

    .line 87
    .line 88
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 99
    .line 100
    return-object v0

    .line 101
    :cond_2
    iget-object v4, p0, LF0/a;->e:LX3/c;

    .line 102
    .line 103
    new-instance v5, LF0/a$b;

    .line 104
    .line 105
    invoke-direct {v5, v3}, LF0/a$b;-><init>(Ljava/util/List;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v4, v5}, LX3/c;->d(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    if-nez v4, :cond_3

    .line 113
    .line 114
    sget-object v0, LF0/a;->g:LC3/n;

    .line 115
    .line 116
    const-string v1, "Leaving the HTTPS allow list as it is: the cleaned list could not be serialized"

    .line 117
    .line 118
    invoke-interface {v0, v1}, LC3/n;->warn(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 122
    .line 123
    return-object v0

    .line 124
    :cond_3
    sget-object v5, LF0/a;->g:LC3/n;

    .line 125
    .line 126
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    sub-int/2addr v6, v7

    .line 135
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    new-instance v7, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v8, "Removing "

    .line 149
    .line 150
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v6, " duplicate entries from the HTTPS allow list ("

    .line 157
    .line 158
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v2, " -> "

    .line 165
    .line 166
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string v2, ")"

    .line 173
    .line 174
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-interface {v5, v2}, LC3/n;->info(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v0, v1, v4}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 188
    .line 189
    return-object v0

    .line 190
    :cond_4
    :goto_0
    sget-object v0, Ln4/b$a;->a:Ln4/b$a;

    .line 191
    .line 192
    return-object v0
.end method
