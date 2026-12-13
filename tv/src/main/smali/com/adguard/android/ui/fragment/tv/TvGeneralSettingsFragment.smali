.class public final Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;
.super Landroidx/fragment/app/Fragment;
.source "TvGeneralSettingsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u001d\u001a\u0004\u0008\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;",
        "Landroidx/fragment/app/Fragment;",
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
        "onResume",
        "Lcom/adguard/android/storage/LogLevel;",
        "",
        "i",
        "(Lcom/adguard/android/storage/LogLevel;)I",
        "sourceView",
        "o",
        "(Landroid/view/View;)V",
        "n",
        "m",
        "LU0/a;",
        "e",
        "Lm6/g;",
        "h",
        "()LU0/a;",
        "settingsManager",
        "LM2/s;",
        "g",
        "()LM2/s;",
        "eventsManager",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "j",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "logLevel",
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
.field public final e:Lm6/g;

.field public final i:Lm6/g;

.field public j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ly2/d;->a:Ly2/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$e;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$e;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->e:Lm6/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$f;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$f;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Lm6/h;->a(LB6/a;)Lm6/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->i:Lm6/g;

    .line 28
    .line 29
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->k(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->l(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->j(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)LM2/s;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->g()LM2/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)LU0/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->h()LU0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final h()LU0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->e:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LU0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final j(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->n(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final k(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->m(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final l(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;Landroid/view/View;)V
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->o(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final g()LM2/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->i:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LM2/s;

    .line 8
    .line 9
    return-object v0
.end method

.method public final i(Lcom/adguard/android/storage/LogLevel;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/j;->o3:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Lm6/l;

    .line 19
    .line 20
    invoke-direct {p1}, Lm6/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/j;->p3:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final m(Landroid/view/View;)V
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v0, "<get-lifecycle>(...)"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget v3, Le/g;->f:I

    .line 18
    .line 19
    const/16 v7, 0x30

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const-string v0, "Advanced"

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v6, p1

    .line 27
    invoke-static/range {v0 .. v8}, LG3/d;->d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final n(Landroid/view/View;)V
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v0, "<get-lifecycle>(...)"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget v3, Le/g;->i:I

    .line 18
    .line 19
    const/16 v7, 0x30

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const-string v0, "Clear statistics"

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v6, p1

    .line 27
    invoke-static/range {v0 .. v8}, LG3/d;->d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final o(Landroid/view/View;)V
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v0, "<get-lifecycle>(...)"

    .line 13
    .line 14
    invoke-static {v2, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget v3, Le/g;->p:I

    .line 18
    .line 19
    const/16 v7, 0x30

    .line 20
    .line 21
    const/4 v8, 0x0

    .line 22
    const-string v0, "Logging level"

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v6, p1

    .line 27
    invoke-static/range {v0 .. v8}, LG3/d;->d(Ljava/lang/String;Landroid/app/Activity;Landroidx/lifecycle/Lifecycle;IILandroid/os/Bundle;Landroid/view/View;ILjava/lang/Object;)LG3/c;

    .line 28
    .line 29
    .line 30
    return-void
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
    sget p3, Le/f;->S:I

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

.method public onResume()V
    .locals 9

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget v2, Le/j;->q3:I

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->h()LU0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, LU0/a;->F()Lcom/adguard/android/storage/LogLevel;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->i(Lcom/adguard/android/storage/LogLevel;)I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v1, 0x0

    .line 23
    new-array v5, v1, [Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v7, 0x4

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    move-object v3, p0

    .line 29
    invoke-static/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const/4 v5, 0x4

    .line 38
    const/4 v4, 0x0

    .line 39
    move-object v1, p0

    .line 40
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/f;->f(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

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
    sget p2, Le/e;->H:I

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->h()LU0/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, LU0/a;->i0()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$d;

    .line 27
    .line 28
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    sget v0, Le/e;->d0:I

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->h()LU0/a;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v1}, LU0/a;->f()Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$b;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 56
    .line 57
    .line 58
    sget v0, Le/e;->D1:I

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 65
    .line 66
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->h()LU0/a;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-interface {v1}, LU0/a;->m()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    new-instance v2, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$c;

    .line 75
    .line 76
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;->k(ZLkotlin/jvm/functions/Function1;)V

    .line 80
    .line 81
    .line 82
    sget v0, Le/e;->U:I

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 89
    .line 90
    new-instance v1, LG1/K;

    .line 91
    .line 92
    invoke-direct {v1, p0}, LG1/K;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    sget v0, Le/e;->A:I

    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 105
    .line 106
    new-instance v1, LG1/L;

    .line 107
    .line 108
    invoke-direct {v1, p0}, LG1/L;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    sget v0, Le/e;->R0:I

    .line 115
    .line 116
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 121
    .line 122
    new-instance v0, LG1/M;

    .line 123
    .line 124
    invoke-direct {v0, p0}, LG1/M;-><init>(Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/TvGeneralSettingsFragment;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 131
    .line 132
    invoke-virtual {p2}, Landroid/view/View;->requestFocus()Z

    .line 133
    .line 134
    .line 135
    return-void
.end method
