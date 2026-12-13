.class public final Lcom/adguard/android/ui/fragment/HomeFragment$i$w;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$i;->v(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/k<",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LC4/k;",
        "Lcom/adguard/android/management/protection/PauseDuration;",
        "Le7/E;",
        "b",
        "(LC4/k;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/protection/PauseDuration;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/HomeFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/android/ui/fragment/HomeFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->e:Lcom/adguard/android/management/protection/PauseDuration;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->c(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/HomeFragment;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->K(Lcom/adguard/android/ui/fragment/HomeFragment;)LI2/G;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lz/e;->PauseDurationModal:Lz/e;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/HomeFragment;->f0()Lz/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, v0, p0}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b(LC4/k;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/k<",
            "Lcom/adguard/android/management/protection/PauseDuration;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$singleChoiceDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Zb:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->e:Lcom/adguard/android/management/protection/PauseDuration;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 20
    .line 21
    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/HomeFragment$i$w$a;-><init>(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, LC4/k;->A(Lkotlin/jvm/functions/Function1;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->i:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 28
    .line 29
    new-instance v1, LP1/X;

    .line 30
    .line 31
    invoke-direct {v1, v0}, LP1/X;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$i$w;->b(LC4/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
