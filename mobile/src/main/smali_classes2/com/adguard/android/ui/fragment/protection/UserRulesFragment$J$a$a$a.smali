.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->b(LE4/e;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic i:LX2/a;

.field public final synthetic j:Landroid/net/Uri;

.field public final synthetic k:Ly4/p;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Ly4/p;III)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->i:LX2/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->j:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->k:Ly4/p;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->l:I

    .line 10
    .line 11
    iput p6, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->m:I

    .line 12
    .line 13
    iput p7, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->n:I

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->i:LX2/a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->j:Landroid/net/Uri;

    invoke-virtual {v0, v1, v2}, LX2/c;->L(LX2/a;Landroid/net/Uri;)LX2/c$g;

    move-result-object v0

    .line 3
    instance-of v1, v0, LX2/c$g$a;

    if-eqz v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->k:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->l:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    goto :goto_0

    .line 4
    :cond_0
    instance-of v1, v0, LX2/c$g$c;

    if-eqz v1, :cond_1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->k:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->m:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    goto :goto_0

    .line 5
    :cond_1
    sget-object v1, LX2/c$g$b;->a:LX2/c$g$b;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->k:Ly4/p;

    iget v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;->n:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    :cond_2
    :goto_0
    return-void
.end method
