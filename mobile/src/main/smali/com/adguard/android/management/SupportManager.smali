.class public final Lcom/adguard/android/management/SupportManager;
.super Ljava/lang/Object;
.source "SupportManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/management/SupportManager$a;,
        Lcom/adguard/android/management/SupportManager$FeedbackType;,
        Lcom/adguard/android/management/SupportManager$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008!\u0018\u0000 <2\u00020\u0001:\u0003\"?&BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008 \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u00106R(\u0010;\u001a\u0004\u0018\u00010\u00182\u0008\u00107\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00084\u00108\"\u0004\u00089\u0010:R(\u0010>\u001a\u0004\u0018\u00010\u00182\u0008\u00107\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u00108\"\u0004\u0008=\u0010:\u00a8\u0006@"
    }
    d2 = {
        "Lcom/adguard/android/management/SupportManager;",
        "",
        "Landroid/content/Context;",
        "context",
        "LD1/h;",
        "links",
        "LA1/g;",
        "supportFeedback",
        "La1/a;",
        "settingsManager",
        "Lq0/a;",
        "logDataManager",
        "LD1/a;",
        "configurations",
        "LF5/f;",
        "localization",
        "Lm3/e;",
        "bus",
        "LQ3/a;",
        "httpClient",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Landroid/content/Context;LD1/h;LA1/g;La1/a;Lq0/a;LD1/a;LF5/f;Lm3/e;LQ3/a;Lm3/N;)V",
        "",
        "email",
        "message",
        "",
        "sendDebugInfo",
        "Lcom/adguard/android/management/SupportManager$FeedbackType;",
        "feedbackType",
        "Le7/E;",
        "l",
        "(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V",
        "a",
        "Landroid/content/Context;",
        "j",
        "()Landroid/content/Context;",
        "b",
        "LD1/h;",
        "c",
        "LA1/g;",
        "d",
        "La1/a;",
        "e",
        "Lq0/a;",
        "f",
        "LD1/a;",
        "g",
        "LF5/f;",
        "h",
        "Lm3/e;",
        "i",
        "LQ3/a;",
        "Lm3/N;",
        "value",
        "()Ljava/lang/String;",
        "m",
        "(Ljava/lang/String;)V",
        "bugReport",
        "k",
        "n",
        "featureRequest",
        "FeedbackType",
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
.field public static final k:Lcom/adguard/android/management/SupportManager$a;

.field public static final l:LC3/n;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LD1/h;

.field public final c:LA1/g;

.field public final d:La1/a;

.field public final e:Lq0/a;

.field public final f:LD1/a;

.field public final g:LF5/f;

.field public final h:Lm3/e;

.field public final i:LQ3/a;

.field public final j:Lm3/N;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/management/SupportManager$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/management/SupportManager$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/management/SupportManager;->k:Lcom/adguard/android/management/SupportManager$a;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/android/management/SupportManager;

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
    sput-object v0, Lcom/adguard/android/management/SupportManager;->l:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LD1/h;LA1/g;La1/a;Lq0/a;LD1/a;LF5/f;Lm3/e;LQ3/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "links"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "supportFeedback"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "settingsManager"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "logDataManager"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "configurations"

    .line 27
    .line 28
    invoke-static {p6, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "localization"

    .line 32
    .line 33
    invoke-static {p7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "bus"

    .line 37
    .line 38
    invoke-static {p8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v0, "httpClient"

    .line 42
    .line 43
    invoke-static {p9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "threading"

    .line 47
    .line 48
    invoke-static {p10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/adguard/android/management/SupportManager;->a:Landroid/content/Context;

    .line 55
    .line 56
    iput-object p2, p0, Lcom/adguard/android/management/SupportManager;->b:LD1/h;

    .line 57
    .line 58
    iput-object p3, p0, Lcom/adguard/android/management/SupportManager;->c:LA1/g;

    .line 59
    .line 60
    iput-object p4, p0, Lcom/adguard/android/management/SupportManager;->d:La1/a;

    .line 61
    .line 62
    iput-object p5, p0, Lcom/adguard/android/management/SupportManager;->e:Lq0/a;

    .line 63
    .line 64
    iput-object p6, p0, Lcom/adguard/android/management/SupportManager;->f:LD1/a;

    .line 65
    .line 66
    iput-object p7, p0, Lcom/adguard/android/management/SupportManager;->g:LF5/f;

    .line 67
    .line 68
    iput-object p8, p0, Lcom/adguard/android/management/SupportManager;->h:Lm3/e;

    .line 69
    .line 70
    iput-object p9, p0, Lcom/adguard/android/management/SupportManager;->i:LQ3/a;

    .line 71
    .line 72
    iput-object p10, p0, Lcom/adguard/android/management/SupportManager;->j:Lm3/N;

    .line 73
    .line 74
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/management/SupportManager;)Lm3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->h:Lm3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lcom/adguard/android/management/SupportManager;)LD1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->f:LD1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic c(Lcom/adguard/android/management/SupportManager;)LQ3/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->i:LQ3/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d()LC3/n;
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/android/management/SupportManager;->l:LC3/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic e(Lcom/adguard/android/management/SupportManager;)LD1/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->b:LD1/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/management/SupportManager;)LF5/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->g:LF5/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lcom/adguard/android/management/SupportManager;)Lq0/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->e:Lq0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/management/SupportManager;)La1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/management/SupportManager;->d:La1/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->c:LA1/g;

    .line 2
    .line 3
    invoke-interface {v0}, LA1/g;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final j()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->c:LA1/g;

    .line 2
    .line 3
    invoke-interface {v0}, LA1/g;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V
    .locals 9

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, "email"

    .line 5
    .line 6
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v3, "message"

    .line 10
    .line 11
    invoke-static {p2, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "feedbackType"

    .line 15
    .line 16
    invoke-static {p4, v3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LL/a;->getEntries()Lm7/a;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-static {v3}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sget-object v4, LL/a;->Filters:LL/a;

    .line 28
    .line 29
    invoke-static {v3, v4}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    sget-object v4, LL/a;->LicenseInfo:LL/a;

    .line 34
    .line 35
    invoke-static {v3, v4}, Lf7/q;->E0(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Lf7/q;->d1(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-eqz p3, :cond_0

    .line 44
    .line 45
    new-instance v4, Lq0/a$h$g;

    .line 46
    .line 47
    invoke-direct {v4, v3}, Lq0/a$h$g;-><init>(Ljava/util/Set;)V

    .line 48
    .line 49
    .line 50
    const/4 v3, 0x6

    .line 51
    new-array v3, v3, [Lq0/a$h;

    .line 52
    .line 53
    sget-object v5, Lq0/a$h$e;->a:Lq0/a$h$e;

    .line 54
    .line 55
    aput-object v5, v3, v2

    .line 56
    .line 57
    sget-object v2, Lq0/a$h$i;->a:Lq0/a$h$i;

    .line 58
    .line 59
    aput-object v2, v3, v1

    .line 60
    .line 61
    sget-object v1, Lq0/a$h$h;->a:Lq0/a$h$h;

    .line 62
    .line 63
    aput-object v1, v3, v0

    .line 64
    .line 65
    sget-object v0, Lq0/a$h$d;->a:Lq0/a$h$d;

    .line 66
    .line 67
    const/4 v1, 0x3

    .line 68
    aput-object v0, v3, v1

    .line 69
    .line 70
    sget-object v0, Lq0/a$h$a;->a:Lq0/a$h$a;

    .line 71
    .line 72
    const/4 v1, 0x4

    .line 73
    aput-object v0, v3, v1

    .line 74
    .line 75
    const/4 v0, 0x5

    .line 76
    aput-object v4, v3, v0

    .line 77
    .line 78
    invoke-static {v3}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_0
    move-object v4, v0

    .line 83
    goto :goto_1

    .line 84
    :cond_0
    new-instance v4, Lq0/a$h$g;

    .line 85
    .line 86
    invoke-direct {v4, v3}, Lq0/a$h$g;-><init>(Ljava/util/Set;)V

    .line 87
    .line 88
    .line 89
    new-array v0, v0, [Lq0/a$h;

    .line 90
    .line 91
    sget-object v3, Lq0/a$h$i;->a:Lq0/a$h$i;

    .line 92
    .line 93
    aput-object v3, v0, v2

    .line 94
    .line 95
    aput-object v4, v0, v1

    .line 96
    .line 97
    invoke-static {v0}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_0

    .line 102
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->j:Lm3/N;

    .line 103
    .line 104
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v8, Lcom/adguard/android/management/SupportManager$c;

    .line 109
    .line 110
    move-object v1, v8

    .line 111
    move-object v2, p0

    .line 112
    move v3, p3

    .line 113
    move-object v5, p1

    .line 114
    move-object v6, p4

    .line 115
    move-object v7, p2

    .line 116
    invoke-direct/range {v1 .. v7}, Lcom/adguard/android/management/SupportManager$c;-><init>(Lcom/adguard/android/management/SupportManager;ZLjava/util/Set;Ljava/lang/String;Lcom/adguard/android/management/SupportManager$FeedbackType;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v0, v8}, Lm3/P;->d(Lt7/a;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public final m(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->c:LA1/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LA1/g;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager;->c:LA1/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LA1/g;->c(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
