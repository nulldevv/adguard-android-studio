.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a;->g(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->i:LT2/c;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->M(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    move-result-object v0

    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->e:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a;->i:LT2/c;

    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e$a$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V

    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    return-void
.end method
