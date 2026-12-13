.class public final Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;
.super Lkotlin/jvm/internal/r;
.source "TvDialogQrLogInFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/q$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/q$b;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/q$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/widget/ImageView;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->e:Landroid/widget/ImageView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Lb2/q$b;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "it"

    .line 4
    .line 5
    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v3, Lc4/g;->a:Lc4/g;

    .line 9
    .line 10
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->e:Landroid/widget/ImageView;

    .line 11
    .line 12
    const-string v2, "$qrCode"

    .line 13
    .line 14
    invoke-static {v4, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lb2/q$b;->a()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    const/4 v7, 0x4

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    invoke-static/range {v3 .. v8}, Lc4/g;->d(Lc4/g;Landroid/widget/ImageView;Ljava/lang/String;IILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lb2/q$b;->b()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->i:Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;->r(Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    sget-object p1, Ld4/a;->a:Ld4/a;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 42
    .line 43
    new-array v3, v1, [Landroid/view/View;

    .line 44
    .line 45
    aput-object v2, v3, v0

    .line 46
    .line 47
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->e:Landroid/widget/ImageView;

    .line 48
    .line 49
    new-array v4, v1, [Landroid/view/View;

    .line 50
    .line 51
    aput-object v2, v4, v0

    .line 52
    .line 53
    const/16 v6, 0x1a

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v2, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    move-object v0, p1

    .line 60
    move-object v1, v3

    .line 61
    move-object v3, v4

    .line 62
    move v4, v5

    .line 63
    move-object v5, v8

    .line 64
    invoke-static/range {v0 .. v7}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/q$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/auth/TvDialogQrLogInFragment$b;->a(Lb2/q$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
