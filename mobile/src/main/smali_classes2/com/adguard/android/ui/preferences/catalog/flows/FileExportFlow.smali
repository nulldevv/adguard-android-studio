.class public final Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;
.super Ljava/lang/Object;
.source "FileExportFlow.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J+\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010%\u001a\u0004\u0008+\u0010,R\"\u00102\u001a\u0010\u0012\u000c\u0012\n /*\u0004\u0018\u00010\u00150\u00150.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0016\u00108\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020>0=j\u0008\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006C"
    }
    d2 = {
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "",
        "Landroidx/fragment/app/Fragment;",
        "fragment",
        "Lp2/b;",
        "kind",
        "<init>",
        "(Landroidx/fragment/app/Fragment;Lp2/b;)V",
        "Le7/E;",
        "u",
        "()V",
        "Landroid/net/Uri;",
        "uri",
        "r",
        "(Landroid/net/Uri;)V",
        "",
        "percentage",
        "o",
        "(I)V",
        "",
        "success",
        "",
        "path",
        "p",
        "(ZLjava/lang/String;Landroid/net/Uri;)V",
        "t",
        "initialPercent",
        "Lb5/b;",
        "q",
        "(I)Lb5/b;",
        "l",
        "a",
        "Landroidx/fragment/app/Fragment;",
        "b",
        "Lp2/b;",
        "Lm3/e;",
        "c",
        "Le7/g;",
        "m",
        "()Lm3/e;",
        "bus",
        "Lq0/a;",
        "d",
        "n",
        "()Lq0/a;",
        "logManager",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "kotlin.jvm.PlatformType",
        "e",
        "Landroidx/activity/result/ActivityResultLauncher;",
        "picker",
        "f",
        "Lb5/b;",
        "progress",
        "g",
        "Z",
        "isRunning",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;",
        "h",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;",
        "pendingResult",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "i",
        "Ljava/util/ArrayList;",
        "subscriptions",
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
.field public final a:Landroidx/fragment/app/Fragment;

.field public final b:Lp2/b;

.field public final c:Le7/g;

.field public final d:Le7/g;

.field public final e:Landroidx/activity/result/ActivityResultLauncher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/activity/result/ActivityResultLauncher<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lb5/b;

.field public g:Z

.field public h:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

.field public final i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Lp2/b;)V
    .locals 4

    .line 1
    const-string v0, "fragment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kind"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 17
    .line 18
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$i;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$i;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->c:Le7/g;

    .line 31
    .line 32
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$j;

    .line 33
    .line 34
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$j;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->d:Le7/g;

    .line 42
    .line 43
    new-instance v0, Landroidx/activity/result/contract/ActivityResultContracts$CreateDocument;

    .line 44
    .line 45
    const-string v1, "*/*"

    .line 46
    .line 47
    invoke-direct {v0, v1}, Landroidx/activity/result/contract/ActivityResultContracts$CreateDocument;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lp2/a;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lp2/a;-><init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/Fragment;->registerForActivityResult(Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "registerForActivityResult(...)"

    .line 60
    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->e:Landroidx/activity/result/ActivityResultLauncher;

    .line 65
    .line 66
    new-instance v0, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->i:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->m()Lm3/e;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    new-instance v2, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$a;

    .line 78
    .line 79
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$a;-><init>(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance v3, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$b;

    .line 83
    .line 84
    invoke-direct {v3, p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$b;-><init>(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, v1, v2, v3}, Lp2/b;->k(Lm3/e;Lkotlin/jvm/functions/Function1;Lt7/o;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-static {v0, p2}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/LiveData;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$c;-><init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V

    .line 101
    .line 102
    .line 103
    new-instance v1, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$e;

    .line 104
    .line 105
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$e;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, p1, v1}, Landroidx/lifecycle/LiveData;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getLifecycle()Landroidx/lifecycle/Lifecycle;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    new-instance p2, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;

    .line 116
    .line 117
    invoke-direct {p2, p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$4;-><init>(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, p2}, Landroidx/lifecycle/Lifecycle;->addObserver(Landroidx/lifecycle/LifecycleObserver;)V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->s(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Landroid/net/Uri;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic b(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->l()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic c(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lm3/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->m()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic d(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Landroidx/fragment/app/Fragment;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic e(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lp2/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic f(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->h:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;)Ljava/util/ArrayList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->i:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->o(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;ZLjava/lang/String;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->p(ZLjava/lang/String;Landroid/net/Uri;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->h:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic k(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;ZLjava/lang/String;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->t(ZLjava/lang/String;Landroid/net/Uri;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final s(Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Landroid/net/Uri;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->r(Landroid/net/Uri;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->f:Lb5/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->f:Lb5/b;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Lp2/b;->d()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x1

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    :cond_2
    :goto_0
    return-void
.end method

.method public final m()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->c:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public final n()Lq0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->d:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lq0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public final o(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    const/16 v0, 0x64

    .line 4
    .line 5
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->f:Lb5/b;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->q(I)Lb5/b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {v0, p1}, Lb5/b;->f(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->l()V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method public final p(ZLjava/lang/String;Landroid/net/Uri;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 5
    .line 6
    invoke-virtual {v0}, Lp2/b;->d()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

    .line 34
    .line 35
    invoke-direct {v0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;-><init>(ZLjava/lang/String;Landroid/net/Uri;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->h:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$d;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->t(ZLjava/lang/String;Landroid/net/Uri;)V

    .line 42
    .line 43
    .line 44
    :goto_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->m()Lm3/e;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 49
    .line 50
    invoke-virtual {p2}, Lp2/b;->g()Lkotlin/reflect/KClass;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-interface {p1, p2}, Lm3/e;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final q(I)Lb5/b;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    new-instance v1, La5/i;

    .line 10
    .line 11
    invoke-direct {v1, v0}, La5/i;-><init>(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 15
    .line 16
    invoke-virtual {v0}, Lp2/b;->f()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {v1, v0}, La5/b;->r(I)La5/b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, La5/i;

    .line 25
    .line 26
    invoke-virtual {v0}, La5/b;->j()Lb5/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lb5/b;

    .line 31
    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0, p1}, Lb5/b;->e(I)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->f:Lb5/b;

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 42
    return-object p1
.end method

.method public final r(Landroid/net/Uri;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    iput-boolean v1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->g:Z

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 17
    .line 18
    invoke-virtual {v2}, Lp2/b;->d()Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 25
    .line 26
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    invoke-virtual {v2, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 34
    .line 35
    .line 36
    :cond_3
    :goto_0
    iget-object v1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->n()Lq0/a;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2, v0, p1}, Lp2/b;->b(Lq0/a;Landroid/content/Context;Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final t(ZLjava/lang/String;Landroid/net/Uri;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-eqz p1, :cond_1

    .line 11
    .line 12
    new-instance p1, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;

    .line 13
    .line 14
    invoke-direct {p1, p3, p0, p2, v0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$h;-><init>(Landroid/net/Uri;Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;Ljava/lang/String;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    new-instance p3, La5/h;

    .line 18
    .line 19
    invoke-direct {p3, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 23
    .line 24
    invoke-virtual {v0}, Lp2/b;->c()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    new-instance v1, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$f;

    .line 29
    .line 30
    invoke-direct {v1, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$f;-><init>(Lt7/a;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0, v1}, La5/e;->D(ILkotlin/jvm/functions/Function1;)La5/e;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    check-cast p3, La5/h;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->a:Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 42
    .line 43
    invoke-virtual {v1}, Lp2/b;->j()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const/4 v4, 0x4

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$g;

    .line 59
    .line 60
    invoke-direct {v0, p1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow$g;-><init>(Lt7/a;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p3, p2, v0}, La5/b;->u(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, La5/h;

    .line 68
    .line 69
    const/16 p2, 0x1388

    .line 70
    .line 71
    invoke-virtual {p1, p2}, La5/b;->k(I)La5/b;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    check-cast p1, La5/h;

    .line 76
    .line 77
    invoke-virtual {p1}, La5/b;->y()V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    new-instance p1, La5/h;

    .line 82
    .line 83
    invoke-direct {p1, v0}, La5/h;-><init>(Landroid/view/View;)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 87
    .line 88
    invoke-virtual {p2}, Lp2/b;->e()I

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    invoke-virtual {p1, p2}, La5/b;->r(I)La5/b;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, La5/h;

    .line 97
    .line 98
    invoke-virtual {p1}, La5/b;->y()V

    .line 99
    .line 100
    .line 101
    :goto_0
    return-void
.end method

.method public final u()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->g:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->e:Landroidx/activity/result/ActivityResultLauncher;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->b:Lp2/b;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;->n()Lq0/a;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Lp2/b;->a(Lq0/a;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroidx/activity/result/ActivityResultLauncher;->launch(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
