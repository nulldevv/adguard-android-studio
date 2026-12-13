.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$h;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->r0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/d0$d;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/d0$d;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/d0$d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/UpdatesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LI2/d0$d;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LI2/d0$d$a;->a:LI2/d0$d$a;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->NotAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, LI2/d0$d$c;->a:LI2/d0$d$c;

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->InProgress:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    instance-of v0, p1, LI2/d0$d$b;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    instance-of v0, p1, LI2/d0$d$d;

    .line 36
    .line 37
    if-eqz v0, :cond_6

    .line 38
    .line 39
    check-cast p1, LI2/d0$d$d;

    .line 40
    .line 41
    invoke-virtual {p1}, LI2/d0$d$d;->a()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-eqz p1, :cond_3

    .line 50
    .line 51
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;->Updated:Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 55
    .line 56
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-virtual {v0}, LJ5/a;->b()Lu3/c;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$d;

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    const/4 v0, 0x0

    .line 72
    :goto_1
    if-eq v0, p1, :cond_5

    .line 73
    .line 74
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->G(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    invoke-virtual {v0, p1}, LJ5/a;->a(Lu3/c;)V

    .line 83
    .line 84
    .line 85
    :cond_5
    return-void

    .line 86
    :cond_6
    new-instance p1, Le7/l;

    .line 87
    .line 88
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 89
    .line 90
    .line 91
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/d0$d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$h;->a(LI2/d0$d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
