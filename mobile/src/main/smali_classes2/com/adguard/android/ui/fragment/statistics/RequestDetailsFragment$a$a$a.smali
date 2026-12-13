.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a;->b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic i:LT2/c;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->i:LT2/c;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    sget v1, Le/f;->z:I

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v0, v1, v2, v3, v2}, LZ4/k;->p(LZ4/k;ILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->x(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/e;

    move-result-object v1

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->M(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    move-result-object v2

    const-class v0, Ll2/c;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    const/4 v3, 0x1

    new-array v5, v3, [Lkotlin/reflect/KClass;

    const/4 v3, 0x0

    aput-object v0, v5, v3

    sget-object v10, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a$a;

    const/16 v11, 0xf0

    const/4 v12, 0x0

    const-wide/16 v3, 0x3e8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v12}, Lm3/h;->b(Lm3/e;Lm3/P;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll2/c;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a$a$a;->i:LT2/c;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->x(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/e;

    move-result-object v0

    new-instance v2, Ll2/X;

    invoke-direct {v2, v1}, Ll2/X;-><init>(LT2/c;)V

    .line 4
    const-class v1, Ll2/X;

    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v1

    invoke-interface {v0, v1, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
