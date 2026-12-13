.class public final LI2/E$l;
.super Lkotlin/jvm/internal/r;
.source "FirewallRuleDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/E;->t(Landroid/content/Context;ILjava/lang/Boolean;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:LI2/E;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Boolean;

.field public final synthetic k:Landroid/content/Context;


# direct methods
.method public constructor <init>(LI2/E;ILjava/lang/Boolean;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/E$l;->e:LI2/E;

    .line 2
    .line 3
    iput p2, p0, LI2/E$l;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LI2/E$l;->j:Ljava/lang/Boolean;

    .line 6
    .line 7
    iput-object p4, p0, LI2/E$l;->k:Landroid/content/Context;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/E$l;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    iget-object v0, p0, LI2/E$l;->e:LI2/E;

    invoke-static {v0}, LI2/E;->d(LI2/E;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/E$l;->i:I

    iget-object v2, p0, LI2/E$l;->j:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, LH/x;->U6(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v1, p0, LI2/E$l;->e:LI2/E;

    iget-object v2, p0, LI2/E$l;->k:Landroid/content/Context;

    iget v3, p0, LI2/E$l;->i:I

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, LI2/E;->l(LI2/E;Landroid/content/Context;IZILjava/lang/Object;)V

    return-void
.end method
