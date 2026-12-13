.class public final Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;
.super Lkotlin/jvm/internal/r;
.source "TvNavigationTabView.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->t(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "gainFocus",
        "enabled",
        "Lm6/E;",
        "a",
        "(ZZ)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

.field public final synthetic i:Landroid/widget/TextView;

.field public final synthetic j:Landroid/widget/ImageView;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/TextView;Landroid/widget/ImageView;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->k:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(ZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->i:Landroid/widget/TextView;

    .line 4
    .line 5
    const-string v2, "$titleView"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->b(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/TextView;ZZ)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->e:Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->j:Landroid/widget/ImageView;

    .line 16
    .line 17
    const-string v2, "$iconView"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->k:I

    .line 23
    .line 24
    invoke-static {v0, v1, p1, p2, v2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;->a(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/ImageView;ZZI)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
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
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView$a;->a(ZZ)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 17
    .line 18
    return-object p1
.end method
