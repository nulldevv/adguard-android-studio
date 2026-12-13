.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b;->a(LL4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a$a;
    }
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
.field public final synthetic e:LX2/c$d;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic j:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->e:LX2/c$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->j:Landroid/widget/ImageView;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->e:LX2/c$d;

    .line 3
    instance-of v1, v0, LX2/c$d$b;

    if-eqz v1, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    move-result-object v0

    invoke-virtual {v0}, LX2/c;->I()LX2/c$h;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, v0, LX2/c$d$a;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    move-result-object v0

    invoke-virtual {v0}, LX2/c;->H()LX2/c$h;

    move-result-object v0

    .line 5
    :goto_0
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    goto :goto_1

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->e:LX2/c$d;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->j:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->b0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Landroid/view/View;)V

    goto :goto_1

    .line 7
    :cond_2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$A$b$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->e0(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/view/View;)V

    :cond_3
    :goto_1
    return-void

    .line 8
    :cond_4
    new-instance v0, Le7/l;

    invoke-direct {v0}, Le7/l;-><init>()V

    throw v0
.end method
