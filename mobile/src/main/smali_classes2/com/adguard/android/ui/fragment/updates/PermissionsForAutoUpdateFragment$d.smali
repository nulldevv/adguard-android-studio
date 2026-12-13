.class public final Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;
.super Lkotlin/jvm/internal/r;
.source "PermissionsForAutoUpdateFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->N()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/O$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/O$b;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/O$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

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
.method public final a(LI2/O$b;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LI2/O$b$b;->a:LI2/O$b$b;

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
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AllDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v0, LI2/O$b$c;->a:LI2/O$b$c;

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
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AllEnabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sget-object v0, LI2/O$b$a;->a:LI2/O$b$a;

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
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->AlarmDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget-object v0, LI2/O$b$d;->a:LI2/O$b$d;

    .line 40
    .line 41
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->BatteryDisabled:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    sget-object v0, LI2/O$b$e;->a:LI2/O$b$e;

    .line 51
    .line 52
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->Error:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_4
    sget-object v0, LI2/O$b$f;->a:LI2/O$b$f;

    .line 62
    .line 63
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_7

    .line 68
    .line 69
    sget-object p1, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;->InProgress:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 70
    .line 71
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->E(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LJ5/a;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    if-eqz v0, :cond_5

    .line 78
    .line 79
    invoke-virtual {v0}, LJ5/a;->b()Lu3/c;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$b;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    const/4 v0, 0x0

    .line 87
    :goto_1
    if-eq v0, p1, :cond_6

    .line 88
    .line 89
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;->e:Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;->E(Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment;)LJ5/a;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0, p1}, LJ5/a;->a(Lu3/c;)V

    .line 98
    .line 99
    .line 100
    :cond_6
    return-void

    .line 101
    :cond_7
    new-instance p1, Le7/l;

    .line 102
    .line 103
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/O$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/updates/PermissionsForAutoUpdateFragment$d;->a(LI2/O$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
