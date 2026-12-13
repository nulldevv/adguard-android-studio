.class public final Lcom/adguard/android/management/SupportManager$c$a;
.super Lkotlin/jvm/internal/r;
.source "SupportManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/SupportManager$c;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LT2/h;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LT2/h;",
        "Lm6/E;",
        "a",
        "(LT2/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/SupportManager;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/management/SupportManager$FeedbackType;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Ljava/io/File;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/SupportManager;Ljava/lang/String;Lcom/adguard/android/management/SupportManager$FeedbackType;Ljava/lang/String;Ljava/io/File;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/SupportManager$c$a;->e:Lcom/adguard/android/management/SupportManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/SupportManager$c$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/management/SupportManager$c$a;->j:Lcom/adguard/android/management/SupportManager$FeedbackType;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/management/SupportManager$c$a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/adguard/android/management/SupportManager$c$a;->l:Ljava/io/File;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LT2/h;)V
    .locals 3

    .line 1
    const-string v0, "$this$post"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->e:Lcom/adguard/android/management/SupportManager;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/management/SupportManager;->e(Lcom/adguard/android/management/SupportManager;)Ls1/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ls1/h;->C()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LT2/h;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->e:Lcom/adguard/android/management/SupportManager;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/adguard/android/management/SupportManager;->h(Lcom/adguard/android/management/SupportManager;)LU0/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {v0}, LU0/a;->A0()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "applicationId"

    .line 30
    .line 31
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->e:Lcom/adguard/android/management/SupportManager;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/adguard/android/management/SupportManager;->b(Lcom/adguard/android/management/SupportManager;)Ls1/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v0}, Ls1/a;->c()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string/jumbo v1, "version"

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "email"

    .line 51
    .line 52
    iget-object v1, p0, Lcom/adguard/android/management/SupportManager$c$a;->i:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p1, v0, v1}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->e:Lcom/adguard/android/management/SupportManager;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/adguard/android/management/SupportManager;->f(Lcom/adguard/android/management/SupportManager;)LB4/f;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, LB4/f;->a()LB4/e;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, LB4/e;->c()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const-string v1, "language"

    .line 72
    .line 73
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->j:Lcom/adguard/android/management/SupportManager$FeedbackType;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/adguard/android/management/SupportManager$FeedbackType;->getType()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    const-string/jumbo v1, "subject"

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v1, v0}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v0, "description"

    .line 89
    .line 90
    iget-object v1, p0, Lcom/adguard/android/management/SupportManager$c$a;->k:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {p1, v0, v1}, LT2/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/adguard/android/management/SupportManager$c$a;->l:Ljava/io/File;

    .line 96
    .line 97
    if-eqz v0, :cond_0

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v2, "getName(...)"

    .line 104
    .line 105
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string v2, "getAbsolutePath(...)"

    .line 113
    .line 114
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    const-string v2, "app_logs"

    .line 118
    .line 119
    invoke-virtual {p1, v2, v1, v0}, LT2/h;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :cond_0
    invoke-virtual {p1}, LT2/h;->d()V

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LT2/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/management/SupportManager$c$a;->a(LT2/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
