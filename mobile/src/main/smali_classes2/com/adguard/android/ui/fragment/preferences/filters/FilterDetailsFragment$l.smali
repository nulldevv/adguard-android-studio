.class public final Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;
.super Lkotlin/jvm/internal/r;
.source "FilterDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;->V(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;LC5/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LL4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LL4/e;",
        "Le7/E;",
        "a",
        "(LL4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

.field public final synthetic j:Lp1/d;

.field public final synthetic k:LI2/x$a;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;LI2/x$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->j:Lp1/d;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->k:LI2/x$a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LL4/e;)V
    .locals 6

    .line 1
    const-string v0, "$this$popup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/f;->a8:I

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->e:Landroid/widget/ImageView;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->i:Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;

    .line 13
    .line 14
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->j:Lp1/d;

    .line 15
    .line 16
    iget-object v5, p0, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->k:LI2/x$a;

    .line 17
    .line 18
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l$a;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment;Lp1/d;LI2/x$a;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0, v1}, LL4/e;->c(ILkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/filters/FilterDetailsFragment$l;->a(LL4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
