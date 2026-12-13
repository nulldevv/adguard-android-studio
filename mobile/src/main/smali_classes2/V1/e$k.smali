.class public final LV1/e$k;
.super Lkotlin/jvm/internal/r;
.source "BasePaywallFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV1/e;->G(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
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
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Landroid/widget/Button;

.field public final synthetic j:Landroid/widget/Button;

.field public final synthetic k:Landroid/widget/Button;

.field public final synthetic l:LV1/e;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;LV1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e$k;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, LV1/e$k;->i:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, LV1/e$k;->j:Landroid/widget/Button;

    .line 6
    .line 7
    iput-object p4, p0, LV1/e$k;->k:Landroid/widget/Button;

    .line 8
    .line 9
    iput-object p5, p0, LV1/e$k;->l:LV1/e;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV1/e$k;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 7

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 3
    iget-object p1, p0, LV1/e$k;->e:Landroid/view/View;

    filled-new-array {p1}, [Landroid/view/View;

    move-result-object v2

    .line 4
    iget-object p1, p0, LV1/e$k;->i:Landroid/widget/Button;

    iget-object v0, p0, LV1/e$k;->j:Landroid/widget/Button;

    iget-object v3, p0, LV1/e$k;->k:Landroid/widget/Button;

    const/4 v4, 0x3

    new-array v4, v4, [Landroid/view/View;

    const/4 v5, 0x0

    aput-object p1, v4, v5

    const/4 v5, 0x1

    aput-object v0, v4, v5

    const/4 v5, 0x2

    aput-object v3, v4, v5

    .line 5
    new-instance v6, LV1/e$k$a;

    iget-object v5, p0, LV1/e$k;->l:LV1/e;

    invoke-direct {v6, v5, p1, v0, v3}, LV1/e$k$a;-><init>(LV1/e;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;)V

    const/4 v3, 0x1

    const/4 v5, 0x1

    invoke-virtual/range {v1 .. v6}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    return-void
.end method
