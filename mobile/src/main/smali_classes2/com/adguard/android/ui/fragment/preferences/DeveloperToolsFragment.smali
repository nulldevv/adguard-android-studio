.class public final Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;
.super LP1/j;
.source "DeveloperToolsFragment.kt"

# interfaces
.implements Lb2/w;
.implements Lb2/k0;
.implements LB2/a;
.implements Lu2/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;,
        Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0005_`abcB\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0007J%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u001a0\u0019*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00082\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J-\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020!2\u0008\u0010$\u001a\u0004\u0018\u00010#2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008%\u0010&J!\u0010\'\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u000f\u0010)\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0007J\u000f\u0010*\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008*\u0010\u0007J\u0017\u0010,\u001a\u00020\u00082\u0006\u0010+\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008,\u0010 J)\u00102\u001a\u00020\u00082\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0008\u00101\u001a\u0004\u0018\u000100H\u0016\u00a2\u0006\u0004\u00082\u00103J-\u00108\u001a\u00020\u00082\u0006\u0010.\u001a\u00020-2\u000c\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u0012042\u0006\u00107\u001a\u000206H\u0016\u00a2\u0006\u0004\u00088\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008A\u0010<\u001a\u0004\u0008B\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008F\u0010<\u001a\u0004\u0008G\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008K\u0010<\u001a\u0004\u0008L\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\\u00a8\u0006f\u00b2\u0006\u000c\u0010e\u001a\u00020d8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;",
        "LP1/j;",
        "Lb2/w;",
        "Lb2/k0;",
        "LB2/a;",
        "Lu2/f;",
        "<init>",
        "()V",
        "Le7/E;",
        "T",
        "Landroid/view/View;",
        "view",
        "LC5/b;",
        "LI2/s$b;",
        "holder",
        "LN4/Q;",
        "U",
        "(Landroid/view/View;LC5/b;)LN4/Q;",
        "",
        "privacyUrl",
        "sourceView",
        "V",
        "(Ljava/lang/String;Landroid/view/View;)V",
        "W",
        "(Landroid/view/View;)V",
        "",
        "LN4/S;",
        "N",
        "(LI2/s$b;)Ljava/util/List;",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreate",
        "(Landroid/os/Bundle;)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onDestroyView",
        "onResume",
        "outState",
        "onSaveInstanceState",
        "",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "",
        "permissions",
        "",
        "grantResults",
        "onRequestPermissionsResult",
        "(I[Ljava/lang/String;[I)V",
        "LI2/s;",
        "m",
        "Le7/g;",
        "R",
        "()LI2/s;",
        "vm",
        "LN2/b;",
        "n",
        "P",
        "()LN2/b;",
        "importViewModel",
        "Lp0/a;",
        "o",
        "Q",
        "()Lp0/a;",
        "localizationManager",
        "Ll4/c;",
        "p",
        "O",
        "()Ll4/c;",
        "fsAdapter",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "q",
        "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;",
        "logsExport",
        "LO2/l;",
        "r",
        "LO2/l;",
        "savedPendingImport",
        "s",
        "LN4/Q;",
        "assistant",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "t",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "u",
        "a",
        "b",
        "c",
        "d",
        "e",
        "LN2/a;",
        "expVm",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final u:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

.field public r:LO2/l;

.field public s:LN4/Q;

.field public t:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->u:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$a0;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b0;

    .line 11
    .line 12
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b0;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 16
    .line 17
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c0;

    .line 18
    .line 19
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c0;-><init>(Lt7/a;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-class v4, LI2/s;

    .line 27
    .line 28
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d0;

    .line 33
    .line 34
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d0;-><init>(Le7/g;)V

    .line 35
    .line 36
    .line 37
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e0;

    .line 38
    .line 39
    invoke-direct {v6, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e0;-><init>(Lt7/a;Le7/g;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->m:Le7/g;

    .line 47
    .line 48
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$f0;

    .line 49
    .line 50
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$f0;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g0;

    .line 54
    .line 55
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g0;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 56
    .line 57
    .line 58
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$h0;

    .line 59
    .line 60
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$h0;-><init>(Lt7/a;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const-class v3, LN2/b;

    .line 68
    .line 69
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$i0;

    .line 74
    .line 75
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$i0;-><init>(Le7/g;)V

    .line 76
    .line 77
    .line 78
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Z;

    .line 79
    .line 80
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Z;-><init>(Lt7/a;Le7/g;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->n:Le7/g;

    .line 88
    .line 89
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 90
    .line 91
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$X;

    .line 92
    .line 93
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$X;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->o:Le7/g;

    .line 101
    .line 102
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Y;

    .line 103
    .line 104
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Y;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->p:Le7/g;

    .line 112
    .line 113
    new-instance v0, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 114
    .line 115
    sget-object v1, Lp2/b$b;->i:Lp2/b$b;

    .line 116
    .line 117
    invoke-direct {v0, p0, v1}, Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;-><init>(Landroidx/fragment/app/Fragment;Lp2/b;)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->q:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 121
    .line 122
    return-void
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LI2/s$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->N(LI2/s$b;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->s:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lp0/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->Q()Lp0/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->q:Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->t:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LI2/s;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->R()LI2/s;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->T()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->s:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->U(Landroid/view/View;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->V(Ljava/lang/String;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->W(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Q()Lp0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lp0/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final S(Le7/g;)LN2/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le7/g<",
            "LN2/a;",
            ">;)",
            "LN2/a;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LN2/a;

    .line 6
    .line 7
    return-object p0
.end method

.method private final U(Landroid/view/View;LC5/b;)LN4/Q;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LC5/b<",
            "LI2/s$b;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    sget v1, Le/f;->U7:I

    .line 2
    .line 3
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$U;

    .line 4
    .line 5
    invoke-direct {v3, p2, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$U;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 6
    .line 7
    .line 8
    const/4 v4, 0x4

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    invoke-static/range {v0 .. v5}, LN4/K;->c(Landroid/view/View;ILN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method


# virtual methods
.method public final N(LI2/s$b;)Ljava/util/List;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI2/s$b;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v8

    .line 9
    if-nez v8, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 17
    .line 18
    sget v0, Le/l;->tz:I

    .line 19
    .line 20
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$p;

    .line 21
    .line 22
    invoke-direct {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v9, v6, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 26
    .line 27
    .line 28
    new-instance v10, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 29
    .line 30
    sget v0, Le/l;->gz:I

    .line 31
    .line 32
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$z;

    .line 33
    .line 34
    invoke-direct {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$z;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 35
    .line 36
    .line 37
    invoke-direct {v10, v6, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 38
    .line 39
    .line 40
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 41
    .line 42
    sget v0, Le/l;->nz:I

    .line 43
    .line 44
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$A;

    .line 45
    .line 46
    invoke-direct {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$A;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {v11, v6, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 50
    .line 51
    .line 52
    new-instance v12, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 53
    .line 54
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->p()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    sget v3, Le/l;->vz:I

    .line 59
    .line 60
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$B;

    .line 61
    .line 62
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$B;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 63
    .line 64
    .line 65
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$C;

    .line 66
    .line 67
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$C;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 68
    .line 69
    .line 70
    move-object v0, v12

    .line 71
    move-object/from16 v1, p0

    .line 72
    .line 73
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 74
    .line 75
    .line 76
    new-instance v13, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 77
    .line 78
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->a()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    sget v3, Le/l;->ez:I

    .line 83
    .line 84
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$D;

    .line 85
    .line 86
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$D;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 87
    .line 88
    .line 89
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$E;

    .line 90
    .line 91
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$E;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 92
    .line 93
    .line 94
    move-object v0, v13

    .line 95
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 96
    .line 97
    .line 98
    new-instance v14, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->n()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    sget v3, Le/l;->uz:I

    .line 105
    .line 106
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$F;

    .line 107
    .line 108
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$F;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 109
    .line 110
    .line 111
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$G;

    .line 112
    .line 113
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$G;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 114
    .line 115
    .line 116
    move-object v0, v14

    .line 117
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 118
    .line 119
    .line 120
    new-instance v15, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 121
    .line 122
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->c()Z

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    sget v3, Le/l;->fz:I

    .line 127
    .line 128
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$f;

    .line 129
    .line 130
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$f;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 131
    .line 132
    .line 133
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;

    .line 134
    .line 135
    invoke-direct {v5, v7, v6, v8}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$g;-><init>(LI2/s$b;Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroidx/fragment/app/FragmentActivity;)V

    .line 136
    .line 137
    .line 138
    move-object v0, v15

    .line 139
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 140
    .line 141
    .line 142
    new-instance v16, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 143
    .line 144
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->e()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    sget v3, Le/l;->jz:I

    .line 149
    .line 150
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$h;

    .line 151
    .line 152
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 153
    .line 154
    .line 155
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$i;

    .line 156
    .line 157
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 158
    .line 159
    .line 160
    move-object/from16 v0, v16

    .line 161
    .line 162
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 163
    .line 164
    .line 165
    new-instance v17, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 166
    .line 167
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->d()Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    sget v3, Le/l;->iz:I

    .line 172
    .line 173
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$j;

    .line 174
    .line 175
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 176
    .line 177
    .line 178
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$k;

    .line 179
    .line 180
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 181
    .line 182
    .line 183
    move-object/from16 v0, v17

    .line 184
    .line 185
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 186
    .line 187
    .line 188
    new-instance v18, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 189
    .line 190
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->f()Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    sget v3, Le/l;->kz:I

    .line 195
    .line 196
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$l;

    .line 197
    .line 198
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 199
    .line 200
    .line 201
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$m;

    .line 202
    .line 203
    invoke-direct {v5, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$m;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v0, v18

    .line 207
    .line 208
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 209
    .line 210
    .line 211
    new-instance v19, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 212
    .line 213
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->i()Z

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    sget v3, Le/l;->oz:I

    .line 218
    .line 219
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$n;

    .line 220
    .line 221
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 222
    .line 223
    .line 224
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$o;

    .line 225
    .line 226
    invoke-direct {v5, v7, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$o;-><init>(LI2/s$b;Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 227
    .line 228
    .line 229
    move-object/from16 v0, v19

    .line 230
    .line 231
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 232
    .line 233
    .line 234
    new-instance v20, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 235
    .line 236
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->g()Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    sget v3, Le/l;->wz:I

    .line 241
    .line 242
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$q;

    .line 243
    .line 244
    invoke-direct {v4, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 245
    .line 246
    .line 247
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$r;

    .line 248
    .line 249
    invoke-direct {v5, v7, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$r;-><init>(LI2/s$b;Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 250
    .line 251
    .line 252
    move-object/from16 v0, v20

    .line 253
    .line 254
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 255
    .line 256
    .line 257
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;

    .line 258
    .line 259
    sget v0, Le/l;->rz:I

    .line 260
    .line 261
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->k()Lcom/adguard/android/storage/LogLevel;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$s;

    .line 266
    .line 267
    invoke-direct {v2, v6, v8, v7}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroidx/fragment/app/FragmentActivity;LI2/s$b;)V

    .line 268
    .line 269
    .line 270
    invoke-direct {v5, v6, v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V

    .line 271
    .line 272
    .line 273
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 274
    .line 275
    sget v0, Le/l;->lz:I

    .line 276
    .line 277
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$t;

    .line 278
    .line 279
    invoke-direct {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$t;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 280
    .line 281
    .line 282
    invoke-direct {v8, v6, v0, v1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 283
    .line 284
    .line 285
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;

    .line 286
    .line 287
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->q()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    sget v1, Le/l;->hz:I

    .line 292
    .line 293
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$u;

    .line 294
    .line 295
    invoke-direct {v2, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$u;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 296
    .line 297
    .line 298
    invoke-direct {v4, v6, v0, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILkotlin/jvm/functions/Function1;)V

    .line 299
    .line 300
    .line 301
    new-instance v21, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;

    .line 302
    .line 303
    invoke-virtual/range {p1 .. p1}, LI2/s$b;->m()Z

    .line 304
    .line 305
    .line 306
    move-result v2

    .line 307
    sget v3, Le/l;->sz:I

    .line 308
    .line 309
    new-instance v7, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$v;

    .line 310
    .line 311
    invoke-direct {v7, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$v;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 312
    .line 313
    .line 314
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$w;

    .line 315
    .line 316
    invoke-direct {v1, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$w;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 317
    .line 318
    .line 319
    move-object/from16 v0, v21

    .line 320
    .line 321
    move-object/from16 v22, v1

    .line 322
    .line 323
    move-object/from16 v1, p0

    .line 324
    .line 325
    move-object/from16 v23, v4

    .line 326
    .line 327
    move-object v4, v7

    .line 328
    move-object v7, v5

    .line 329
    move-object/from16 v5, v22

    .line 330
    .line 331
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V

    .line 332
    .line 333
    .line 334
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 335
    .line 336
    sget v1, Le/l;->pz:I

    .line 337
    .line 338
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$x;

    .line 339
    .line 340
    invoke-direct {v2, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$x;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 341
    .line 342
    .line 343
    invoke-direct {v0, v6, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 344
    .line 345
    .line 346
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;

    .line 347
    .line 348
    sget v2, Le/l;->mz:I

    .line 349
    .line 350
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;

    .line 351
    .line 352
    invoke-direct {v3, v6}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 353
    .line 354
    .line 355
    invoke-direct {v1, v6, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V

    .line 356
    .line 357
    .line 358
    const/16 v2, 0x12

    .line 359
    .line 360
    new-array v2, v2, [LN4/S;

    .line 361
    .line 362
    const/4 v3, 0x0

    .line 363
    aput-object v9, v2, v3

    .line 364
    .line 365
    const/4 v3, 0x1

    .line 366
    aput-object v10, v2, v3

    .line 367
    .line 368
    const/4 v3, 0x2

    .line 369
    aput-object v11, v2, v3

    .line 370
    .line 371
    const/4 v3, 0x3

    .line 372
    aput-object v12, v2, v3

    .line 373
    .line 374
    const/4 v3, 0x4

    .line 375
    aput-object v13, v2, v3

    .line 376
    .line 377
    const/4 v3, 0x5

    .line 378
    aput-object v14, v2, v3

    .line 379
    .line 380
    const/4 v3, 0x6

    .line 381
    aput-object v15, v2, v3

    .line 382
    .line 383
    const/4 v3, 0x7

    .line 384
    aput-object v16, v2, v3

    .line 385
    .line 386
    const/16 v3, 0x8

    .line 387
    .line 388
    aput-object v17, v2, v3

    .line 389
    .line 390
    const/16 v3, 0x9

    .line 391
    .line 392
    aput-object v18, v2, v3

    .line 393
    .line 394
    const/16 v3, 0xa

    .line 395
    .line 396
    aput-object v19, v2, v3

    .line 397
    .line 398
    const/16 v3, 0xb

    .line 399
    .line 400
    aput-object v20, v2, v3

    .line 401
    .line 402
    const/16 v3, 0xc

    .line 403
    .line 404
    aput-object v7, v2, v3

    .line 405
    .line 406
    const/16 v3, 0xd

    .line 407
    .line 408
    aput-object v8, v2, v3

    .line 409
    .line 410
    const/16 v3, 0xe

    .line 411
    .line 412
    aput-object v23, v2, v3

    .line 413
    .line 414
    const/16 v3, 0xf

    .line 415
    .line 416
    aput-object v21, v2, v3

    .line 417
    .line 418
    const/16 v3, 0x10

    .line 419
    .line 420
    aput-object v0, v2, v3

    .line 421
    .line 422
    const/16 v0, 0x11

    .line 423
    .line 424
    aput-object v1, v2, v0

    .line 425
    .line 426
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    return-object v0
.end method

.method public final O()Ll4/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ll4/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final P()LN2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LN2/b;

    .line 8
    .line 9
    return-object v0
.end method

.method public final R()LI2/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/s;

    .line 8
    .line 9
    return-object v0
.end method

.method public final T()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LN2/b;->j0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LN2/b;->L()LO2/j;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LO2/j;->b()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, LO2/c;->f()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$R;

    .line 55
    .line 56
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$R;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    move-object v1, p0

    .line 61
    invoke-static/range {v1 .. v6}, Lb2/x;->l(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->r:LO2/l;

    .line 66
    .line 67
    if-nez v6, :cond_3

    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    invoke-virtual {v0}, LO2/j;->e()LO2/k;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    instance-of v1, v1, LO2/k$l;

    .line 75
    .line 76
    if-eqz v1, :cond_4

    .line 77
    .line 78
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$S;

    .line 89
    .line 90
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$S;-><init>(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    move-object v1, p0

    .line 95
    invoke-static/range {v1 .. v6}, Lb2/x;->l(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    const/4 v0, 0x0

    .line 100
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->r:LO2/l;

    .line 101
    .line 102
    :goto_0
    return-void
.end method

.method public final V(Ljava/lang/String;Landroid/view/View;)V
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
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$V;

    .line 9
    .line 10
    invoke-direct {v4, p0, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$V;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$W;

    .line 14
    .line 15
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$W;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 16
    .line 17
    .line 18
    const/16 v7, 0x20

    .line 19
    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    move-object v0, p0

    .line 23
    move-object v2, p2

    .line 24
    move-object v3, p1

    .line 25
    invoke-static/range {v0 .. v8}, LB2/b;->d(LB2/a;Landroid/app/Activity;Landroid/view/View;Ljava/lang/String;Lt7/a;Lt7/a;Lt7/a;ILjava/lang/Object;)Ly4/d;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final W(Landroid/view/View;)V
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
    const/16 v7, 0x3c

    .line 9
    .line 10
    const/4 v8, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move-object v2, p1

    .line 17
    invoke-static/range {v0 .. v8}, LB2/b;->b(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;ILjava/lang/Object;)Ly4/d;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/Fragment;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v0, -0x1

    .line 12
    if-eq p2, v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    if-eqz p3, :cond_6

    .line 16
    .line 17
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    if-nez v3, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/16 p2, 0x776

    .line 25
    .line 26
    if-eq p1, p2, :cond_4

    .line 27
    .line 28
    const/16 p2, 0xa32

    .line 29
    .line 30
    if-eq p1, p2, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$N;

    .line 38
    .line 39
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$N;-><init>(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    move-object v0, p0

    .line 44
    invoke-static/range {v0 .. v5}, Lb2/x;->l(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_4
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$H;

    .line 49
    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-direct {p1, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$H;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance p3, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$I;

    .line 55
    .line 56
    invoke-direct {p3, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$I;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 57
    .line 58
    .line 59
    sget-object v0, Le7/k;->NONE:Le7/k;

    .line 60
    .line 61
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$J;

    .line 62
    .line 63
    invoke-direct {v2, p3}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$J;-><init>(Lt7/a;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0, v2}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    const-class v0, LN2/a;

    .line 71
    .line 72
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$K;

    .line 77
    .line 78
    invoke-direct {v2, p3}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$K;-><init>(Le7/g;)V

    .line 79
    .line 80
    .line 81
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$L;

    .line 82
    .line 83
    invoke-direct {v4, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$L;-><init>(Lt7/a;Le7/g;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0, v0, v2, v4, p1}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->O()Ll4/c;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-interface {p2, v3}, Ll4/c;->e(Landroid/net/Uri;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    if-nez v5, :cond_5

    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->S(Le7/g;)LN2/a;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$M;

    .line 106
    .line 107
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$M;-><init>(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    move-object v0, p0

    .line 111
    invoke-static/range {v0 .. v5}, Lb2/x;->k(Lb2/w;Landroidx/activity/ComponentActivity;LN2/a;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    sget-object v0, LO2/l;->e:LO2/l$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LO2/l$a;->a(Landroid/os/Bundle;)LO2/l;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->r:LO2/l;

    .line 15
    .line 16
    return-void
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
    sget p3, Le/g;->B0:I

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
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->s:LN4/Q;

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 9

    .line 1
    const-string v0, "permissions"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "grantResults"

    .line 7
    .line 8
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    const/16 p2, 0x776

    .line 26
    .line 27
    if-eq p1, p2, :cond_2

    .line 28
    .line 29
    const/16 p2, 0xa32

    .line 30
    .line 31
    if-eq p1, p2, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$O;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->R()LI2/s;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-direct {v8, p2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$O;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/16 v4, 0xa32

    .line 44
    .line 45
    const/16 v5, 0x776

    .line 46
    .line 47
    move-object v0, p0

    .line 48
    move-object v2, p0

    .line 49
    move v6, p1

    .line 50
    move-object v7, p3

    .line 51
    invoke-static/range {v0 .. v8}, Lb2/x;->h(Lb2/w;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Landroid/view/View;III[ILt7/a;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->R()LI2/s;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LI2/s;->l()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->T()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, LN2/b;->L()LO2/j;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LO2/j;->c()LO2/m;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0}, LO2/j;->b()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    if-eqz v2, :cond_0

    .line 34
    .line 35
    new-instance v3, LO2/l;

    .line 36
    .line 37
    invoke-virtual {v0}, LO2/j;->d()Ljava/util/Set;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v2}, LO2/c;->f()Landroid/net/Uri;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v2}, LO2/c;->d()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-direct {v3, v0, v1, v4, v2}, LO2/l;-><init>(Ljava/util/Set;LO2/m;Landroid/net/Uri;Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->r:LO2/l;

    .line 54
    .line 55
    :goto_0
    if-eqz v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v3, p1}, LO2/l;->e(Landroid/os/Bundle;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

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
    sget p2, Le/f;->U7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->t:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    sget p2, Le/f;->m2:I

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 26
    .line 27
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 28
    .line 29
    sget v1, Le/f;->l2:I

    .line 30
    .line 31
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    sget v2, Le/f;->z9:I

    .line 48
    .line 49
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget v3, Le/f;->V5:I

    .line 54
    .line 55
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    filled-new-array {v2, v3}, [Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-static {v0, v2}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p2, v1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->i(Ljava/util/Map;Ljava/util/Map;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->R()LI2/s;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p2}, LI2/s;->k()Lg5/l;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v1, "getViewLifecycleOwner(...)"

    .line 91
    .line 92
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$P;

    .line 96
    .line 97
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$P;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;Landroid/view/View;)V

    .line 98
    .line 99
    .line 100
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$T;

    .line 101
    .line 102
    invoke-direct {p1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$T;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {p2}, Lcom/adguard/mobile/multikit/common/ui/extension/j;->a(Landroidx/lifecycle/LifecycleOwner;)LB3/b;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Q;

    .line 124
    .line 125
    invoke-direct {v0, p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$Q;-><init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, p2, v0}, LM5/b;->i(LB3/b;Lkotlin/jvm/functions/Function1;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, LN2/b;->L()LO2/j;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, LO2/j;->a()LO2/c;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-nez p1, :cond_0

    .line 144
    .line 145
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->P()LN2/b;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, LM5/b;->j()V

    .line 150
    .line 151
    .line 152
    :cond_0
    return-void
.end method
