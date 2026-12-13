.class public final Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;
.super Lkotlin/jvm/internal/r;
.source "TvUpdatesFragment.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->y([Landroid/view/View;Landroid/view/View;LB6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:[Landroid/view/View;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

.field public final synthetic j:Landroid/view/View;

.field public final synthetic k:LB6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB6/a<",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Landroid/view/View;Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;LB6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroid/view/View;",
            "Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;",
            "Landroid/view/View;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->e:[Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->j:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->k:LB6/a;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->e:[Landroid/view/View;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    .line 3
    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v0, v3

    if-eqz v4, :cond_0

    .line 4
    invoke-static {v1, v4}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->i:Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->j:Landroid/view/View;

    invoke-static {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;Landroid/view/View;)V

    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment$c;->k:LB6/a;

    if-eqz v0, :cond_2

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    :cond_2
    return-void
.end method
