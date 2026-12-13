.class public final Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;
.super Lkotlin/jvm/internal/r;
.source "RoutingModeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;->L(ILandroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "a",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;


# direct methods
.method public constructor <init>(ILcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;->i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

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
.method public final a(LC4/b;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget v2, Le/l;->Ug:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 18
    .line 19
    .line 20
    sget v1, Le/g;->J:I

    .line 21
    .line 22
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$a;

    .line 23
    .line 24
    iget v3, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;->e:I

    .line 25
    .line 26
    invoke-direct {v2, v0, v3}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$a;-><init>(Lkotlin/jvm/internal/G;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1, v2}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 30
    .line 31
    .line 32
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;->i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 35
    .line 36
    invoke-direct {v1, v0, v2}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
