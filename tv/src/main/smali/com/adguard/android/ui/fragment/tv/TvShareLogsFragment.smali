.class public final Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;
.super LG1/J;
.source "TvShareLogsFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0018\u0010\'\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010&\u00a8\u0006*"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;",
        "LG1/J;",
        "<init>",
        "()V",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;",
        "r",
        "()Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "Lm6/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "sourceView",
        "v",
        "(Landroid/view/View;)V",
        "Lcom/adguard/android/management/SupportManager;",
        "j",
        "Lm6/g;",
        "s",
        "()Lcom/adguard/android/management/SupportManager;",
        "supportManager",
        "Lf4/e;",
        "k",
        "Lf4/e;",
        "softInputAssistant",
        "Landroid/widget/Button;",
        "l",
        "Landroid/widget/Button;",
        "sendButton",
        "m",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;",
        "emailInput",
        "n",
        "messageInput",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final j:Lm6/g;

.field public final k:Lf4/e;

.field public l:Landroid/widget/Button;

.field public m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

.field public n:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LG1/J;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$e;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$e;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->j:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lf4/e;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lf4/e;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->k:Lf4/e;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic n(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->t(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic p(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic q(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->l:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final t(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;Z)V
    .locals 0

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->g(Landroidx/fragment/app/Fragment;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public static final u(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->v(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic m()Landroid/view/View;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->r()Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/f;->h0:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/Fragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->k:Lf4/e;

    .line 11
    .line 12
    sget v0, Le/e;->q1:I

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "findViewById(...)"

    .line 19
    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0}, Lf4/e;->g(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    sget p2, Le/e;->r1:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Landroid/widget/Button;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->l:Landroid/widget/Button;

    .line 35
    .line 36
    sget p2, Le/e;->u0:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 43
    .line 44
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 45
    .line 46
    sget p2, Le/e;->V0:I

    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 55
    .line 56
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 57
    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    new-instance p2, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$a;

    .line 61
    .line 62
    invoke-direct {p2, p1}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(LB6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$b;

    .line 69
    .line 70
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)V

    .line 71
    .line 72
    .line 73
    invoke-static {p1, p2}, LT3/b;->a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 77
    .line 78
    if-eqz p1, :cond_1

    .line 79
    .line 80
    new-instance p2, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$c;

    .line 81
    .line 82
    invoke-direct {p2, p1}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setEndIconClickListener(LB6/a;)V

    .line 86
    .line 87
    .line 88
    new-instance p2, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$d;

    .line 89
    .line 90
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p1, p2}, LT3/b;->a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->l:Landroid/widget/Button;

    .line 97
    .line 98
    if-eqz p1, :cond_2

    .line 99
    .line 100
    new-instance p2, LG1/O;

    .line 101
    .line 102
    invoke-direct {p2, p0}, LG1/O;-><init>(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->l:Landroid/widget/Button;

    .line 109
    .line 110
    if-eqz p1, :cond_3

    .line 111
    .line 112
    new-instance p2, LG1/P;

    .line 113
    .line 114
    invoke-direct {p2, p0}, LG1/P;-><init>(Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    return-void
.end method

.method public r()Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 2
    .line 3
    return-object v0
.end method

.method public final s()Lcom/adguard/android/management/SupportManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/android/management/SupportManager;

    .line 8
    .line 9
    return-object v0
.end method

.method public final v(Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 9
    .line 10
    const-string v2, ""

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_2

    .line 19
    .line 20
    :cond_1
    move-object v0, v2

    .line 21
    :cond_2
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->n:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 22
    .line 23
    if-eqz v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    if-nez v3, :cond_3

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_3
    move-object v2, v3

    .line 33
    :cond_4
    :goto_0
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, 0x1

    .line 38
    if-nez v3, :cond_7

    .line 39
    .line 40
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 41
    .line 42
    if-eqz p1, :cond_5

    .line 43
    .line 44
    sget v0, Le/j;->b4:I

    .line 45
    .line 46
    invoke-virtual {p1, v0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->o(II)V

    .line 47
    .line 48
    .line 49
    :cond_5
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 50
    .line 51
    if-eqz p1, :cond_6

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 54
    .line 55
    .line 56
    :cond_6
    return-void

    .line 57
    :cond_7
    invoke-static {v0}, LA2/u;->f(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_a

    .line 62
    .line 63
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 64
    .line 65
    if-eqz p1, :cond_8

    .line 66
    .line 67
    sget v0, Le/j;->a4:I

    .line 68
    .line 69
    invoke-virtual {p1, v0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->o(II)V

    .line 70
    .line 71
    .line 72
    :cond_8
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 73
    .line 74
    if-eqz p1, :cond_9

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 77
    .line 78
    .line 79
    :cond_9
    return-void

    .line 80
    :cond_a
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->m:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 81
    .line 82
    if-eqz v3, :cond_b

    .line 83
    .line 84
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->m()V

    .line 85
    .line 86
    .line 87
    :cond_b
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvShareLogsFragment;->s()Lcom/adguard/android/management/SupportManager;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v5, Lcom/adguard/android/management/SupportManager$FeedbackType;->BugReport:Lcom/adguard/android/management/SupportManager$FeedbackType;

    .line 92
    .line 93
    invoke-virtual {v3, v0, v2, v4, v5}, Lcom/adguard/android/management/SupportManager;->j(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->h(Landroidx/fragment/app/Fragment;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    const-string v0, "<get-lifecycle>(...)"

    .line 104
    .line 105
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sget v3, Le/g;->u:I

    .line 109
    .line 110
    const/16 v7, 0x30

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    const-string v0, "share logs result"

    .line 114
    .line 115
    const/4 v4, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    move-object v6, p1

    .line 118
    invoke-static/range {v0 .. v8}, LG3/d;->d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;

    .line 119
    .line 120
    .line 121
    return-void
.end method
