.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$e;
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


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$e;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/adguard/mobile/multikit/common/ui/extension/d;->a(Landroid/widget/EditText;)Z

    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment$e;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogAddCustomServerFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    :cond_1
    return-void
.end method
