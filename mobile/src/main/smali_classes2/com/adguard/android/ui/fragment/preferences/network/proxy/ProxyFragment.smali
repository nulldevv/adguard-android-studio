.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;
.super LP1/j;
.source "ProxyFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0003R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u001e\u001a\u0004\u0008$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u0006/"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "LC5/b;",
        "LS2/g$a;",
        "holder",
        "Le7/E;",
        "L",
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
        "LS2/g;",
        "n",
        "Le7/g;",
        "J",
        "()LS2/g;",
        "vm",
        "LD1/h;",
        "o",
        "I",
        "()LD1/h;",
        "links",
        "LA2/b;",
        "p",
        "LA2/b;",
        "transitiveWarningHandler",
        "LN4/Q;",
        "q",
        "LN4/Q;",
        "recyclerAssistant",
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

.field public final o:Le7/g;

.field public p:LA2/b;

.field public q:LN4/Q;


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
    new-instance v2, Lp2/d;

    .line 7
    .line 8
    invoke-direct {v2, p0}, Lp2/d;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$a;

    .line 12
    .line 13
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$a;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const/4 v5, 0x4

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    move-object v0, v7

    .line 20
    move-object v1, p0

    .line 21
    invoke-direct/range {v0 .. v6}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->m:Lo2/u;

    .line 25
    .line 26
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$h;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$h;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$i;

    .line 33
    .line 34
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$i;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 35
    .line 36
    .line 37
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 38
    .line 39
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$j;

    .line 40
    .line 41
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$j;-><init>(Lt7/a;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const-class v3, LS2/g;

    .line 49
    .line 50
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$k;

    .line 55
    .line 56
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$k;-><init>(Le7/g;)V

    .line 57
    .line 58
    .line 59
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$l;

    .line 60
    .line 61
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$l;-><init>(Lt7/a;Le7/g;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->n:Le7/g;

    .line 69
    .line 70
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$g;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$g;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->o:Le7/g;

    .line 82
    .line 83
    return-void
.end method

.method public static synthetic B(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->K(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)LA2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->p:LA2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->q:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->L(LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final I()LD1/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LD1/h;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final K(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p2, "$view"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "this$0"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string p2, "getContext(...)"

    .line 18
    .line 19
    invoke-static {v1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->I()LD1/h;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, LD1/h;->y()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/16 v5, 0x8

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    move-object v3, p0

    .line 35
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private final L(LC5/b;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LS2/g$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->p:LA2/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    new-instance v15, LA2/a;

    .line 16
    .line 17
    sget v2, Le/l;->Tq:I

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    sget v2, Le/l;->Sq:I

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$d;

    .line 30
    .line 31
    invoke-direct {v5, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)V

    .line 32
    .line 33
    .line 34
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$e;

    .line 35
    .line 36
    invoke-direct {v6, v0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)V

    .line 37
    .line 38
    .line 39
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$f;

    .line 40
    .line 41
    move-object/from16 v1, p1

    .line 42
    .line 43
    invoke-direct {v7, v1}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$f;-><init>(LC5/b;)V

    .line 44
    .line 45
    .line 46
    const/16 v13, 0x3e0

    .line 47
    .line 48
    const/4 v14, 0x0

    .line 49
    const/4 v8, 0x0

    .line 50
    const/4 v9, 0x0

    .line 51
    const/4 v10, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    const/4 v12, 0x0

    .line 54
    move-object v2, v15

    .line 55
    invoke-direct/range {v2 .. v14}, LA2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v15}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    new-instance v3, LA2/b;

    .line 69
    .line 70
    invoke-direct {v3, v2, v1}, LA2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 v3, 0x0

    .line 75
    :goto_0
    iput-object v3, v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->p:LA2/b;

    .line 76
    .line 77
    return-void
.end method


# virtual methods
.method public final J()LS2/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LS2/g;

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
    sget p3, Le/g;->J1:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->p:LA2/b;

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->p:LA2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->q:LN4/Q;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->J()LS2/g;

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
    sget p2, Le/f;->m2:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    move-object v5, p2

    .line 16
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    invoke-virtual {v5, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 20
    .line 21
    .line 22
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 23
    .line 24
    sget v0, Le/f;->l2:I

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {p2, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget v1, Le/f;->V5:I

    .line 43
    .line 44
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget v2, Le/f;->z9:I

    .line 49
    .line 50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget v3, Le/f;->m9:I

    .line 55
    .line 56
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    filled-new-array {v1, v2, v3}, [Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    invoke-virtual {v5, v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 77
    .line 78
    .line 79
    sget p2, Le/f;->x7:I

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    move-object v4, p2

    .line 86
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 87
    .line 88
    sget p2, Le/f;->V5:I

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    const-string v0, "findViewById(...)"

    .line 95
    .line 96
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    move-object v2, p2

    .line 100
    check-cast v2, Landroid/widget/ImageView;

    .line 101
    .line 102
    sget p2, Le/f;->U7:I

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    move-object v3, p2

    .line 109
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 110
    .line 111
    sget p2, Le/f;->c6:I

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    check-cast p2, Landroid/widget/ImageView;

    .line 118
    .line 119
    new-instance v0, La2/e;

    .line 120
    .line 121
    invoke-direct {v0, p1, p0}, La2/e;-><init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;->J()LS2/g;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, LS2/g;->g()Lg5/l;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    const-string v0, "getViewLifecycleOwner(...)"

    .line 140
    .line 141
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;

    .line 145
    .line 146
    move-object v0, v6

    .line 147
    move-object v1, p0

    .line 148
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment;Landroid/widget/ImageView;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 149
    .line 150
    .line 151
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$c;

    .line 152
    .line 153
    invoke-direct {v0, v6}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, p2, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 157
    .line 158
    .line 159
    return-void
.end method
