.class public final Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionHttpRequestSplitFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e;->a(LN4/J;)V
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
            "LI2/a0$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/a0$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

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

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 10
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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->e:LC5/b;

    invoke-virtual {v0}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LI2/a0$b;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;->C(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;)LA2/b;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, LA2/b;->c()Z

    .line 4
    :cond_1
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    .line 5
    sget v6, Le/l;->rC:I

    .line 6
    sget v5, Le/l;->qC:I

    .line 7
    invoke-virtual {v0}, LI2/a0$b;->f()Z

    move-result v7

    .line 8
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    invoke-direct {v8, v2}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;)V

    .line 9
    invoke-virtual {v0}, LI2/a0$b;->i()LX4/a;

    move-result-object v9

    move-object v2, v1

    move v4, v6

    .line 10
    invoke-direct/range {v2 .. v9}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;-><init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    .line 12
    invoke-virtual {v0}, LI2/a0$b;->g()I

    move-result v3

    .line 13
    invoke-virtual {v0}, LI2/a0$b;->k()Landroid/util/Range;

    move-result-object v0

    .line 14
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a$b;

    iget-object v5, p0, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a;->i:Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;

    invoke-direct {v4, v5}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$e$a$b;-><init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;)V

    invoke-direct {v1, v2, v3, v0, v4}, Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;-><init>(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;ILandroid/util/Range;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
