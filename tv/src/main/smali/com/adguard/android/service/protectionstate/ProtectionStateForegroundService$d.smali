.class public final Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;
.super Lkotlin/jvm/internal/r;
.source "ProtectionStateForegroundService.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->k(LJ3/a;Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "LK3/a;",
        "Landroid/content/Context;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LK3/a;",
        "Landroid/content/Context;",
        "it",
        "Lm6/E;",
        "a",
        "(LK3/a;Landroid/content/Context;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic i:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->i:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(LK3/a;Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "$this$button"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LK3/a;->j()Le4/b;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->e:Landroid/content/Context;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->i:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 18
    .line 19
    invoke-static {v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->b(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lv/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lv/a;->b()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    sget v1, Le/j;->h0:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget v1, Le/j;->j0:I

    .line 33
    .line 34
    :goto_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v1, "getString(...)"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Le4/b;->g(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    sget-object p2, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->r:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;

    .line 47
    .line 48
    iget-object v0, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->i:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "getApplicationContext(...)"

    .line 55
    .line 56
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->i:Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;

    .line 60
    .line 61
    invoke-static {v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;->b(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)Lv/a;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Lv/a;->b()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_1

    .line 70
    .line 71
    const-string v1, "Pause protection"

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const-string v1, "Pause protection with timer"

    .line 75
    .line 76
    :goto_1
    invoke-static {p2, v0, v1}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;->n(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p1, p2}, LK3/b;->h(Landroid/content/Intent;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LK3/a;

    .line 2
    .line 3
    check-cast p2, Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$d;->a(LK3/a;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method
