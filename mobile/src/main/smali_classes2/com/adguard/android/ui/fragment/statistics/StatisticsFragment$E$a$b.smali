.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;
.super Lkotlin/jvm/internal/r;
.source "StatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a;->a(LD4/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "Ly4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;",
        "networkType",
        "Ly4/b;",
        "dialog",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ly4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->e:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ly4/b;)V
    .locals 2

    .line 1
    const-string v0, "networkType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialog"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->e:Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;

    .line 17
    .line 18
    sget-object v1, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b$a;->a:[I

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    aget v0, v1, v0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-eq v0, v1, :cond_3

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    if-eq v0, v1, :cond_2

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    if-eq v0, v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LV2/m;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, LV2/m;->x(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 47
    .line 48
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LV2/m;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0, p1}, LV2/m;->w(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->j:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->I(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)LV2/m;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0, p1}, LV2/m;->y(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;

    .line 2
    .line 3
    check-cast p2, Ly4/b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$E$a$b;->a(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ly4/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
