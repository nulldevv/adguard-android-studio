.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->k0(LG/h$s;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic i:LG/h$s;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->i:LG/h$s;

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
.method public final a(Landroid/view/View;)V
    .locals 5

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->i:LG/h$s;

    .line 9
    .line 10
    invoke-virtual {v1}, LG/h$s;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v1, v1, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 15
    .line 16
    const-string v2, "ruleText"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v2, LT2/k;->Whitelist:LT2/k;

    .line 22
    .line 23
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t$a;

    .line 24
    .line 25
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 26
    .line 27
    invoke-static {v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->N(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)LT2/g;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-direct {v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t$a;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1, v2, v3, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->U(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
