.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Q0(LH0/a;Landroid/view/View;)V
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
.field public final synthetic e:Landroid/content/Context;

.field public final synthetic i:LH0/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LH0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;->e:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;->i:LH0/a;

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
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Dx:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    sget v0, Le/g;->H:I

    .line 16
    .line 17
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H$a;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;->e:Landroid/content/Context;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;->i:LH0/a;

    .line 22
    .line 23
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H$a;-><init>(Landroid/content/Context;LH0/a;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H$b;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H$b;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;->a(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
