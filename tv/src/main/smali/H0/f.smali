.class public final LH0/f;
.super Ljava/lang/Object;
.source "PlusManagerBackendSupporterImpl.kt"

# interfaces
.implements LH0/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH0/f$a;,
        LH0/f$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u0000 #2\u00020\u0001:\u0001\u0018B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008#\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008$\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008%\u0010\"J\u0019\u0010&\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008&\u0010\"J\u0019\u0010\'\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\'\u0010\"J\u0019\u0010(\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008(\u0010\"J#\u0010*\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001d2\u0008\u0010)\u001a\u0004\u0018\u00010\u0012H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010.\u001a\u00020-*\u0004\u0018\u00010,H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0013\u00102\u001a\u000201*\u000200H\u0002\u00a2\u0006\u0004\u00082\u00103J\u0015\u00105\u001a\u000204*\u0004\u0018\u00010,H\u0002\u00a2\u0006\u0004\u00085\u00106J\u0013\u00108\u001a\u000207*\u00020\u001dH\u0002\u00a2\u0006\u0004\u00088\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010E\u00a8\u0006F"
    }
    d2 = {
        "LH0/f;",
        "LH0/e;",
        "Ls1/h;",
        "links",
        "LU0/a;",
        "settingsManager",
        "Landroid/content/Context;",
        "context",
        "LB4/f;",
        "localization",
        "LH0/a;",
        "activeProtectionState",
        "LT2/a;",
        "httpClient",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(Ls1/h;LU0/a;Landroid/content/Context;LB4/f;LH0/a;LT2/a;La3/c;)V",
        "",
        "licenseKey",
        "LH0/d;",
        "O",
        "(Ljava/lang/String;)LH0/d;",
        "LH0/i;",
        "a",
        "(Ljava/lang/String;)LH0/i;",
        "",
        "b",
        "()Z",
        "LF0/f;",
        "q",
        "(Ljava/lang/String;)LF0/f;",
        "response",
        "i",
        "(LF0/f;)LH0/i;",
        "h",
        "k",
        "l",
        "p",
        "o",
        "m",
        "currentLicenseKey",
        "n",
        "(LF0/f;Ljava/lang/String;)LH0/i;",
        "LF0/d;",
        "LH0/i$r;",
        "t",
        "(LF0/d;)LH0/i$r;",
        "LF0/g$b;",
        "LH0/i$q;",
        "s",
        "(LF0/g$b;)LH0/i$q;",
        "LH0/i$m;",
        "r",
        "(LF0/d;)LH0/i$m;",
        "LH0/i$l;",
        "j",
        "(LF0/f;)LH0/i$l;",
        "Ls1/h;",
        "LU0/a;",
        "c",
        "Landroid/content/Context;",
        "d",
        "LB4/f;",
        "e",
        "LH0/a;",
        "f",
        "LT2/a;",
        "g",
        "La3/c;",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final h:LH0/f$a;

.field public static final i:LF2/n;


# instance fields
.field public final a:Ls1/h;

.field public final b:LU0/a;

.field public final c:Landroid/content/Context;

.field public final d:LB4/f;

.field public final e:LH0/a;

.field public final f:LT2/a;

.field public final g:La3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH0/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LH0/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LH0/f;->h:LH0/f$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, LH0/f;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LH0/f;->i:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Ls1/h;LU0/a;Landroid/content/Context;LB4/f;LH0/a;LT2/a;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "links"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "settingsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "context"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "localization"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "activeProtectionState"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "httpClient"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "jsonSerializer"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, LH0/f;->a:Ls1/h;

    .line 40
    .line 41
    iput-object p2, p0, LH0/f;->b:LU0/a;

    .line 42
    .line 43
    iput-object p3, p0, LH0/f;->c:Landroid/content/Context;

    .line 44
    .line 45
    iput-object p4, p0, LH0/f;->d:LB4/f;

    .line 46
    .line 47
    iput-object p5, p0, LH0/f;->e:LH0/a;

    .line 48
    .line 49
    iput-object p6, p0, LH0/f;->f:LT2/a;

    .line 50
    .line 51
    iput-object p7, p0, LH0/f;->g:La3/c;

    .line 52
    .line 53
    return-void
.end method

.method public static final synthetic c(LH0/f;)LH0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LH0/f;->e:LH0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LH0/f;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LH0/f;->c:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(LH0/f;)Ls1/h;
    .locals 0

    .line 1
    iget-object p0, p0, LH0/f;->a:Ls1/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(LH0/f;)LB4/f;
    .locals 0

    .line 1
    iget-object p0, p0, LH0/f;->d:LB4/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(LH0/f;)LU0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LH0/f;->b:LU0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public O(Ljava/lang/String;)LH0/d;
    .locals 6

    .line 1
    const-string v0, "licenseKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH0/f;->f:LT2/a;

    .line 7
    .line 8
    iget-object v1, p0, LH0/f;->a:Ls1/h;

    .line 9
    .line 10
    invoke-interface {v1}, Ls1/h;->c()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, LH0/f$c;

    .line 15
    .line 16
    const/16 v3, 0x7d0

    .line 17
    .line 18
    invoke-direct {v2, p0, v3, p1}, LH0/f$c;-><init>(LH0/f;ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1, v2}, LT2/a;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, LH0/f;->i:LF2/n;

    .line 26
    .line 27
    invoke-static {v0, v1}, LA2/l;->a(LT2/l;LF2/n;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, LF0/f;->u:LF0/f$a;

    .line 31
    .line 32
    iget-object v2, p0, LH0/f;->g:La3/c;

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, LT2/m;->a(LT2/l;La3/a;La3/c;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, LF0/f;

    .line 39
    .line 40
    if-nez v0, :cond_0

    .line 41
    .line 42
    sget-object p1, LH0/d$f;->a:LH0/d$f;

    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_0
    invoke-virtual {v0}, LF0/f;->j()LF0/e;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const/4 v2, -0x1

    .line 50
    if-nez v1, :cond_1

    .line 51
    .line 52
    move v1, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    sget-object v3, LH0/f$b;->a:[I

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    aget v1, v3, v1

    .line 61
    .line 62
    :goto_0
    if-eq v1, v2, :cond_b

    .line 63
    .line 64
    const/4 v3, 0x1

    .line 65
    if-eq v1, v3, :cond_a

    .line 66
    .line 67
    const/4 v4, 0x2

    .line 68
    if-eq v1, v4, :cond_9

    .line 69
    .line 70
    const/4 v5, 0x3

    .line 71
    if-eq v1, v5, :cond_7

    .line 72
    .line 73
    invoke-virtual {v0}, LF0/f;->f()LF0/c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    sget-object v1, LH0/f$b;->b:[I

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    aget v2, v1, v0

    .line 87
    .line 88
    :goto_1
    if-eq v2, v3, :cond_6

    .line 89
    .line 90
    if-eq v2, v4, :cond_5

    .line 91
    .line 92
    if-eq v2, v5, :cond_4

    .line 93
    .line 94
    const/4 v0, 0x4

    .line 95
    if-eq v2, v0, :cond_3

    .line 96
    .line 97
    sget-object p1, LH0/d$f;->a:LH0/d$f;

    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_3
    new-instance v0, LH0/d$c;

    .line 101
    .line 102
    invoke-direct {v0, p1}, LH0/d$c;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-object v0

    .line 106
    :cond_4
    new-instance v0, LH0/d$b;

    .line 107
    .line 108
    invoke-direct {v0, p1}, LH0/d$b;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object v0

    .line 112
    :cond_5
    sget-object p1, LH0/d$d;->a:LH0/d$d;

    .line 113
    .line 114
    return-object p1

    .line 115
    :cond_6
    new-instance v0, LH0/d$a;

    .line 116
    .line 117
    invoke-direct {v0, p1}, LH0/d$a;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-object v0

    .line 121
    :cond_7
    new-instance p1, LH0/d$e;

    .line 122
    .line 123
    invoke-virtual {v0}, LF0/f;->l()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_8

    .line 128
    .line 129
    sget-object v0, LP1/a;->Trial:LP1/a;

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_8
    sget-object v0, LP1/a;->License:LP1/a;

    .line 133
    .line 134
    :goto_2
    invoke-direct {p1, v0}, LH0/d$e;-><init>(LP1/a;)V

    .line 135
    .line 136
    .line 137
    return-object p1

    .line 138
    :cond_9
    new-instance p1, LH0/d$e;

    .line 139
    .line 140
    sget-object v0, LP1/a;->Trial:LP1/a;

    .line 141
    .line 142
    invoke-direct {p1, v0}, LH0/d$e;-><init>(LP1/a;)V

    .line 143
    .line 144
    .line 145
    return-object p1

    .line 146
    :cond_a
    new-instance v0, LH0/d$b;

    .line 147
    .line 148
    invoke-direct {v0, p1}, LH0/d$b;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    return-object v0

    .line 152
    :cond_b
    sget-object p1, LH0/d$f;->a:LH0/d$f;

    .line 153
    .line 154
    return-object p1
.end method

.method public a(Ljava/lang/String;)LH0/i;
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, LH0/f;->q(Ljava/lang/String;)LF0/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LH0/i$t;->e:LH0/i$t;

    .line 8
    .line 9
    sget-object v0, LH0/f;->i:LF2/n;

    .line 10
    .line 11
    const-string v1, "The Backend response is null, let\'s provide the Unknown Plus state"

    .line 12
    .line 13
    invoke-interface {v0, v1}, LF2/n;->debug(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-virtual {v0}, LF0/f;->j()LF0/e;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sget-object v2, LF0/e;->Error:LF0/e;

    .line 22
    .line 23
    if-eq v1, v2, :cond_9

    .line 24
    .line 25
    invoke-virtual {v0}, LF0/f;->f()LF0/c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v2, LF0/c;->Blocked:LF0/c;

    .line 30
    .line 31
    if-ne v1, v2, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p0, v0}, LH0/f;->p(LF0/f;)LH0/i;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    return-object v1

    .line 41
    :cond_2
    invoke-virtual {p0, v0}, LH0/f;->o(LF0/f;)LH0/i;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    return-object v1

    .line 48
    :cond_3
    invoke-virtual {p0, v0, p1}, LH0/f;->n(LF0/f;Ljava/lang/String;)LH0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_4

    .line 53
    .line 54
    return-object p1

    .line 55
    :cond_4
    invoke-virtual {v0}, LF0/f;->j()LF0/e;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object v1, LF0/e;->Trial:LF0/e;

    .line 60
    .line 61
    if-eq p1, v1, :cond_8

    .line 62
    .line 63
    invoke-virtual {v0}, LF0/f;->l()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_5
    invoke-virtual {v0}, LF0/f;->j()LF0/e;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    sget-object v1, LF0/e;->Premium:LF0/e;

    .line 75
    .line 76
    if-ne p1, v1, :cond_7

    .line 77
    .line 78
    invoke-virtual {p0, v0}, LH0/f;->i(LF0/f;)LH0/i;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-nez p1, :cond_6

    .line 83
    .line 84
    invoke-virtual {p0, v0}, LH0/f;->h(LF0/f;)LH0/i;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    :cond_6
    return-object p1

    .line 89
    :cond_7
    new-instance p1, LH0/i$k;

    .line 90
    .line 91
    invoke-virtual {v0}, LF0/f;->d()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0}, LF0/f;->b()LF0/a;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-direct {p1, v1, v0}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 100
    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_8
    :goto_0
    new-instance p1, LH0/i$s;

    .line 104
    .line 105
    invoke-virtual {v0}, LF0/f;->d()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v0}, LF0/f;->a()Ljava/util/Date;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v0}, LF0/f;->e()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v0}, LF0/f;->b()LF0/a;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    invoke-virtual {v0}, LF0/f;->c()I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    invoke-virtual {v0}, LF0/f;->g()I

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    move-object v2, p1

    .line 130
    invoke-direct/range {v2 .. v8}, LH0/i$s;-><init>(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V

    .line 131
    .line 132
    .line 133
    return-object p1

    .line 134
    :cond_9
    :goto_1
    invoke-virtual {p0, v0}, LH0/f;->k(LF0/f;)LH0/i;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-nez p1, :cond_a

    .line 139
    .line 140
    invoke-virtual {p0, v0}, LH0/f;->l(LF0/f;)LH0/i;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-nez p1, :cond_a

    .line 145
    .line 146
    invoke-virtual {p0, v0}, LH0/f;->m(LF0/f;)LH0/i;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    :cond_a
    return-object p1
.end method

.method public b()Z
    .locals 3

    .line 1
    iget-object v0, p0, LH0/f;->f:LT2/a;

    .line 2
    .line 3
    iget-object v1, p0, LH0/f;->a:Ls1/h;

    .line 4
    .line 5
    invoke-interface {v1}, Ls1/h;->z()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, LH0/f$e;

    .line 10
    .line 11
    invoke-direct {v2, p0}, LH0/f$e;-><init>(LH0/f;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, LT2/a;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, LT2/l;->c()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/16 v2, 0xc8

    .line 31
    .line 32
    if-ne v1, v2, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    :goto_0
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/4 v0, 0x0

    .line 41
    :goto_1
    return v0
.end method

.method public final h(LF0/f;)LH0/i;
    .locals 8

    .line 1
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LH0/i$k;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, v1, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 15
    .line 16
    .line 17
    sget-object p1, LH0/f;->i:LF2/n;

    .line 18
    .line 19
    const-string v1, "We didn\'t receive the license key and can\'t inflate the \'Paid license\' plus state. Let\'s provide a \'Free\' plus state"

    .line 20
    .line 21
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance v7, LH0/i$n;

    .line 26
    .line 27
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0, v0}, LH0/f;->r(LF0/d;)LH0/i$m;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {p0, p1}, LH0/f;->j(LF0/f;)LH0/i$l;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {p1}, LF0/f;->c()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-virtual {p1}, LF0/f;->g()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    move-object v0, v7

    .line 52
    invoke-direct/range {v0 .. v6}, LH0/i$n;-><init>(Ljava/lang/String;LH0/i$m;LH0/i$l;IILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-object v7
.end method

.method public final i(LF0/f;)LH0/i;
    .locals 11

    .line 1
    invoke-virtual {p1}, LF0/f;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    return-object v1

    .line 16
    :cond_1
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, LF0/g;->c()LF0/g$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v2, LF0/g$c;->Active:LF0/g$c;

    .line 25
    .line 26
    if-eq v0, v2, :cond_2

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_2
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, LF0/g;->a()LF0/g$b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_3
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 41
    .line 42
    .line 43
    move-result-object v9

    .line 44
    if-nez v9, :cond_4

    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_4
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    if-nez v3, :cond_5

    .line 52
    .line 53
    new-instance v0, LH0/i$k;

    .line 54
    .line 55
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {v0, v1, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, LH0/f;->i:LF2/n;

    .line 63
    .line 64
    const-string v1, "We didn\'t receive the license key and can\'t inflate the \'Paid Subscription\' plus state. Let\'s provide a \'Free\' plus state"

    .line 65
    .line 66
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_5
    new-instance v1, LH0/i$o;

    .line 71
    .line 72
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-virtual {p0, v2}, LH0/f;->t(LF0/d;)LH0/i$r;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {p0, v0}, LH0/f;->s(LF0/g$b;)LH0/i$q;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {p0, p1}, LH0/f;->j(LF0/f;)LH0/i$l;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {p1}, LF0/f;->c()I

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    invoke-virtual {p1}, LF0/f;->g()I

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v10

    .line 100
    move-object v2, v1

    .line 101
    invoke-direct/range {v2 .. v10}, LH0/i$o;-><init>(Ljava/lang/String;LH0/i$r;LH0/i$q;LH0/i$l;IILjava/util/Date;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object v1
.end method

.method public final j(LF0/f;)LH0/i$l;
    .locals 2

    .line 1
    invoke-virtual {p1}, LF0/f;->i()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LH0/i$l$a;->e:LH0/i$l$a;

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, LF0/g;->b()Ljava/util/Date;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-eqz v0, :cond_2

    .line 23
    .line 24
    new-instance v0, LH0/i$l$d;

    .line 25
    .line 26
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, LF0/g;->b()Ljava/util/Date;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {v0, p1}, LH0/i$l$d;-><init>(Ljava/util/Date;)V

    .line 35
    .line 36
    .line 37
    :goto_1
    move-object p1, v0

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_3

    .line 44
    .line 45
    new-instance v0, LH0/i$l$c;

    .line 46
    .line 47
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {v0, p1}, LH0/i$l$c;-><init>(Ljava/util/Date;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    sget-object p1, LH0/i$l$b;->e:LH0/i$l$b;

    .line 56
    .line 57
    sget-object v0, LH0/f;->i:LF2/n;

    .line 58
    .line 59
    const-string v1, "We received a license without expiration. Let\'s call it \'Unknown\'"

    .line 60
    .line 61
    invoke-interface {v0, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_2
    return-object p1
.end method

.method public final k(LF0/f;)LH0/i;
    .locals 2

    .line 1
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LF0/e;->Error:LF0/e;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, LF0/f;->f()LF0/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LF0/c;->Blocked:LF0/c;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    sget-object p1, LH0/i$a;->e:LH0/i$a;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public final l(LF0/f;)LH0/i;
    .locals 9

    .line 1
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LF0/e;->Error:LF0/e;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, LF0/f;->f()LF0/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LF0/c;->Blocked:LF0/c;

    .line 15
    .line 16
    if-ne v0, v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, LF0/f;->l()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    new-instance v0, LH0/i$k;

    .line 38
    .line 39
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, v2, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, LH0/f;->i:LF2/n;

    .line 47
    .line 48
    const-string v1, "We didn\'t receive license type and can\'t inflate \'Blocked license\' plus state. Let\'s provide a \'Free\' state"

    .line 49
    .line 50
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_1
    new-instance v1, LH0/i$b;

    .line 55
    .line 56
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {p0, v0}, LH0/f;->r(LF0/d;)LH0/i$m;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {p0, p1}, LH0/f;->j(LF0/f;)LH0/i$l;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {p1}, LF0/f;->c()I

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    invoke-virtual {p1}, LF0/f;->g()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    move-object v2, v1

    .line 81
    invoke-direct/range {v2 .. v8}, LH0/i$b;-><init>(Ljava/lang/String;LH0/i$m;LH0/i$l;IILjava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_2
    :goto_0
    return-object v2
.end method

.method public final m(LF0/f;)LH0/i;
    .locals 9

    .line 1
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LF0/e;->Error:LF0/e;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, LF0/f;->f()LF0/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LF0/c;->Blocked:LF0/c;

    .line 15
    .line 16
    if-ne v0, v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, LF0/f;->l()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    new-instance v0, LH0/i$k;

    .line 32
    .line 33
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, v2, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 38
    .line 39
    .line 40
    sget-object p1, LH0/f;->i:LF2/n;

    .line 41
    .line 42
    const-string v1, "We didn\'t receive license type and can\'t inflate \'Blocked trial\' plus state. Let\'s provide a \'Free\' state"

    .line 43
    .line 44
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_1
    new-instance v0, LH0/i$c;

    .line 49
    .line 50
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {p1}, LF0/f;->c()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    invoke-virtual {p1}, LF0/f;->g()I

    .line 71
    .line 72
    .line 73
    move-result v8

    .line 74
    move-object v2, v0

    .line 75
    invoke-direct/range {v2 .. v8}, LH0/i$c;-><init>(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V

    .line 76
    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_2
    :goto_0
    return-object v2
.end method

.method public final n(LF0/f;Ljava/lang/String;)LH0/i;
    .locals 8

    .line 1
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LF0/e;->Expired:LF0/e;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LF0/e;->Error:LF0/e;

    .line 15
    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_0
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    if-nez p2, :cond_2

    .line 26
    .line 27
    new-instance p2, LH0/i$k;

    .line 28
    .line 29
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p2, v2, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 34
    .line 35
    .line 36
    sget-object p1, LH0/f;->i:LF2/n;

    .line 37
    .line 38
    const-string v0, "We didn\'t receive the license key and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state"

    .line 39
    .line 40
    invoke-interface {p1, v0}, LF2/n;->warn(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-object p2

    .line 44
    :cond_1
    move-object p2, v0

    .line 45
    :cond_2
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v0, :cond_3

    .line 50
    .line 51
    new-instance p2, LH0/i$k;

    .line 52
    .line 53
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p2, v2, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 58
    .line 59
    .line 60
    sget-object p1, LH0/f;->i:LF2/n;

    .line 61
    .line 62
    const-string v0, "We didn\'t receive the expiration date and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state"

    .line 63
    .line 64
    invoke-interface {p1, v0}, LF2/n;->warn(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-object p2

    .line 68
    :cond_3
    new-instance v0, LH0/i$i;

    .line 69
    .line 70
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p0, v1}, LH0/f;->r(LF0/d;)LH0/i$m;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {p1}, LF0/f;->c()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    invoke-virtual {p1}, LF0/f;->g()I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    invoke-virtual {p0, p1}, LH0/f;->j(LF0/f;)LH0/i$l;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v7

    .line 94
    move-object v1, v0

    .line 95
    move-object v2, p2

    .line 96
    invoke-direct/range {v1 .. v7}, LH0/i$i;-><init>(Ljava/lang/String;LH0/i$m;IILH0/i$l;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    return-object v0
.end method

.method public final o(LF0/f;)LH0/i;
    .locals 8

    .line 1
    invoke-virtual {p1}, LF0/f;->j()LF0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LF0/e;->Expired:LF0/e;

    .line 6
    .line 7
    if-ne v0, v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, LF0/f;->l()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, LH0/i$j;

    .line 17
    .line 18
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p1}, LF0/f;->a()Ljava/util/Date;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {p1}, LF0/f;->c()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    invoke-virtual {p1}, LF0/f;->g()I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    move-object v1, v0

    .line 43
    invoke-direct/range {v1 .. v7}, LH0/i$j;-><init>(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LF0/a;II)V

    .line 44
    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method public final p(LF0/f;)LH0/i;
    .locals 12

    .line 1
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LF0/g;->c()LF0/g$c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    sget-object v2, LF0/g$c;->PastDue:LF0/g$c;

    .line 15
    .line 16
    if-eq v0, v2, :cond_1

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LF0/g;->a()LF0/g$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    new-instance v0, LH0/i$k;

    .line 30
    .line 31
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {v0, v1, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 36
    .line 37
    .line 38
    sget-object p1, LH0/f;->i:LF2/n;

    .line 39
    .line 40
    const-string v1, "We didn\'t receive the subscription duration and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state"

    .line 41
    .line 42
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    invoke-virtual {p1}, LF0/f;->k()LF0/g;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v2}, LF0/g;->b()Ljava/util/Date;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    if-nez v8, :cond_3

    .line 55
    .line 56
    new-instance v0, LH0/i$k;

    .line 57
    .line 58
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {v0, v1, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 63
    .line 64
    .line 65
    sget-object p1, LH0/f;->i:LF2/n;

    .line 66
    .line 67
    const-string v1, "We didn\'t receive the subscription\'s expiration date and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state"

    .line 68
    .line 69
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_3
    invoke-virtual {p1}, LF0/f;->d()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-nez v4, :cond_4

    .line 78
    .line 79
    new-instance v0, LH0/i$k;

    .line 80
    .line 81
    invoke-virtual {p1}, LF0/f;->b()LF0/a;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-direct {v0, v1, p1}, LH0/i$k;-><init>(Ljava/lang/String;LF0/a;)V

    .line 86
    .line 87
    .line 88
    sget-object p1, LH0/f;->i:LF2/n;

    .line 89
    .line 90
    const-string v1, "We didn\'t receive the license key and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state"

    .line 91
    .line 92
    invoke-interface {p1, v1}, LF2/n;->warn(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-object v0

    .line 96
    :cond_4
    new-instance v1, LH0/i$p;

    .line 97
    .line 98
    invoke-virtual {p1}, LF0/f;->h()LF0/d;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {p0, v2}, LH0/f;->t(LF0/d;)LH0/i$r;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-virtual {p1}, LF0/f;->c()I

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    invoke-virtual {p1}, LF0/f;->g()I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-virtual {p0, v0}, LH0/f;->s(LF0/g$b;)LH0/i$q;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    invoke-virtual {p0, p1}, LH0/f;->j(LF0/f;)LH0/i$l;

    .line 119
    .line 120
    .line 121
    move-result-object v10

    .line 122
    invoke-virtual {p1}, LF0/f;->e()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    move-object v3, v1

    .line 127
    invoke-direct/range {v3 .. v11}, LH0/i$p;-><init>(Ljava/lang/String;LH0/i$r;IILjava/util/Date;LH0/i$q;LH0/i$l;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    return-object v1
.end method

.method public final q(Ljava/lang/String;)LF0/f;
    .locals 9

    .line 1
    iget-object v0, p0, LH0/f;->f:LT2/a;

    .line 2
    .line 3
    iget-object v1, p0, LH0/f;->a:Ls1/h;

    .line 4
    .line 5
    invoke-interface {v1}, Ls1/h;->l()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v8, LH0/f$d;

    .line 10
    .line 11
    const/16 v4, 0x7d0

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    move-object v2, v8

    .line 16
    move-object v3, p0

    .line 17
    move-object v5, p1

    .line 18
    invoke-direct/range {v2 .. v7}, LH0/f$d;-><init>(LH0/f;ILjava/lang/String;Ljava/lang/Void;Ljava/lang/Void;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0, v1, v8}, LT2/a;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LT2/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    sget-object v0, LH0/f;->i:LF2/n;

    .line 26
    .line 27
    invoke-static {p1, v0}, LA2/l;->a(LT2/l;LF2/n;)V

    .line 28
    .line 29
    .line 30
    sget-object v0, LF0/f;->u:LF0/f$a;

    .line 31
    .line 32
    iget-object v1, p0, LH0/f;->g:La3/c;

    .line 33
    .line 34
    invoke-static {p1, v0, v1}, LT2/m;->a(LT2/l;La3/a;La3/c;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, LF0/f;

    .line 39
    .line 40
    return-object p1
.end method

.method public final r(LF0/d;)LH0/i$m;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, LH0/f$b;->c:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p1, v0, p1

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eq p1, v0, :cond_5

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p1, v0, :cond_4

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_3

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    if-eq p1, v0, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    sget-object p1, LH0/i$m;->Custom:LH0/i$m;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    sget-object p1, LH0/i$m;->Bonus:LH0/i$m;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    sget-object p1, LH0/i$m;->Beta:LH0/i$m;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    sget-object p1, LH0/i$m;->Standard:LH0/i$m;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_4
    sget-object p1, LH0/i$m;->Family:LH0/i$m;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_5
    sget-object p1, LH0/i$m;->Personal:LH0/i$m;

    .line 44
    .line 45
    :goto_1
    return-object p1
.end method

.method public final s(LF0/g$b;)LH0/i$q;
    .locals 1

    .line 1
    sget-object v0, LH0/f$b;->d:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget-object p1, LH0/i$q;->Yearly:LH0/i$q;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Lm6/l;

    .line 19
    .line 20
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget-object p1, LH0/i$q;->Monthly:LH0/i$q;

    .line 25
    .line 26
    :goto_0
    return-object p1
.end method

.method public final t(LF0/d;)LH0/i$r;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, -0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, LH0/f$b;->c:[I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    aget p1, v0, p1

    .line 12
    .line 13
    :goto_0
    const/4 v0, 0x1

    .line 14
    if-eq p1, v0, :cond_5

    .line 15
    .line 16
    const/4 v0, 0x2

    .line 17
    if-eq p1, v0, :cond_4

    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    if-eq p1, v0, :cond_3

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    if-eq p1, v0, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x5

    .line 26
    if-eq p1, v0, :cond_1

    .line 27
    .line 28
    sget-object p1, LH0/i$r;->Custom:LH0/i$r;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    sget-object p1, LH0/i$r;->Bonus:LH0/i$r;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    sget-object p1, LH0/i$r;->Beta:LH0/i$r;

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_3
    sget-object p1, LH0/i$r;->Standard:LH0/i$r;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_4
    sget-object p1, LH0/i$r;->Family:LH0/i$r;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_5
    sget-object p1, LH0/i$r;->Personal:LH0/i$r;

    .line 44
    .line 45
    :goto_1
    return-object p1
.end method
