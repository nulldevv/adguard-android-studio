.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;
.super Lkotlin/jvm/internal/r;
.source "TvDialogAddCustomServerFragment.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;->J()V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:LL2/c;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;Ljava/lang/String;Ljava/util/List;LL2/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LL2/c;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->j:Ljava/util/List;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->k:LL2/c;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;->x(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lb2/h;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->i:Ljava/lang/String;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->j:Ljava/util/List;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$g;->k:LL2/c;

    invoke-virtual {v0, v1, v2, v3}, Lb2/h;->d(Ljava/lang/String;Ljava/util/List;LL2/c;)V

    return-void
.end method
