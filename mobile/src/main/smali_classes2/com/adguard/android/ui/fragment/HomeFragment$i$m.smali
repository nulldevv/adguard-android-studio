.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$m;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$i;->t(Landroid/view/View;LC5/a;)LJ5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Object;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Le7/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment$i;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->w()V

    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-virtual {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->n()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->h(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$m;->e:Lcom/adguard/android/ui/fragment/HomeFragment$i;

    invoke-static {p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i;->g(Lcom/adguard/android/ui/fragment/HomeFragment$i;)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    return-void
.end method
