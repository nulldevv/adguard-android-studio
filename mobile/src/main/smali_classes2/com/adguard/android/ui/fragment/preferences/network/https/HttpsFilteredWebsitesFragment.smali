.class public final Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;
.super LP1/j;
.source "HttpsFilteredWebsitesFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(\u00a8\u0006*"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "LC5/b;",
        "LS2/c$a;",
        "rowsHolder",
        "Le7/E;",
        "I",
        "(LC5/b;)V",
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
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onDestroyView",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "LS2/c;",
        "n",
        "Le7/g;",
        "H",
        "()LS2/c;",
        "vm",
        "LN4/Q;",
        "o",
        "LN4/Q;",
        "recyclerAssistant",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final m:Lo2/u;

.field public final n:Le7/g;

.field public o:LN4/Q;

.field public p:LA2/b;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lo2/u;

    .line 5
    .line 6
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$a;

    .line 7
    .line 8
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$a;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v5, 0x6

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v0, v7

    .line 16
    move-object v1, p0

    .line 17
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 18
    .line 19
    .line 20
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->m:Lo2/u;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$g;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$g;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$h;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$h;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 34
    .line 35
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$i;

    .line 36
    .line 37
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$i;-><init>(Lt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-class v3, LS2/c;

    .line 45
    .line 46
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$j;

    .line 51
    .line 52
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$j;-><init>(Le7/g;)V

    .line 53
    .line 54
    .line 55
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$k;

    .line 56
    .line 57
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$k;-><init>(Lt7/a;Le7/g;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->n:Le7/g;

    .line 65
    .line 66
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->I(LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final I(LC5/b;)V
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/c$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->p:LA2/b;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    sget v3, Le/l;->Se:I

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    new-array v5, v4, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    if-nez v3, :cond_2

    .line 24
    .line 25
    move-object v8, v6

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v2, v3, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/16 v4, 0x3f

    .line 36
    .line 37
    invoke-static {v3, v4}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    move-object v8, v3

    .line 42
    :goto_0
    if-nez v8, :cond_3

    .line 43
    .line 44
    return-void

    .line 45
    :cond_3
    new-instance v3, LA2/a;

    .line 46
    .line 47
    sget v4, Le/l;->Re:I

    .line 48
    .line 49
    invoke-virtual {v2, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$d;

    .line 54
    .line 55
    invoke-direct {v10, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;LC5/b;)V

    .line 56
    .line 57
    .line 58
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$e;

    .line 59
    .line 60
    invoke-direct {v11, v0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;)V

    .line 61
    .line 62
    .line 63
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$f;

    .line 64
    .line 65
    invoke-direct {v12, v1}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$f;-><init>(LC5/b;)V

    .line 66
    .line 67
    .line 68
    const/16 v18, 0x3e0

    .line 69
    .line 70
    const/16 v19, 0x0

    .line 71
    .line 72
    const/4 v13, 0x0

    .line 73
    const/4 v14, 0x0

    .line 74
    const/4 v15, 0x0

    .line 75
    const/16 v16, 0x0

    .line 76
    .line 77
    const/16 v17, 0x0

    .line 78
    .line 79
    move-object v7, v3

    .line 80
    invoke-direct/range {v7 .. v19}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v3}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    if-eqz v2, :cond_4

    .line 92
    .line 93
    new-instance v6, LA2/b;

    .line 94
    .line 95
    invoke-direct {v6, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 96
    .line 97
    .line 98
    :cond_4
    iput-object v6, v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->p:LA2/b;

    .line 99
    .line 100
    return-void
.end method


# virtual methods
.method public final H()LS2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->A1:I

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

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->p:LA2/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LA2/b;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->p:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->o:LN4/Q;

    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->H()LS2/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/p;->f()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->u7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    move-object v4, p2

    .line 16
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 17
    .line 18
    sget p2, Le/f;->m2:I

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    move-object v5, p2

    .line 25
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 26
    .line 27
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 28
    .line 29
    sget v0, Le/f;->l2:I

    .line 30
    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {p2, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget v1, Le/f;->z9:I

    .line 48
    .line 49
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    sget v2, Le/f;->m9:I

    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {v5, v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 76
    .line 77
    .line 78
    sget p2, Le/f;->V5:I

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    move-object v1, p2

    .line 85
    check-cast v1, Landroid/widget/ImageView;

    .line 86
    .line 87
    sget p2, Le/f;->U7:I

    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    move-object v3, p1

    .line 94
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;->H()LS2/c;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1}, LS2/c;->g()Lg5/l;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    const-string v0, "getViewLifecycleOwner(...)"

    .line 109
    .line 110
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;

    .line 114
    .line 115
    move-object v0, v6

    .line 116
    move-object v2, p0

    .line 117
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$b;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 118
    .line 119
    .line 120
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$c;

    .line 121
    .line 122
    invoke-direct {v0, v6}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredWebsitesFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p2, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method
