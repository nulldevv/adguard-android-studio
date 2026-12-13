.class public final Lcom/adguard/android/service/StartOnBootService;
.super Landroid/app/Service;
.source "StartOnBootService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/service/StartOnBootService$a;,
        Lcom/adguard/android/service/StartOnBootService$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0002+,B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J)\u0010\u000c\u001a\u00020\t2\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0003J!\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u0018\u001a\u0004\u0008\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u0018\u001a\u0004\u0008\"\u0010#R\u001b\u0010\'\u001a\u00020%8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0018\u001a\u0004\u0008\u001d\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010)\u00a8\u0006-"
    }
    d2 = {
        "Lcom/adguard/android/service/StartOnBootService;",
        "Landroid/app/Service;",
        "<init>",
        "()V",
        "Landroid/content/Intent;",
        "intent",
        "Landroid/os/IBinder;",
        "onBind",
        "(Landroid/content/Intent;)Landroid/os/IBinder;",
        "",
        "flags",
        "startId",
        "onStartCommand",
        "(Landroid/content/Intent;II)I",
        "Le7/E;",
        "m",
        "l",
        "Lkotlin/Function2;",
        "LJ4/a;",
        "Landroid/content/Context;",
        "k",
        "()Lkotlin/jvm/functions/Function2;",
        "LG0/c;",
        "e",
        "Le7/g;",
        "h",
        "()LG0/c;",
        "notificationManager",
        "Lm3/e;",
        "i",
        "g",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "j",
        "()Lm3/N;",
        "threading",
        "Lm3/L;",
        "()Lm3/L;",
        "singleThread",
        "",
        "Z",
        "started",
        "a",
        "b",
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
.field public static final m:Lcom/adguard/android/service/StartOnBootService$a;


# instance fields
.field public final e:Le7/g;

.field public final i:Le7/g;

.field public final j:Le7/g;

.field public final k:Le7/g;

.field public l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/service/StartOnBootService$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/service/StartOnBootService$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/service/StartOnBootService$g;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/service/StartOnBootService$g;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->e:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/service/StartOnBootService$h;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/service/StartOnBootService$h;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->i:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/service/StartOnBootService$i;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/service/StartOnBootService$i;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->j:Le7/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/service/StartOnBootService$f;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/adguard/android/service/StartOnBootService$f;-><init>(Lcom/adguard/android/service/StartOnBootService;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->k:Le7/g;

    .line 50
    .line 51
    return-void
.end method

.method public static final synthetic a(Lcom/adguard/android/service/StartOnBootService;)Lm3/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->g()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Lcom/adguard/android/service/StartOnBootService;)LG0/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->h()LG0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic c(Lcom/adguard/android/service/StartOnBootService;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/service/StartOnBootService;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic d(Lcom/adguard/android/service/StartOnBootService;)Lm3/N;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->j()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/service/StartOnBootService;)Lkotlin/jvm/functions/Function2;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->k()Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/service/StartOnBootService;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/service/StartOnBootService;->l:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final g()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->i:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final h()LG0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->e:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG0/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i()Lm3/L;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/L;

    .line 8
    .line 9
    return-object v0
.end method

.method public final j()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/service/StartOnBootService;->j:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public final k()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "LJ4/a;",
            "Landroid/content/Context;",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/service/StartOnBootService$c;->e:Lcom/adguard/android/service/StartOnBootService$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->i()Lm3/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/adguard/android/service/StartOnBootService$d;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/adguard/android/service/StartOnBootService$d;-><init>(Lcom/adguard/android/service/StartOnBootService;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final m()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->i()Lm3/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/adguard/android/service/StartOnBootService$e;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/adguard/android/service/StartOnBootService$e;-><init>(Lcom/adguard/android/service/StartOnBootService;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 4

    .line 1
    sget-object p2, LW3/f;->a:LW3/f;

    .line 2
    .line 3
    invoke-static {p0}, LG2/c;->a(Landroid/content/Context;)LW3/e;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p2, p3}, LW3/f;->g(LW3/e;)Lm3/s;

    .line 8
    .line 9
    .line 10
    sget-object p2, Lcom/adguard/android/service/StartOnBootService;->m:Lcom/adguard/android/service/StartOnBootService$a;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/adguard/android/service/StartOnBootService$a;->n(Lcom/adguard/android/service/StartOnBootService$a;)LC3/a;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    const/4 v0, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v1, v0

    .line 25
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v3, "StartOnBootService got an action "

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p3, v1}, LC3/a;->info(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    if-eqz p1, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move-object p3, v0

    .line 53
    :goto_1
    invoke-static {p2}, Lcom/adguard/android/service/StartOnBootService$a;->l(Lcom/adguard/android/service/StartOnBootService$a;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {p3, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->l()V

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-static {p2}, Lcom/adguard/android/service/StartOnBootService$a;->m(Lcom/adguard/android/service/StartOnBootService$a;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {p3, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    if-eqz p3, :cond_3

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->m()V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    invoke-static {p2}, Lcom/adguard/android/service/StartOnBootService$a;->n(Lcom/adguard/android/service/StartOnBootService$a;)LC3/a;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    if-eqz p1, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    :cond_4
    new-instance p3, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v1, "Received intent "

    .line 97
    .line 98
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    const-string p1, " with unknown action: "

    .line 105
    .line 106
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p2, p1}, LC3/a;->info(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/adguard/android/service/StartOnBootService;->m()V

    .line 120
    .line 121
    .line 122
    :goto_2
    const/4 p1, 0x2

    .line 123
    return p1
.end method
