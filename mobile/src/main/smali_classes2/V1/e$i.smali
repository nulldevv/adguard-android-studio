.class public final LV1/e$i;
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
.field public final synthetic e:Landroid/widget/Button;

.field public final synthetic i:Landroid/widget/Button;

.field public final synthetic j:Landroid/widget/Button;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e$i;->e:Landroid/widget/Button;

    .line 2
    .line 3
    iput-object p2, p0, LV1/e$i;->i:Landroid/widget/Button;

    .line 4
    .line 5
    iput-object p3, p0, LV1/e$i;->j:Landroid/widget/Button;

    .line 6
    .line 7
    iput-object p4, p0, LV1/e$i;->k:Landroid/view/View;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LV1/e$i;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 10

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object p1, Lh5/a;->a:Lh5/a;

    iget-object v0, p0, LV1/e$i;->e:Landroid/widget/Button;

    iget-object v1, p0, LV1/e$i;->i:Landroid/widget/Button;

    iget-object v2, p0, LV1/e$i;->j:Landroid/widget/Button;

    const/4 v3, 0x3

    new-array v3, v3, [Landroid/view/View;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const/4 v0, 0x1

    aput-object v1, v3, v0

    const/4 v1, 0x2

    aput-object v2, v3, v1

    const/16 v7, 0x8

    const/4 v8, 0x0

    const/4 v4, 0x1

    const-wide/16 v5, 0x0

    const/4 v9, 0x0

    move-object v1, p1

    move-object v2, v3

    move v3, v4

    move-wide v4, v5

    move-object v6, v9

    invoke-static/range {v1 .. v8}, Lh5/a;->l(Lh5/a;[Landroid/view/View;ZJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 3
    iget-object v1, p0, LV1/e$i;->k:Landroid/view/View;

    filled-new-array {v1}, [Landroid/view/View;

    move-result-object v1

    const-wide/16 v2, 0x0

    invoke-virtual {p1, v1, v0, v2, v3}, Lh5/a;->f([Landroid/view/View;ZJ)Landroid/animation/Animator;

    return-void
.end method
