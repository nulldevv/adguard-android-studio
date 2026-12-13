.class public final Lcom/adguard/android/service/protectionstate/b;
.super Ljava/lang/Object;
.source "ProtectionStateServiceSupporter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/protectionstate/b$g;,
        Lcom/adguard/android/service/protectionstate/b$h;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u0000 C2\u00020\u0001:\u0001;B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001cH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u001a\u00104\u001a\u00020/8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00086\u00107\u001a\u0004\u00088\u00109R\u0014\u0010<\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u00101R\u0018\u0010?\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0016\u0010B\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006D"
    }
    d2 = {
        "Lcom/adguard/android/service/protectionstate/b;",
        "",
        "Landroid/content/Context;",
        "context",
        "LC0/d;",
        "outboundProxyManager",
        "LU0/a;",
        "settingsManager",
        "Li0/c;",
        "integrationManager",
        "Lp2/e;",
        "bus",
        "Lp2/M;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LC0/d;LU0/a;Li0/c;Lp2/e;Lp2/M;)V",
        "LN0/i;",
        "info",
        "Lm6/E;",
        "q",
        "(LN0/i;)V",
        "Li0/c$b;",
        "event",
        "p",
        "(Li0/c$b;)V",
        "La1/a$a;",
        "n",
        "(La1/a$a;)V",
        "Li0/c$a;",
        "o",
        "(Li0/c$a;)V",
        "Lh3/b;",
        "r",
        "(Lh3/b;)V",
        "k",
        "()V",
        "Lcom/adguard/android/service/protectionstate/c;",
        "s",
        "(LN0/i;)Lcom/adguard/android/service/protectionstate/c;",
        "a",
        "Landroid/content/Context;",
        "b",
        "LC0/d;",
        "c",
        "LU0/a;",
        "d",
        "Li0/c;",
        "Lp2/K;",
        "e",
        "Lp2/K;",
        "m",
        "()Lp2/K;",
        "singleThread",
        "Lcom/adguard/android/service/protectionstate/a;",
        "f",
        "Lcom/adguard/android/service/protectionstate/a;",
        "l",
        "()Lcom/adguard/android/service/protectionstate/a;",
        "pausedTimerEventTracker",
        "g",
        "singleThreadToApplyChanges",
        "h",
        "La1/a$a;",
        "dataChangedEvent",
        "i",
        "Lcom/adguard/android/service/protectionstate/c;",
        "currentServiceState",
        "j",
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
.field public static final j:Lcom/adguard/android/service/protectionstate/b$g;

.field public static final k:LF2/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LC0/d;

.field public final c:LU0/a;

.field public final d:Li0/c;

.field public final e:Lp2/K;

.field public final f:Lcom/adguard/android/service/protectionstate/a;

.field public final g:Lp2/K;

.field public h:La1/a$a;

.field public i:Lcom/adguard/android/service/protectionstate/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/protectionstate/b$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/protectionstate/b$g;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/protectionstate/b;->j:Lcom/adguard/android/service/protectionstate/b$g;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/service/protectionstate/b;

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
    sput-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LC0/d;LU0/a;Li0/c;Lp2/e;Lp2/M;)V
    .locals 14

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    move-object/from16 v5, p6

    .line 10
    .line 11
    const-string v6, "context"

    .line 12
    .line 13
    invoke-static {p1, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v6, "outboundProxyManager"

    .line 17
    .line 18
    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v6, "settingsManager"

    .line 22
    .line 23
    invoke-static {v3, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v6, "integrationManager"

    .line 27
    .line 28
    invoke-static {v4, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v6, "bus"

    .line 32
    .line 33
    move-object/from16 v13, p5

    .line 34
    .line 35
    invoke-static {v13, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string/jumbo v6, "threading"

    .line 39
    .line 40
    .line 41
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->a:Landroid/content/Context;

    .line 48
    .line 49
    iput-object v2, v0, Lcom/adguard/android/service/protectionstate/b;->b:LC0/d;

    .line 50
    .line 51
    iput-object v3, v0, Lcom/adguard/android/service/protectionstate/b;->c:LU0/a;

    .line 52
    .line 53
    iput-object v4, v0, Lcom/adguard/android/service/protectionstate/b;->d:Li0/c;

    .line 54
    .line 55
    const-string v1, "protection-state-foreground-service"

    .line 56
    .line 57
    invoke-interface {v5, v1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->e:Lp2/K;

    .line 62
    .line 63
    new-instance v1, Lcom/adguard/android/service/protectionstate/a;

    .line 64
    .line 65
    invoke-direct {v1}, Lcom/adguard/android/service/protectionstate/a;-><init>()V

    .line 66
    .line 67
    .line 68
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->f:Lcom/adguard/android/service/protectionstate/a;

    .line 69
    .line 70
    const-string v1, "protection-state-service-supporter"

    .line 71
    .line 72
    invoke-interface {v5, v1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 77
    .line 78
    sget-object v2, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 79
    .line 80
    iput-object v2, v0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 81
    .line 82
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$a;

    .line 83
    .line 84
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$a;-><init>(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const-class v2, LN0/i;

    .line 88
    .line 89
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    const/4 v9, 0x0

    .line 94
    const/4 v10, 0x0

    .line 95
    const/4 v11, 0x1

    .line 96
    move-object/from16 v7, p5

    .line 97
    .line 98
    invoke-interface/range {v7 .. v12}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 99
    .line 100
    .line 101
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$b;

    .line 102
    .line 103
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$b;-><init>(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    const-class v2, Li0/c$b;

    .line 107
    .line 108
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    invoke-interface/range {v7 .. v12}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 113
    .line 114
    .line 115
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$c;

    .line 116
    .line 117
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$c;-><init>(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    const-class v2, La1/a$a;

    .line 121
    .line 122
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    invoke-interface/range {v7 .. v12}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 127
    .line 128
    .line 129
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$d;

    .line 130
    .line 131
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$d;-><init>(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    const-class v2, Li0/c$a;

    .line 135
    .line 136
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-interface/range {v7 .. v12}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 141
    .line 142
    .line 143
    new-instance v2, Lcom/adguard/android/service/protectionstate/b$e;

    .line 144
    .line 145
    invoke-direct {v2, p0}, Lcom/adguard/android/service/protectionstate/b$e;-><init>(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    const-class v3, Lh3/b;

    .line 149
    .line 150
    invoke-static {v3}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    const/4 v4, 0x0

    .line 155
    const/4 v5, 0x0

    .line 156
    const/4 v6, 0x1

    .line 157
    move-object/from16 p1, p5

    .line 158
    .line 159
    move-object/from16 p2, v3

    .line 160
    .line 161
    move/from16 p3, v4

    .line 162
    .line 163
    move/from16 p4, v5

    .line 164
    .line 165
    move/from16 p5, v6

    .line 166
    .line 167
    move-object/from16 p6, v2

    .line 168
    .line 169
    invoke-interface/range {p1 .. p6}, Lp2/e;->c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a;

    .line 170
    .line 171
    .line 172
    sget-object v2, Lcom/adguard/android/service/protectionstate/b$f;->e:Lcom/adguard/android/service/protectionstate/b$f;

    .line 173
    .line 174
    invoke-interface {v1, v2}, Lp2/O;->a(LB6/a;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/protectionstate/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/protectionstate/b;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b()LF2/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LF2/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Lcom/adguard/android/service/protectionstate/b;La1/a$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->n(La1/a$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/android/service/protectionstate/b;Li0/c$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->o(Li0/c$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/android/service/protectionstate/b;Li0/c$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->p(Li0/c$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/android/service/protectionstate/b;LN0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->q(LN0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/service/protectionstate/b;Lh3/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->r(Lh3/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/android/service/protectionstate/b;Lcom/adguard/android/service/protectionstate/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/service/protectionstate/b;La1/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->h:La1/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/android/service/protectionstate/b;LN0/i;)Lcom/adguard/android/service/protectionstate/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->s(LN0/i;)Lcom/adguard/android/service/protectionstate/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final k()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->c:LU0/a;

    .line 2
    .line 3
    invoke-interface {v0}, LU0/a;->e1()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LF2/n;

    .line 10
    .line 11
    const-string v1, "The application is not configured, so we don\'t need to start the service"

    .line 12
    .line 13
    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->d:Li0/c;

    .line 18
    .line 19
    invoke-interface {v0}, Li0/c;->u1()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->b:LC0/d;

    .line 24
    .line 25
    invoke-interface {v0}, LC0/d;->E0()LC0/c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, LC0/c;->f()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    xor-int/lit8 v2, v7, 0x1

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    move-object v5, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object v5, v1

    .line 45
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->b:LC0/d;

    .line 46
    .line 47
    invoke-interface {v0}, LC0/d;->s()Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 52
    .line 53
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 54
    .line 55
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 63
    .line 64
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 72
    .line 73
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 81
    .line 82
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    instance-of v1, v0, Lcom/adguard/android/service/protectionstate/c$e;

    .line 90
    .line 91
    if-eqz v1, :cond_6

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_6
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 95
    .line 96
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_7

    .line 101
    .line 102
    :goto_1
    sget-object v1, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 103
    .line 104
    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/b;->a:Landroid/content/Context;

    .line 105
    .line 106
    iget-object v3, p0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 107
    .line 108
    iget-object v4, p0, Lcom/adguard/android/service/protectionstate/b;->h:La1/a$a;

    .line 109
    .line 110
    invoke-virtual/range {v1 .. v7}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->s(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;La1/a$a;Ljava/lang/String;ZZ)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 115
    .line 116
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_8

    .line 121
    .line 122
    sget-object v0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 123
    .line 124
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/b;->a:Landroid/content/Context;

    .line 125
    .line 126
    iget-object v2, p0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 127
    .line 128
    invoke-virtual {v0, v1, v2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->t(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V

    .line 129
    .line 130
    .line 131
    :cond_8
    :goto_2
    return-void
.end method

.method public final l()Lcom/adguard/android/service/protectionstate/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->f:Lcom/adguard/android/service/protectionstate/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final m()Lp2/K;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->e:Lp2/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(La1/a$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/protectionstate/b$i;-><init>(Lcom/adguard/android/service/protectionstate/b;La1/a$a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o(Li0/c$a;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/service/protectionstate/b$j;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/adguard/android/service/protectionstate/b$j;-><init>(Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(Li0/c$b;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/service/protectionstate/b$k;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/adguard/android/service/protectionstate/b$k;-><init>(Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q(LN0/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$l;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/service/protectionstate/b$l;-><init>(LN0/i;Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r(Lh3/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lp2/K;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$m;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/service/protectionstate/b$m;-><init>(Lh3/b;Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lp2/O;->a(LB6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(LN0/i;)Lcom/adguard/android/service/protectionstate/c;
    .locals 2

    .line 1
    invoke-virtual {p1}, LN0/i;->f()LN0/i$d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/adguard/android/service/protectionstate/b$h;->a:[I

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
    if-eq v0, v1, :cond_6

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_5

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_4

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    if-eq v0, v1, :cond_3

    .line 24
    .line 25
    const/4 v1, 0x5

    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, LN0/i;->e()LN0/i$c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1}, LN0/i;->c()LN0/i$b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v1, LN0/i$b;->VpnServiceRevoked:LN0/i$b;

    .line 37
    .line 38
    if-ne p1, v1, :cond_0

    .line 39
    .line 40
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$d;->e:Lcom/adguard/android/service/protectionstate/c$d;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    instance-of p1, v0, LN0/i$c$e;

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    new-instance p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 48
    .line 49
    check-cast v0, LN0/i$c$e;

    .line 50
    .line 51
    invoke-virtual {v0}, LN0/i$c$e;->a()Lcom/adguard/android/management/protection/PauseDuration;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p1, v0}, Lcom/adguard/android/service/protectionstate/c$e;-><init>(Lcom/adguard/android/management/protection/PauseDuration;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$c;->e:Lcom/adguard/android/service/protectionstate/c$c;

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    new-instance p1, Lm6/l;

    .line 63
    .line 64
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_3
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_4
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$f;->e:Lcom/adguard/android/service/protectionstate/c$f;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$g;->e:Lcom/adguard/android/service/protectionstate/c$g;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_6
    sget-object p1, Lcom/adguard/android/service/protectionstate/c$h;->e:Lcom/adguard/android/service/protectionstate/c$h;

    .line 78
    .line 79
    :goto_0
    return-object p1
.end method
