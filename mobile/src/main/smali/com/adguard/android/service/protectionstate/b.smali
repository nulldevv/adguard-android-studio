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
        "LI0/d;",
        "outboundProxyManager",
        "La1/a;",
        "settingsManager",
        "Ln0/b;",
        "integrationManager",
        "Lm3/e;",
        "bus",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LI0/d;La1/a;Ln0/b;Lm3/e;Lm3/N;)V",
        "LT0/i;",
        "info",
        "Le7/E;",
        "q",
        "(LT0/i;)V",
        "Ln0/b$b;",
        "event",
        "p",
        "(Ln0/b$b;)V",
        "Lg1/a$a;",
        "n",
        "(Lg1/a$a;)V",
        "Ln0/b$a;",
        "o",
        "(Ln0/b$a;)V",
        "Le4/b;",
        "r",
        "(Le4/b;)V",
        "k",
        "()V",
        "Lcom/adguard/android/service/protectionstate/c;",
        "s",
        "(LT0/i;)Lcom/adguard/android/service/protectionstate/c;",
        "a",
        "Landroid/content/Context;",
        "b",
        "LI0/d;",
        "c",
        "La1/a;",
        "d",
        "Ln0/b;",
        "Lm3/L;",
        "e",
        "Lm3/L;",
        "m",
        "()Lm3/L;",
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
        "Lg1/a$a;",
        "dataChangedEvent",
        "i",
        "Lcom/adguard/android/service/protectionstate/c;",
        "currentServiceState",
        "j",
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
.field public static final j:Lcom/adguard/android/service/protectionstate/b$g;

.field public static final k:LC3/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LI0/d;

.field public final c:La1/a;

.field public final d:Ln0/b;

.field public final e:Lm3/L;

.field public final f:Lcom/adguard/android/service/protectionstate/a;

.field public final g:Lm3/L;

.field public h:Lg1/a$a;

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
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/service/protectionstate/b;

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
    sput-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LI0/d;La1/a;Ln0/b;Lm3/e;Lm3/N;)V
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
    invoke-static {p1, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v6, "outboundProxyManager"

    .line 17
    .line 18
    invoke-static {v2, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v6, "settingsManager"

    .line 22
    .line 23
    invoke-static {v3, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v6, "integrationManager"

    .line 27
    .line 28
    invoke-static {v4, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v6, "bus"

    .line 32
    .line 33
    move-object/from16 v13, p5

    .line 34
    .line 35
    invoke-static {v13, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v6, "threading"

    .line 39
    .line 40
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->a:Landroid/content/Context;

    .line 47
    .line 48
    iput-object v2, v0, Lcom/adguard/android/service/protectionstate/b;->b:LI0/d;

    .line 49
    .line 50
    iput-object v3, v0, Lcom/adguard/android/service/protectionstate/b;->c:La1/a;

    .line 51
    .line 52
    iput-object v4, v0, Lcom/adguard/android/service/protectionstate/b;->d:Ln0/b;

    .line 53
    .line 54
    const-string v1, "protection-state-foreground-service"

    .line 55
    .line 56
    invoke-interface {v5, v1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->e:Lm3/L;

    .line 61
    .line 62
    new-instance v1, Lcom/adguard/android/service/protectionstate/a;

    .line 63
    .line 64
    invoke-direct {v1}, Lcom/adguard/android/service/protectionstate/a;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->f:Lcom/adguard/android/service/protectionstate/a;

    .line 68
    .line 69
    const-string v1, "protection-state-service-supporter"

    .line 70
    .line 71
    invoke-interface {v5, v1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v1, v0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 76
    .line 77
    sget-object v2, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 78
    .line 79
    iput-object v2, v0, Lcom/adguard/android/service/protectionstate/b;->i:Lcom/adguard/android/service/protectionstate/c;

    .line 80
    .line 81
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$a;

    .line 82
    .line 83
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$a;-><init>(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    const-class v2, LT0/i;

    .line 87
    .line 88
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    const/4 v9, 0x0

    .line 93
    const/4 v10, 0x0

    .line 94
    const/4 v11, 0x1

    .line 95
    move-object/from16 v7, p5

    .line 96
    .line 97
    invoke-interface/range {v7 .. v12}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 98
    .line 99
    .line 100
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$b;

    .line 101
    .line 102
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$b;-><init>(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    const-class v2, Ln0/b$b;

    .line 106
    .line 107
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    invoke-interface/range {v7 .. v12}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 112
    .line 113
    .line 114
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$c;

    .line 115
    .line 116
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$c;-><init>(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    const-class v2, Lg1/a$a;

    .line 120
    .line 121
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 122
    .line 123
    .line 124
    move-result-object v8

    .line 125
    invoke-interface/range {v7 .. v12}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 126
    .line 127
    .line 128
    new-instance v12, Lcom/adguard/android/service/protectionstate/b$d;

    .line 129
    .line 130
    invoke-direct {v12, p0}, Lcom/adguard/android/service/protectionstate/b$d;-><init>(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const-class v2, Ln0/b$a;

    .line 134
    .line 135
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-interface/range {v7 .. v12}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 140
    .line 141
    .line 142
    new-instance v2, Lcom/adguard/android/service/protectionstate/b$e;

    .line 143
    .line 144
    invoke-direct {v2, p0}, Lcom/adguard/android/service/protectionstate/b$e;-><init>(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    const-class v3, Le4/b;

    .line 148
    .line 149
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    const/4 v4, 0x0

    .line 154
    const/4 v5, 0x0

    .line 155
    const/4 v6, 0x1

    .line 156
    move-object/from16 p1, p5

    .line 157
    .line 158
    move-object/from16 p2, v3

    .line 159
    .line 160
    move/from16 p3, v4

    .line 161
    .line 162
    move/from16 p4, v5

    .line 163
    .line 164
    move/from16 p5, v6

    .line 165
    .line 166
    move-object/from16 p6, v2

    .line 167
    .line 168
    invoke-interface/range {p1 .. p6}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 169
    .line 170
    .line 171
    sget-object v2, Lcom/adguard/android/service/protectionstate/b$f;->e:Lcom/adguard/android/service/protectionstate/b$f;

    .line 172
    .line 173
    invoke-interface {v1, v2}, Lm3/P;->d(Lt7/a;)V

    .line 174
    .line 175
    .line 176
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

.method public static final synthetic b()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic c(Lcom/adguard/android/service/protectionstate/b;Lg1/a$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->n(Lg1/a$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic d(Lcom/adguard/android/service/protectionstate/b;Ln0/b$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->o(Ln0/b$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/android/service/protectionstate/b;Ln0/b$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->p(Ln0/b$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic f(Lcom/adguard/android/service/protectionstate/b;LT0/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->q(LT0/i;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic g(Lcom/adguard/android/service/protectionstate/b;Le4/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->r(Le4/b;)V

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

.method public static final synthetic i(Lcom/adguard/android/service/protectionstate/b;Lg1/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->h:Lg1/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/android/service/protectionstate/b;LT0/i;)Lcom/adguard/android/service/protectionstate/c;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/service/protectionstate/b;->s(LT0/i;)Lcom/adguard/android/service/protectionstate/c;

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
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->c:La1/a;

    .line 2
    .line 3
    invoke-interface {v0}, La1/a;->r7()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/adguard/android/service/protectionstate/b;->k:LC3/n;

    .line 10
    .line 11
    const-string v1, "The application is not configured, so we don\'t need to start the service"

    .line 12
    .line 13
    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->d:Ln0/b;

    .line 18
    .line 19
    invoke-interface {v0}, Ln0/b;->A8()Z

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->b:LI0/d;

    .line 24
    .line 25
    invoke-interface {v0}, LI0/d;->h5()LI0/c;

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
    invoke-virtual {v0}, LI0/c;->f()Ljava/lang/String;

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
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->b:LI0/d;

    .line 46
    .line 47
    invoke-interface {v0}, LI0/d;->f0()Z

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    iget-object v4, p0, Lcom/adguard/android/service/protectionstate/b;->h:Lg1/a$a;

    .line 109
    .line 110
    invoke-virtual/range {v1 .. v7}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->s(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Ljava/lang/String;ZZ)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_7
    sget-object v1, Lcom/adguard/android/service/protectionstate/c$i;->e:Lcom/adguard/android/service/protectionstate/c$i;

    .line 115
    .line 116
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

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

.method public final m()Lm3/L;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->e:Lm3/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public final n(Lg1/a$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$i;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/service/protectionstate/b$i;-><init>(Lcom/adguard/android/service/protectionstate/b;Lg1/a$a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final o(Ln0/b$a;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/service/protectionstate/b$j;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/adguard/android/service/protectionstate/b$j;-><init>(Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final p(Ln0/b$b;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/service/protectionstate/b$k;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/adguard/android/service/protectionstate/b$k;-><init>(Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final q(LT0/i;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$l;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/service/protectionstate/b$l;-><init>(LT0/i;Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r(Le4/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/b;->g:Lm3/L;

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/service/protectionstate/b$m;

    .line 4
    .line 5
    invoke-direct {v1, p1, p0}, Lcom/adguard/android/service/protectionstate/b$m;-><init>(Le4/b;Lcom/adguard/android/service/protectionstate/b;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s(LT0/i;)Lcom/adguard/android/service/protectionstate/c;
    .locals 2

    .line 1
    invoke-virtual {p1}, LT0/i;->f()LT0/i$d;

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
    invoke-virtual {p1}, LT0/i;->e()LT0/i$c;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1}, LT0/i;->c()LT0/i$b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v1, LT0/i$b;->VpnServiceRevoked:LT0/i$b;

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
    instance-of p1, v0, LT0/i$c$e;

    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    new-instance p1, Lcom/adguard/android/service/protectionstate/c$e;

    .line 48
    .line 49
    check-cast v0, LT0/i$c$e;

    .line 50
    .line 51
    invoke-virtual {v0}, LT0/i$c$e;->b()Lcom/adguard/android/management/protection/PauseDuration;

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
    new-instance p1, Le7/l;

    .line 63
    .line 64
    invoke-direct {p1}, Le7/l;-><init>()V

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
