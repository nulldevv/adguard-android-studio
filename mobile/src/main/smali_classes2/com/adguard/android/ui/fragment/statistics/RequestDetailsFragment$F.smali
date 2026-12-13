.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->O0(IILH/w;ILandroid/view/View;)V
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

.field public final synthetic i:I

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic k:LH/w;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(IILcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->e:I

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->k:LH/w;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->l:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->e:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->i:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F$a;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->k:LH/w;

    .line 29
    .line 30
    iget v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->l:I

    .line 31
    .line 32
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
