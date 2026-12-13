.class public final Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;
.super Lkotlin/jvm/internal/r;
.source "StatisticsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LV2/m$j;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LV2/m$j;",
            ">;",
            "Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV2/m$j;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    invoke-static {v1, p1, v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->C(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V

    .line 4
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    invoke-static {v1, p1, v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->z(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    invoke-static {v1, p1, v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->B(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V

    .line 6
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$y$a;->i:Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;

    invoke-static {v1, p1, v0}, Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;->A(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Ljava/util/List;LV2/m$j;)V

    return-void
.end method
