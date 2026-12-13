.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$g;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->q0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/d0$a;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/d0$a;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/d0$a;)V"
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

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
.method public final a(LI2/d0$a;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LI2/d0$a$a;->a:LI2/d0$a$a;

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
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Latest:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, LI2/d0$a$c;->a:LI2/d0$a$c;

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
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Checking:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sget-object v0, LI2/d0$a$b;->a:LI2/d0$a$b;

    .line 29
    .line 30
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->Error:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    instance-of p1, p1, LI2/d0$a$d;

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    sget-object p1, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;->UpdateAvailable:Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 44
    .line 45
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0}, LJ5/a;->b()Lu3/c;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$a;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const/4 v0, 0x0

    .line 61
    :goto_1
    if-eq v0, p1, :cond_4

    .line 62
    .line 63
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;->e:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->E(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0, p1}, LJ5/a;->a(Lu3/c;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    return-void

    .line 75
    :cond_5
    new-instance p1, Le7/l;

    .line 76
    .line 77
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 78
    .line 79
    .line 80
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/d0$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$g;->a(LI2/d0$a;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
