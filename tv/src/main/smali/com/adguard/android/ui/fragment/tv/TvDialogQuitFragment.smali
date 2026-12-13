.class public final Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;
.super LG3/b;
.source "TvDialogQuitFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;",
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
        "Lh/a;",
        "j",
        "Lm6/g;",
        "t",
        "()Lh/a;",
        "exitManager",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "k",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "quit",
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

.field public k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;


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
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment$b;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->j:Lm6/g;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic r(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->v(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->u(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final u(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Landroid/view/View;)V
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
    invoke-virtual {p0}, LG3/b;->dismiss()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final v(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string/jumbo v2, "this$0"

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v3, Ld4/a;->a:Ld4/a;

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    new-array v4, v4, [Landroid/view/View;

    .line 20
    .line 21
    aput-object p3, v4, v1

    .line 22
    .line 23
    aput-object p1, v4, v0

    .line 24
    .line 25
    new-array v6, v0, [Landroid/view/View;

    .line 26
    .line 27
    aput-object p2, v6, v1

    .line 28
    .line 29
    new-instance v8, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment$a;

    .line 30
    .line 31
    invoke-direct {v8, p2}, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment$a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 32
    .line 33
    .line 34
    const/16 v9, 0xa

    .line 35
    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v5, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    invoke-static/range {v3 .. v10}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 40
    .line 41
    .line 42
    const-string p1, "activity"

    .line 43
    .line 44
    invoke-virtual {v2, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    instance-of p2, p1, Landroid/app/ActivityManager;

    .line 49
    .line 50
    const/4 p3, 0x0

    .line 51
    if-eqz p2, :cond_1

    .line 52
    .line 53
    check-cast p1, Landroid/app/ActivityManager;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move-object p1, p3

    .line 57
    :goto_0
    if-eqz p1, :cond_3

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/app/ActivityManager;->getAppTasks()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_3

    .line 64
    .line 65
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_2

    .line 74
    .line 75
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Landroid/app/ActivityManager$AppTask;

    .line 80
    .line 81
    invoke-virtual {p2}, Landroid/app/ActivityManager$AppTask;->finishAndRemoveTask()V

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    sget-object p3, Lm6/E;->a:Lm6/E;

    .line 86
    .line 87
    :cond_3
    if-nez p3, :cond_4

    .line 88
    .line 89
    invoke-virtual {v2}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 90
    .line 91
    .line 92
    :cond_4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->t()Lh/a;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const-string p2, "getApplicationContext(...)"

    .line 101
    .line 102
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p0, p1}, Lh/a;->a(Landroid/content/Context;)V

    .line 106
    .line 107
    .line 108
    return-void
.end method


# virtual methods
.method public m()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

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
    sget p3, Le/f;->t:I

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
    sget p2, Le/e;->e1:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 17
    .line 18
    sget v0, Le/e;->R:I

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 25
    .line 26
    new-instance v1, LG1/A;

    .line 27
    .line 28
    invoke-direct {v1, p0}, LG1/A;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 32
    .line 33
    .line 34
    sget v1, Le/e;->l1:I

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 41
    .line 42
    new-instance v1, LG1/B;

    .line 43
    .line 44
    invoke-direct {v1, p0, v0, p2}, LG1/B;-><init>(Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 51
    .line 52
    return-void
.end method

.method public final t()Lh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;->j:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lh/a;

    .line 8
    .line 9
    return-object v0
.end method
