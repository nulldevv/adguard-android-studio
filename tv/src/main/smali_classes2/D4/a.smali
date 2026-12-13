.class public abstract LD4/a;
.super Ljava/lang/Object;
.source "AbstractRegexPattern.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008 \u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u001a\u0010\u0013\u001a\u00020\u000e8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R&\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00150\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "LD4/a;",
        "",
        "<init>",
        "()V",
        "",
        "line",
        "a",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "",
        "[Ljava/lang/String;",
        "REGEXP_CHARS",
        "b",
        "Ljava/lang/String;",
        "REGEXP_CHARS_STR",
        "LV7/k;",
        "c",
        "LV7/k;",
        "getSANITIZING_PATTERN",
        "()LV7/k;",
        "SANITIZING_PATTERN",
        "",
        "Lm6/n;",
        "d",
        "Ljava/util/List;",
        "SENTRY_PII_REPLACEMENTS",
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
.field public final a:[Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:LV7/k;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lm6/n<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v15, "|"

    .line 7
    .line 8
    const-string v16, "^"

    .line 9
    .line 10
    const-string v1, "?"

    .line 11
    .line 12
    const-string v2, "."

    .line 13
    .line 14
    const-string v3, "+"

    .line 15
    .line 16
    const-string v4, "["

    .line 17
    .line 18
    const-string v5, "]"

    .line 19
    .line 20
    const-string v6, "("

    .line 21
    .line 22
    const-string v7, ")"

    .line 23
    .line 24
    const-string v8, "{"

    .line 25
    .line 26
    const-string v9, "}"

    .line 27
    .line 28
    const-string v10, "#"

    .line 29
    .line 30
    const-string v11, " "

    .line 31
    .line 32
    const-string v12, "\\"

    .line 33
    .line 34
    const-string v13, "$"

    .line 35
    .line 36
    const-string v14, "*"

    .line 37
    .line 38
    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, LD4/a;->a:[Ljava/lang/String;

    .line 43
    .line 44
    const/16 v24, 0x3e

    .line 45
    .line 46
    const/16 v25, 0x0

    .line 47
    .line 48
    const-string v18, ""

    .line 49
    .line 50
    const/16 v19, 0x0

    .line 51
    .line 52
    const/16 v20, 0x0

    .line 53
    .line 54
    const/16 v21, 0x0

    .line 55
    .line 56
    const/16 v22, 0x0

    .line 57
    .line 58
    const/16 v23, 0x0

    .line 59
    .line 60
    move-object/from16 v17, v1

    .line 61
    .line 62
    invoke-static/range {v17 .. v25}, Ln6/i;->b0([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iput-object v1, v0, LD4/a;->b:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v1, LV7/k;

    .line 69
    .line 70
    const-string v2, "(set-cookie|cookie|authorization):.*"

    .line 71
    .line 72
    sget-object v3, LV7/m;->IGNORE_CASE:LV7/m;

    .line 73
    .line 74
    invoke-direct {v1, v2, v3}, LV7/k;-><init>(Ljava/lang/String;LV7/m;)V

    .line 75
    .line 76
    .line 77
    iput-object v1, v0, LD4/a;->c:LV7/k;

    .line 78
    .line 79
    const-string v1, "auth"

    .line 80
    .line 81
    const-string v2, "@uth"

    .line 82
    .line 83
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const-string v1, "token"

    .line 88
    .line 89
    const-string v2, "t0ken"

    .line 90
    .line 91
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    const-string v1, "password"

    .line 96
    .line 97
    const-string v2, "p@ssword"

    .line 98
    .line 99
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    const-string v1, "secret"

    .line 104
    .line 105
    const-string v2, "s3cret"

    .line 106
    .line 107
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const-string v1, "credential"

    .line 112
    .line 113
    const-string v2, "cred3ntial"

    .line 114
    .line 115
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    const-string v1, "bearer"

    .line 120
    .line 121
    const-string v2, "be@rer"

    .line 122
    .line 123
    invoke-static {v1, v2}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    filled-new-array/range {v3 .. v8}, [Lm6/n;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-static {v1}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    iput-object v1, v0, LD4/a;->d:Ljava/util/List;

    .line 136
    .line 137
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "line"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LD4/a;->c:LV7/k;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LV7/k;->a(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LD4/a;->c:LV7/k;

    .line 15
    .line 16
    const-string v1, "$1: [stripped]"

    .line 17
    .line 18
    invoke-virtual {v0, p1, v1}, LV7/k;->f(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :cond_0
    iget-object v0, p0, LD4/a;->d:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lm6/n;

    .line 39
    .line 40
    invoke-virtual {v1}, Lm6/n;->a()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v1}, Lm6/n;->b()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/String;

    .line 51
    .line 52
    const/4 v3, 0x1

    .line 53
    invoke-static {p1, v2, v1, v3}, LV7/o;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    return-object p1
.end method
