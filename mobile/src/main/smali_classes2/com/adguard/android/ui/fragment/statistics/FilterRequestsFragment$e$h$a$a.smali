.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

.field public final synthetic i:Lh/d$d;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;Lh/d$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->i:Lh/d$d;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->L(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LV2/k;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->i:Lh/d$d;

    invoke-virtual {v1}, Lh/d$d;->b()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LV2/k;->r(Ljava/lang/String;Z)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$h$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;->H(Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment;)LN4/Q;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LN4/Q;->a()V

    :cond_0
    return-void
.end method
