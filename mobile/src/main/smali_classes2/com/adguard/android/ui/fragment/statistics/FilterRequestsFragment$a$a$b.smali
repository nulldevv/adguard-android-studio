.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;->e:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$a$a$b;->i:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    move-result-object v2

    invoke-virtual {v2}, LV2/k;->d()LV2/i;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->P(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;LV2/i;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;->setStateQuietly(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V

    return-void
.end method
