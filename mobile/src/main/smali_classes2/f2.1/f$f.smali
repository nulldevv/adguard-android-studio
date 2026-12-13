.class public final Lf2/f$f;
.super Lkotlin/jvm/internal/r;
.source "BrowserHomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/f;->l0(Landroid/view/ViewGroup;Landroid/widget/Space;Landroid/view/ViewGroup;Landroidx/recyclerview/widget/RecyclerView;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/android/ui/view/ConstructIEII;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/ConstructIEII;",
        "it",
        "Le7/E;",
        "a",
        "(Lcom/adguard/android/ui/view/ConstructIEII;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

.field public final synthetic i:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic j:Lf2/f;

.field public final synthetic k:Landroid/view/ViewGroup;

.field public final synthetic l:Landroid/view/ViewGroup;

.field public final synthetic m:Landroid/widget/Space;

.field public final synthetic n:Landroid/widget/ImageView;

.field public final synthetic o:Landroid/widget/ImageView;

.field public final synthetic p:Landroid/widget/ImageView;

.field public final synthetic q:Landroid/widget/ImageView;

.field public final synthetic r:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/progressindicator/LinearProgressIndicator;Landroidx/recyclerview/widget/RecyclerView;Lf2/f;Landroid/view/ViewGroup;Landroid/view/ViewGroup;Landroid/widget/Space;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/f$f;->e:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 2
    .line 3
    iput-object p2, p0, Lf2/f$f;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/f$f;->j:Lf2/f;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/f$f;->k:Landroid/view/ViewGroup;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/f$f;->l:Landroid/view/ViewGroup;

    .line 10
    .line 11
    iput-object p6, p0, Lf2/f$f;->m:Landroid/widget/Space;

    .line 12
    .line 13
    iput-object p7, p0, Lf2/f$f;->n:Landroid/widget/ImageView;

    .line 14
    .line 15
    iput-object p8, p0, Lf2/f$f;->o:Landroid/widget/ImageView;

    .line 16
    .line 17
    iput-object p9, p0, Lf2/f$f;->p:Landroid/widget/ImageView;

    .line 18
    .line 19
    iput-object p10, p0, Lf2/f$f;->q:Landroid/widget/ImageView;

    .line 20
    .line 21
    iput-object p11, p0, Lf2/f$f;->r:Landroid/widget/ImageView;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Lcom/adguard/android/ui/view/ConstructIEII;)V
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lf2/f$f;->e:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/android/material/progressindicator/BaseProgressIndicator;->hide()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lf2/f$f;->i:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {p1, v0, v1, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lf2/f$f;->j:Lf2/f;

    .line 20
    .line 21
    invoke-virtual {p1}, Lf2/l;->G()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-static {p1, v0, v1, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object p1, p0, Lf2/f$f;->k:Landroid/view/ViewGroup;

    .line 31
    .line 32
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lf2/f$f;->l:Landroid/view/ViewGroup;

    .line 36
    .line 37
    invoke-static {p1, v0, v1, v2}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lf2/f$f;->m:Landroid/widget/Space;

    .line 41
    .line 42
    invoke-static {p1}, LW4/r;->c(Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lf2/f$f;->n:Landroid/widget/ImageView;

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lf2/f$f;->o:Landroid/widget/ImageView;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lf2/f$f;->p:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lf2/f$f;->q:Landroid/widget/ImageView;

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lf2/f$f;->r:Landroid/widget/ImageView;

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/android/ui/view/ConstructIEII;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/f$f;->a(Lcom/adguard/android/ui/view/ConstructIEII;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
