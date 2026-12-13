.class public final Lcom/adguard/android/ui/fragment/HomeFragment$h$i;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$h;->y(LI2/G$n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment$h;

.field public final synthetic i:LI2/G$n;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment$h;LI2/G$n;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->e:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->i:LI2/G$n;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->j:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->e:Lcom/adguard/android/ui/fragment/HomeFragment$h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->i:LI2/G$n;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->f(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v0, p1, v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$h;->l(Lcom/adguard/android/ui/fragment/HomeFragment$h;ZLI2/G$n;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->j:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    sget-object p1, Lz/d;->EnableAnnoyanceBlockingClick:Lz/d;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p1, Lz/d;->DisableAnnoyanceBlockingClick:Lz/d;

    .line 24
    .line 25
    :goto_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->j:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, p1, v1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$h$i;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
