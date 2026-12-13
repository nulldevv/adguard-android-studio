.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogPurchaseFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->A()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lb2/p$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lb2/p$b;",
        "it",
        "Lm6/E;",
        "a",
        "(Lb2/p$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lb2/p$b;)V
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->m()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)LY3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, LY3/b;->a()V

    .line 26
    .line 27
    .line 28
    :cond_1
    instance-of v0, p1, Lb2/p$b$c;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 33
    .line 34
    check-cast p1, Lb2/p$b$c;

    .line 35
    .line 36
    invoke-virtual {p1}, Lb2/p$b$c;->a()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->x(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object v0, Lb2/p$b$d;->a:Lb2/p$b$d;

    .line 45
    .line 46
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->s(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    sget-object v0, Lb2/p$b$a;->a:Lb2/p$b$a;

    .line 64
    .line 65
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 72
    .line 73
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/tv/TvProgressButton;->k()V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    sget-object v0, Lb2/p$b$b;->a:Lb2/p$b$b;

    .line 84
    .line 85
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_5

    .line 90
    .line 91
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->e:Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;

    .line 92
    .line 93
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;->w(Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment;)V

    .line 94
    .line 95
    .line 96
    :cond_5
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lb2/p$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogPurchaseFragment$a;->a(Lb2/p$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
