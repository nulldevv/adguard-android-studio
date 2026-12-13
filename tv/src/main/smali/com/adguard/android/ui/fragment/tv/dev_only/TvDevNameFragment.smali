.class public final Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;
.super LG3/b;
.source "TvDevNameFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\"\u00a8\u0006$"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;",
        "LG3/b;",
        "<init>",
        "()V",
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
        "m",
        "()Landroid/view/View;",
        "Lt/a;",
        "j",
        "Lm6/g;",
        "t",
        "()Lt/a;",
        "devSettingsManager",
        "Lf4/e;",
        "k",
        "Lf4/e;",
        "softInputAssistant",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;",
        "l",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;",
        "input",
        "Landroid/widget/Button;",
        "Landroid/widget/Button;",
        "button",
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

.field public l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

.field public m:Landroid/widget/Button;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LG3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment$b;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->j:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lf4/e;

    .line 19
    .line 20
    invoke-direct {v0, p0}, Lf4/e;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->k:Lf4/e;

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic r(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->u(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic s(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;)Landroid/widget/Button;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->m:Landroid/widget/Button;

    .line 2
    .line 3
    return-object p0
.end method

.method private final t()Lt/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lt/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final u(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->t()Lt/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :cond_0
    const-string v0, ""

    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1, v0}, Lt/a;->e(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, LG3/b;->n()V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public m()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 2
    .line 3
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
    sget p3, Le/f;->P:I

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
    .locals 6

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
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->k:Lf4/e;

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
    sget p2, Le/e;->F0:I

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 35
    .line 36
    sget p2, Le/e;->N:I

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Landroid/widget/Button;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->m:Landroid/widget/Button;

    .line 45
    .line 46
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->l:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TVConstructLEIT;

    .line 47
    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->t()Lt/a;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p2}, Lt/a;->b()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    const/4 v4, 0x3

    .line 68
    const/4 v5, 0x0

    .line 69
    const-wide/16 v1, 0x0

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-static/range {v0 .. v5}, LT3/j;->e(Landroid/widget/EditText;JZILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_0
    new-instance p2, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment$a;

    .line 76
    .line 77
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment$a;-><init>(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1, p2}, LT3/b;->a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LB6/a;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;->m:Landroid/widget/Button;

    .line 84
    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    new-instance p2, LI1/b;

    .line 88
    .line 89
    invoke-direct {p2, p0}, LI1/b;-><init>(Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevNameFragment;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    return-void
.end method
