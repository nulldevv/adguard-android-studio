.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->M0(I)V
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

.field public final synthetic i:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(ILandroidx/fragment/app/FragmentActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->e:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->i:Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->j:Landroid/view/View;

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
    sget v0, Le/g;->n5:I

    .line 7
    .line 8
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, LC4/b;->D(ILkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Le/l;->WE:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->e:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K$b;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->i:Landroidx/fragment/app/FragmentActivity;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->j:Landroid/view/View;

    .line 36
    .line 37
    iget v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->e:I

    .line 38
    .line 39
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K$b;-><init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
