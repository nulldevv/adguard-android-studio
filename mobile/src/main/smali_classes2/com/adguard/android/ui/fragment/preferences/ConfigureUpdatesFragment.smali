.class public final Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;
.super LP1/j;
.source "ConfigureUpdatesFragment.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J%\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0003J-\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u0003R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010,\u00a8\u0006."
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/View;",
        "option",
        "Le7/E;",
        "L",
        "(Landroid/view/View;)V",
        "view",
        "LC5/b;",
        "LI2/q$b;",
        "holder",
        "N",
        "(Landroid/view/View;LC5/b;)V",
        "K",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onDestroyView",
        "Lo2/u;",
        "m",
        "Lo2/u;",
        "catalogHost",
        "LI2/q;",
        "n",
        "Le7/g;",
        "J",
        "()LI2/q;",
        "vm",
        "LN4/Q;",
        "o",
        "LN4/Q;",
        "assistant",
        "Lz2/b;",
        "p",
        "Lz2/b;",
        "serialSnackHandler",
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

.field public p:Lz2/b;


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
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$a;

    .line 7
    .line 8
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$a;-><init>(Ljava/lang/Object;)V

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
    iput-object v7, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->m:Lo2/u;

    .line 21
    .line 22
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$o;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$o;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$p;

    .line 29
    .line 30
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$p;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 31
    .line 32
    .line 33
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 34
    .line 35
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$q;

    .line 36
    .line 37
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$q;-><init>(Lt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-class v3, LI2/q;

    .line 45
    .line 46
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$r;

    .line 51
    .line 52
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$r;-><init>(Le7/g;)V

    .line 53
    .line 54
    .line 55
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$s;

    .line 56
    .line 57
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$s;-><init>(Lt7/a;Le7/g;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->n:Le7/g;

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic B(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->M(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)Lo2/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->m:Lo2/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)LI2/q;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->J()LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->K()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->o:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;Landroid/view/View;LC5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->N(Landroid/view/View;LC5/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final K()V
    .locals 3

    .line 1
    sget v0, Le/f;->i:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    invoke-static {p0, v0, v1, v2, v1}, LZ4/k;->p(LZ4/k;ILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final L(Landroid/view/View;)V
    .locals 2

    .line 1
    sget v0, Le/h;->w:I

    .line 2
    .line 3
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$d;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LW1/X;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LW1/X;-><init>(LL4/b;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static final M(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "$popup"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, LL4/b;->show()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private final N(Landroid/view/View;LC5/b;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LI2/q$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    sget v3, Le/l;->M4:I

    .line 10
    .line 11
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget v3, Le/l;->L4:I

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$f;

    .line 26
    .line 27
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$f;-><init>(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$g;

    .line 31
    .line 32
    invoke-direct {v7, v0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$g;-><init>(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lz2/a;

    .line 36
    .line 37
    sget-object v9, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$h;->e:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$h;

    .line 38
    .line 39
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$i;

    .line 40
    .line 41
    invoke-direct {v10, v0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V

    .line 42
    .line 43
    .line 44
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$j;

    .line 45
    .line 46
    invoke-direct {v12, v1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$j;-><init>(LC5/b;)V

    .line 47
    .line 48
    .line 49
    const/16 v13, 0x40

    .line 50
    .line 51
    const/4 v14, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object v4, v2

    .line 54
    invoke-direct/range {v4 .. v14}, Lz2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    sget v4, Le/l;->O4:I

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sget v4, Le/l;->N4:I

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    new-instance v3, Lz2/a;

    .line 78
    .line 79
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$k;

    .line 80
    .line 81
    invoke-direct {v8, v0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$k;-><init>(Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;)V

    .line 82
    .line 83
    .line 84
    sget-object v9, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$l;->e:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$l;

    .line 85
    .line 86
    sget-object v10, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$m;->e:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$m;

    .line 87
    .line 88
    sget-object v11, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$n;->e:Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$n;

    .line 89
    .line 90
    new-instance v13, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$e;

    .line 91
    .line 92
    invoke-direct {v13, v1}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$e;-><init>(LC5/b;)V

    .line 93
    .line 94
    .line 95
    const/16 v14, 0x40

    .line 96
    .line 97
    const/4 v15, 0x0

    .line 98
    const/4 v12, 0x0

    .line 99
    move-object v5, v3

    .line 100
    invoke-direct/range {v5 .. v15}, Lz2/a;-><init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {v2, v3}, [Lz2/a;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iget-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->p:Lz2/b;

    .line 112
    .line 113
    if-nez v2, :cond_0

    .line 114
    .line 115
    new-instance v2, Lz2/b;

    .line 116
    .line 117
    move-object/from16 v3, p1

    .line 118
    .line 119
    invoke-direct {v2, v3, v1}, Lz2/b;-><init>(Landroid/view/View;Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    iput-object v2, v0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->p:Lz2/b;

    .line 123
    .line 124
    :cond_0
    iget-object v1, v0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->p:Lz2/b;

    .line 125
    .line 126
    if-eqz v1, :cond_1

    .line 127
    .line 128
    invoke-virtual {v1}, Lz2/b;->d()Z

    .line 129
    .line 130
    .line 131
    :cond_1
    return-void
.end method


# virtual methods
.method public final J()LI2/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/q;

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
    sget p3, Le/g;->v0:I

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
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->p:Lz2/b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lz2/b;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->p:Lz2/b;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->o:LN4/Q;

    .line 15
    .line 16
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->J()LI2/q;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, LI2/q;->j(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->J()LI2/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, LI2/p;->f()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 9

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
    sget p2, Le/f;->i7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->L(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    sget p2, Le/f;->m2:I

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    move-object v6, p2

    .line 28
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-virtual {v6, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 32
    .line 33
    .line 34
    sget-object p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 35
    .line 36
    sget v0, Le/f;->l2:I

    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {p2, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sget v1, Le/f;->V5:I

    .line 55
    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    sget v2, Le/f;->z9:I

    .line 61
    .line 62
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-static {p2, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-static {p2}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {v6, v0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 83
    .line 84
    .line 85
    sget p2, Le/f;->u7:I

    .line 86
    .line 87
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    sget p2, Le/f;->V5:I

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    move-object v1, p2

    .line 98
    check-cast v1, Landroid/widget/ImageView;

    .line 99
    .line 100
    sget p2, Le/f;->U7:I

    .line 101
    .line 102
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    move-object v4, p2

    .line 107
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;->J()LI2/q;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p2}, LI2/q;->h()Lg5/l;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 118
    .line 119
    .line 120
    move-result-object v7

    .line 121
    const-string v0, "getViewLifecycleOwner(...)"

    .line 122
    .line 123
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;

    .line 127
    .line 128
    move-object v0, v8

    .line 129
    move-object v2, p0

    .line 130
    move-object v3, p1

    .line 131
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$b;-><init>(Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 132
    .line 133
    .line 134
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$c;

    .line 135
    .line 136
    invoke-direct {p1, v8}, Lcom/adguard/android/ui/fragment/preferences/ConfigureUpdatesFragment$c;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p2, v7, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method
