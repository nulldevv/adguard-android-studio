.class public final Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;
.super LZ4/m;
.source "PreferencesFragment.kt"

# interfaces
.implements Lb2/w;
.implements Lu2/f;
.implements Lb2/s;
.implements Lb2/m0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;,
        Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0008\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001B\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000c\u001a\u00020\u000b2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00140\u0013*\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0006\u0012\u0002\u0008\u00030\u0014*\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u0007J!\u0010#\u001a\u00020\u001d2\u0008\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010&\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001fH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0019\u0010*\u001a\u00020\u001d2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J-\u00100\u001a\u0004\u0018\u00010\u001f2\u0006\u0010-\u001a\u00020,2\u0008\u0010/\u001a\u0004\u0018\u00010.2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0016\u00a2\u0006\u0004\u00080\u00101J!\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001f2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00106\u001a\u000205H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0019\u00108\u001a\u00020\u001d2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u0016\u00a2\u0006\u0004\u00088\u0010+J\u000f\u00109\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u00089\u0010\u0007J\u000f\u0010:\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008<\u0010\u0007J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008>\u0010+J)\u0010C\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u00082\u0006\u0010@\u001a\u00020\u00082\u0008\u0010B\u001a\u0004\u0018\u00010AH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ-\u0010J\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u00082\u000c\u0010G\u001a\u0008\u0012\u0004\u0012\u00020F0E2\u0006\u0010I\u001a\u00020HH\u0016\u00a2\u0006\u0004\u0008J\u0010KR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008W\u0010R\u001a\u0004\u0008X\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\\\u0010R\u001a\u0004\u0008]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008a\u0010R\u001a\u0004\u0008b\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008f\u0010R\u001a\u0004\u0008g\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008k\u0010R\u001a\u0004\u0008l\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008p\u0010R\u001a\u0004\u0008q\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008|\u0010}R\u0018\u0010\u007f\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008:\u0010}R\u0018\u0010\u0081\u0001\u001a\u00020F8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008S\u0010\u0080\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0086\u0001\u0010\u0087\u0001\u00a8\u0006\u0090\u0001\u00b2\u0006\u000e\u0010\u008f\u0001\u001a\u00030\u008e\u00018\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;",
        "LZ4/m;",
        "Lb2/w;",
        "Lu2/f;",
        "Lb2/s;",
        "Lb2/m0;",
        "<init>",
        "()V",
        "",
        "N",
        "()I",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "LC5/b;",
        "LR2/c$b;",
        "holder",
        "LN4/Q;",
        "a0",
        "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;",
        "",
        "LN4/S;",
        "d0",
        "(LR2/c$b;)Ljava/util/List;",
        "Lq2/c;",
        "",
        "V",
        "(Lq2/c;)Z",
        "c0",
        "(Lq2/c;)LN4/S;",
        "Le7/E;",
        "X",
        "Landroid/view/View;",
        "option",
        "LI2/P$a;",
        "configuration",
        "Y",
        "(Landroid/view/View;LI2/P$a;)V",
        "sourceView",
        "b0",
        "(LI2/P$a;Landroid/view/View;)V",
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
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Lz/e;",
        "O",
        "()Lz/e;",
        "onViewStateRestored",
        "onResume",
        "v",
        "()Z",
        "onDestroyView",
        "outState",
        "onSaveInstanceState",
        "requestCode",
        "resultCode",
        "Landroid/content/Intent;",
        "data",
        "onActivityResult",
        "(IILandroid/content/Intent;)V",
        "",
        "",
        "permissions",
        "",
        "grantResults",
        "onRequestPermissionsResult",
        "(I[Ljava/lang/String;[I)V",
        "Lo2/u;",
        "k",
        "Lo2/u;",
        "catalogHost",
        "Lm3/e;",
        "l",
        "Le7/g;",
        "w",
        "()Lm3/e;",
        "bus",
        "La1/a;",
        "m",
        "T",
        "()La1/a;",
        "settingsManager",
        "Ll4/c;",
        "n",
        "P",
        "()Ll4/c;",
        "fsAdapter",
        "LC2/c;",
        "o",
        "R",
        "()LC2/c;",
        "localeSwitchAssistant",
        "LI2/P;",
        "p",
        "U",
        "()LI2/P;",
        "vm",
        "LR2/c;",
        "q",
        "S",
        "()LR2/c;",
        "searchVm",
        "LN2/b;",
        "r",
        "Q",
        "()LN2/b;",
        "importViewModel",
        "LO2/l;",
        "s",
        "LO2/l;",
        "savedPendingImport",
        "t",
        "LN4/Q;",
        "recyclerAssistant",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "u",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "searchView",
        "collapsedSearchView",
        "Ljava/lang/String;",
        "searchQuery",
        "x",
        "I",
        "searchSelection",
        "Lg5/q;",
        "y",
        "Lg5/q;",
        "softInputModeAssistant",
        "z",
        "a",
        "b",
        "c",
        "d",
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
.field public static final z:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a;


# instance fields
.field public final k:Lo2/u;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public final p:Le7/g;

.field public final q:Le7/g;

.field public final r:Le7/g;

.field public s:LO2/l;

.field public t:LN4/Q;

.field public u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public w:Ljava/lang/String;

.field public x:I

.field public final y:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->z:Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lo2/u;

    .line 5
    .line 6
    new-instance v1, Lp2/d;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lp2/d;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->O()Lz/e;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$e;

    .line 16
    .line 17
    invoke-direct {v3, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$e;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, p0, v1, v2, v3}, Lo2/u;-><init>(LZ4/k;Lp2/c;LJ3/k;Lkotlin/jvm/functions/Function2;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->k:Lo2/u;

    .line 24
    .line 25
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 26
    .line 27
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$A;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$A;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->l:Le7/g;

    .line 38
    .line 39
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$B;

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$B;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->m:Le7/g;

    .line 49
    .line 50
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$C;

    .line 51
    .line 52
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$C;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->n:Le7/g;

    .line 60
    .line 61
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$D;

    .line 62
    .line 63
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$D;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->o:Le7/g;

    .line 71
    .line 72
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$K;

    .line 73
    .line 74
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$K;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$L;

    .line 78
    .line 79
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$L;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 80
    .line 81
    .line 82
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 83
    .line 84
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$M;

    .line 85
    .line 86
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$M;-><init>(Lt7/a;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    const-class v4, LI2/P;

    .line 94
    .line 95
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$N;

    .line 100
    .line 101
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$N;-><init>(Le7/g;)V

    .line 102
    .line 103
    .line 104
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$O;

    .line 105
    .line 106
    invoke-direct {v6, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$O;-><init>(Lt7/a;Le7/g;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->p:Le7/g;

    .line 114
    .line 115
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$P;

    .line 116
    .line 117
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$P;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$Q;

    .line 121
    .line 122
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$Q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 123
    .line 124
    .line 125
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$R;

    .line 126
    .line 127
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$R;-><init>(Lt7/a;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    const-class v4, LR2/c;

    .line 135
    .line 136
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$S;

    .line 141
    .line 142
    invoke-direct {v5, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$S;-><init>(Le7/g;)V

    .line 143
    .line 144
    .line 145
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$E;

    .line 146
    .line 147
    invoke-direct {v6, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$E;-><init>(Lt7/a;Le7/g;)V

    .line 148
    .line 149
    .line 150
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->q:Le7/g;

    .line 155
    .line 156
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$F;

    .line 157
    .line 158
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$F;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$G;

    .line 162
    .line 163
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$G;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 164
    .line 165
    .line 166
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$H;

    .line 167
    .line 168
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$H;-><init>(Lt7/a;)V

    .line 169
    .line 170
    .line 171
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    const-class v3, LN2/b;

    .line 176
    .line 177
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$I;

    .line 182
    .line 183
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$I;-><init>(Le7/g;)V

    .line 184
    .line 185
    .line 186
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$J;

    .line 187
    .line 188
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$J;-><init>(Lt7/a;Le7/g;)V

    .line 189
    .line 190
    .line 191
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->r:Le7/g;

    .line 196
    .line 197
    const-string v0, ""

    .line 198
    .line 199
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 200
    .line 201
    const/4 v0, -0x1

    .line 202
    iput v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->x:I

    .line 203
    .line 204
    new-instance v0, Lg5/q;

    .line 205
    .line 206
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 207
    .line 208
    .line 209
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->y:Lg5/q;

    .line 210
    .line 211
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LN4/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->t:LN4/Q;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LR2/c;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->S()LR2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)La1/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->T()La1/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LI2/P;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->U()LI2/P;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->X()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LN4/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->t:LN4/Q;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroid/view/View;LI2/P$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Y(Landroid/view/View;LI2/P$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->a0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LI2/P$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->b0(LI2/P$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LR2/c$b;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->d0(LR2/c$b;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final P()Ll4/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->n:Le7/g;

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

.method private final Q()LN2/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->r:Le7/g;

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

.method private final R()LC2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LC2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method private final T()La1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final W(Le7/g;)LN2/a;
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

.method private final X()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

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
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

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
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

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
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$u;

    .line 55
    .line 56
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$u;-><init>(Ljava/lang/Object;)V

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
    iget-object v6, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->s:LO2/l;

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
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$v;

    .line 89
    .line 90
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$v;-><init>(Ljava/lang/Object;)V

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->s:LO2/l;

    .line 101
    .line 102
    :goto_0
    return-void
.end method

.method public static final Z(LL4/b;Landroid/view/View;)V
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

.method private final a0(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/RecyclerView;",
            "LC5/b<",
            "LR2/c$b;",
            ">;)",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$y;

    .line 2
    .line 3
    invoke-direct {v0, p2, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$y;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p1, v1, v0, p2, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method private final w()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->l:Le7/g;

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

.method public static synthetic x(LL4/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Z(LL4/b;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)Lm3/e;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)LC2/c;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->R()LC2/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final N()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v0, v1

    .line 12
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object v2, v1

    .line 22
    :goto_1
    filled-new-array {v0, v2}, [Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    move-object v4, v3

    .line 45
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 46
    .line 47
    invoke-virtual {v4}, Landroid/view/View;->hasFocus()Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move-object v3, v1

    .line 55
    :goto_2
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 56
    .line 57
    if-nez v3, :cond_4

    .line 58
    .line 59
    invoke-static {v0}, Lf7/q;->n0(Ljava/util/List;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    move-object v3, v0

    .line 64
    check-cast v3, Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 65
    .line 66
    :cond_4
    if-eqz v3, :cond_6

    .line 67
    .line 68
    invoke-virtual {v3}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-ltz v2, :cond_5

    .line 81
    .line 82
    move-object v1, v0

    .line 83
    :cond_5
    if-eqz v1, :cond_6

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    goto :goto_3

    .line 90
    :cond_6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    :goto_3
    return v0
.end method

.method public O()Lz/e;
    .locals 1

    .line 1
    sget-object v0, Lz/e;->SettingsScreen:Lz/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final S()LR2/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->q:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LR2/c;

    .line 8
    .line 9
    return-object v0
.end method

.method public final U()LI2/P;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->p:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LI2/P;

    .line 8
    .line 9
    return-object v0
.end method

.method public final V(Lq2/c;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lq2/c;->c()Lo2/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lo2/k;->a()Lo2/y0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lo2/y0;->b()Lo2/v0;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lo2/v0;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Lo2/u0;->a:Lo2/u0;

    .line 18
    .line 19
    invoke-virtual {v0}, Lo2/u0;->s()Lo2/v0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lo2/v0;->b()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method public final Y(Landroid/view/View;LI2/P$a;)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget v0, Le/h;->o:I

    .line 5
    .line 6
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x;

    .line 7
    .line 8
    invoke-direct {v1, p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$x;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroid/view/View;LI2/P$a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1, v0, v1}, LL4/f;->a(Landroid/view/View;ILkotlin/jvm/functions/Function1;)LL4/b;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v0, LW1/Q0;

    .line 16
    .line 17
    invoke-direct {v0, p2}, LW1/Q0;-><init>(LL4/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final b0(LI2/P$a;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$z;

    .line 9
    .line 10
    invoke-direct {v4, p0, p1, v0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$z;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;LI2/P$a;Landroidx/fragment/app/FragmentActivity;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Reset to default dialog"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p2

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic c()LJ3/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->O()Lz/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final c0(Lq2/c;)LN4/S;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq2/c;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lq2/c;->c()Lo2/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo2/k;->a()Lo2/y0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->k:Lo2/u;

    .line 10
    .line 11
    invoke-virtual {p1}, Lq2/c;->c()Lo2/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lo2/k;->b()Lo2/s0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {v0, v1, p1}, Lo2/q;->a(Lo2/y0;Lo2/z0;Lo2/s0;)LN4/S;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final d0(LR2/c$b;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LR2/c$b;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    if-eqz v0, :cond_5

    .line 10
    .line 11
    invoke-virtual {p1}, LR2/c$b;->a()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    instance-of v3, v2, LR2/c$c$b;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    move-object v3, v2

    .line 62
    check-cast v3, LR2/c$c$b;

    .line 63
    .line 64
    invoke-virtual {v3}, LR2/c$c$b;->a()Lq2/c;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {p0, v3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->V(Lq2/c;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    invoke-interface {p1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    new-instance v0, Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-static {p1, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, LR2/c$c$b;

    .line 102
    .line 103
    invoke-virtual {v1}, LR2/c$c$b;->a()Lq2/c;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->c0(Lq2/c;)LN4/S;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    return-object v0

    .line 116
    :cond_5
    invoke-virtual {p1}, LR2/c$b;->a()Ljava/util/List;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    new-instance v0, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-static {p1, v1}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 127
    .line 128
    .line 129
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_8

    .line 138
    .line 139
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, LR2/c$c;

    .line 144
    .line 145
    instance-of v2, v1, LR2/c$c$a;

    .line 146
    .line 147
    if-eqz v2, :cond_6

    .line 148
    .line 149
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;

    .line 150
    .line 151
    check-cast v1, LR2/c$c$a;

    .line 152
    .line 153
    invoke-virtual {v1}, LR2/c$c$a;->a()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v1}, LR2/c$c$a;->c()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-virtual {v1}, LR2/c$c$a;->b()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-direct {v2, v3, v4, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    goto :goto_4

    .line 169
    :cond_6
    instance-of v2, v1, LR2/c$c$b;

    .line 170
    .line 171
    if-eqz v2, :cond_7

    .line 172
    .line 173
    check-cast v1, LR2/c$c$b;

    .line 174
    .line 175
    invoke-virtual {v1}, LR2/c$c$b;->a()Lq2/c;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->c0(Lq2/c;)LN4/S;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    :goto_4
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_7
    new-instance p1, Le7/l;

    .line 188
    .line 189
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 190
    .line 191
    .line 192
    throw p1

    .line 193
    :cond_8
    return-object v0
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
    invoke-static {p0, p1, p2}, Lb2/v;->a(Landroidx/fragment/app/Fragment;II)Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    if-eqz p3, :cond_6

    .line 19
    .line 20
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-nez v3, :cond_2

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_2
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->P()Ll4/c;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2, v3}, Ll4/c;->e(Landroid/net/Uri;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    if-nez v5, :cond_3

    .line 36
    .line 37
    return-void

    .line 38
    :cond_3
    const/16 p2, 0x776

    .line 39
    .line 40
    if-eq p1, p2, :cond_5

    .line 41
    .line 42
    const/16 p2, 0xa32

    .line 43
    .line 44
    if-eq p1, p2, :cond_4

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$l;

    .line 52
    .line 53
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$l;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    move-object v0, p0

    .line 58
    invoke-static/range {v0 .. v5}, Lb2/x;->l(Lb2/w;Landroidx/activity/ComponentActivity;LN2/b;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;LO2/l;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_5
    new-instance p1, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$f;

    .line 63
    .line 64
    const/4 p2, 0x0

    .line 65
    invoke-direct {p1, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$f;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance p3, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$g;

    .line 69
    .line 70
    invoke-direct {p3, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$g;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 71
    .line 72
    .line 73
    sget-object v0, Le7/k;->NONE:Le7/k;

    .line 74
    .line 75
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$h;

    .line 76
    .line 77
    invoke-direct {v2, p3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$h;-><init>(Lt7/a;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0, v2}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    const-class v0, LN2/a;

    .line 85
    .line 86
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$i;

    .line 91
    .line 92
    invoke-direct {v2, p3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$i;-><init>(Le7/g;)V

    .line 93
    .line 94
    .line 95
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$j;

    .line 96
    .line 97
    invoke-direct {v4, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$j;-><init>(Lt7/a;Le7/g;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p0, v0, v2, v4, p1}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->W(Le7/g;)LN2/a;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$k;

    .line 109
    .line 110
    invoke-direct {v4, p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$k;-><init>(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    move-object v0, p0

    .line 114
    invoke-static/range {v0 .. v5}, Lb2/x;->k(Lb2/w;Landroidx/activity/ComponentActivity;LN2/a;Landroid/net/Uri;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_6
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    sget-object v1, LO2/l;->e:LO2/l$a;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LO2/l$a;->a(Landroid/os/Bundle;)LO2/l;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object v1, v0

    .line 15
    :goto_0
    iput-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->s:LO2/l;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const-string v0, "search_query"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_1
    if-nez v0, :cond_2

    .line 26
    .line 27
    const-string v0, ""

    .line 28
    .line 29
    :cond_2
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    xor-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->S()LR2/c;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, v0}, LR2/c;->n(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_3
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 45
    .line 46
    const/4 v0, -0x1

    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    const-string v1, "search_selection"

    .line 50
    .line 51
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    :cond_4
    iput v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->x:I

    .line 56
    .line 57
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
    sget p3, Le/g;->p1:I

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
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->t:LN4/Q;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 5
    .line 6
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 7
    .line 8
    .line 9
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
    new-instance v8, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$m;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->U()LI2/P;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-direct {v8, p2}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$m;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/16 v4, 0xa32

    .line 35
    .line 36
    const/16 v5, 0x776

    .line 37
    .line 38
    move-object v0, p0

    .line 39
    move-object v2, p0

    .line 40
    move v6, p1

    .line 41
    move-object v7, p3

    .line 42
    invoke-static/range {v0 .. v8}, Lb2/x;->h(Lb2/w;Landroid/app/Activity;Landroidx/fragment/app/Fragment;Landroid/view/View;III[ILt7/a;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->X()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->S()LR2/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, LI2/p;->f()V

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
    const-string v0, "search_query"

    .line 10
    .line 11
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "search_selection"

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->N()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, LN2/b;->L()LO2/j;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, LO2/j;->c()LO2/m;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0}, LO2/j;->b()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    if-eqz v1, :cond_0

    .line 48
    .line 49
    if-eqz v2, :cond_0

    .line 50
    .line 51
    new-instance v3, LO2/l;

    .line 52
    .line 53
    invoke-virtual {v0}, LO2/j;->d()Ljava/util/Set;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v2}, LO2/c;->f()Landroid/net/Uri;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v2}, LO2/c;->d()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-direct {v3, v0, v1, v4, v2}, LO2/l;-><init>(Ljava/util/Set;LO2/m;Landroid/net/Uri;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->s:LO2/l;

    .line 70
    .line 71
    :goto_0
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-virtual {v3, p1}, LO2/l;->e(Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 16

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    const-string v0, "view"

    .line 6
    .line 7
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    sget v0, Le/f;->m2:I

    .line 14
    .line 15
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    move-object v6, v0

    .line 20
    check-cast v6, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;

    .line 21
    .line 22
    const/4 v14, 0x1

    .line 23
    invoke-virtual {v6, v14}, Lcom/google/android/material/appbar/AppBarLayout;->setExpanded(Z)V

    .line 24
    .line 25
    .line 26
    sget v0, Le/f;->U7:I

    .line 27
    .line 28
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v2, v0

    .line 33
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    sget v0, Le/f;->u7:I

    .line 36
    .line 37
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v5, v0

    .line 42
    check-cast v5, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 43
    .line 44
    sget v0, Le/f;->z8:I

    .line 45
    .line 46
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 51
    .line 52
    const/4 v15, 0x0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    iget-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    xor-int/2addr v1, v14

    .line 62
    if-eqz v1, :cond_1

    .line 63
    .line 64
    iget-object v1, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    move-object v0, v15

    .line 71
    :cond_1
    :goto_0
    iput-object v0, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 72
    .line 73
    sget v0, Le/f;->k2:I

    .line 74
    .line 75
    invoke-virtual {v4, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 80
    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    const/4 v1, 0x0

    .line 84
    invoke-static {v0, v1, v14, v15}, LW4/r;->b(Landroid/view/View;ZILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    move-object v11, v0

    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move-object v11, v15

    .line 90
    :goto_1
    iput-object v11, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 91
    .line 92
    sget-object v8, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;

    .line 93
    .line 94
    iget-object v10, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 95
    .line 96
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;->FadeInFadeOut:Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;

    .line 97
    .line 98
    sget v1, Le/f;->z9:I

    .line 99
    .line 100
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    sget v3, Le/f;->V5:I

    .line 105
    .line 106
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    sget v9, Le/f;->z8:I

    .line 111
    .line 112
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    filled-new-array {v1, v3, v9}, [Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    sget v1, Le/f;->k2:I

    .line 133
    .line 134
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    sget v3, Le/f;->l2:I

    .line 139
    .line 140
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    filled-new-array {v1, v3}, [Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v1}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v0, v1}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {v0}, Lf7/L;->e(Le7/n;)Ljava/util/Map;

    .line 157
    .line 158
    .line 159
    move-result-object v13

    .line 160
    move-object v9, v6

    .line 161
    invoke-virtual/range {v8 .. v13}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;->a(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 165
    .line 166
    if-eqz v0, :cond_3

    .line 167
    .line 168
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    if-eqz v0, :cond_3

    .line 173
    .line 174
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$n;

    .line 175
    .line 176
    invoke-direct {v1, v7}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$n;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 180
    .line 181
    .line 182
    :cond_3
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->U()LI2/P;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v0}, LI2/P;->G()Lg5/l;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    const-string v8, "getViewLifecycleOwner(...)"

    .line 195
    .line 196
    invoke-static {v1, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$o;

    .line 200
    .line 201
    invoke-direct {v3, v7, v4}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$o;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroid/view/View;)V

    .line 202
    .line 203
    .line 204
    new-instance v9, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$w;

    .line 205
    .line 206
    invoke-direct {v9, v3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$w;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v1, v9}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 210
    .line 211
    .line 212
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;

    .line 213
    .line 214
    invoke-static {v2}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 215
    .line 216
    .line 217
    invoke-static {v6}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$t;

    .line 221
    .line 222
    invoke-direct {v0, v7}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$t;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V

    .line 223
    .line 224
    .line 225
    invoke-direct {v3, v2, v6, v0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lt7/a;)V

    .line 226
    .line 227
    .line 228
    iget-object v0, v7, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->y:Lg5/q;

    .line 229
    .line 230
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$p;

    .line 231
    .line 232
    invoke-direct {v1, v3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$p;-><init>(Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v1}, Lg5/q;->y(Lkotlin/jvm/functions/Function1;)V

    .line 236
    .line 237
    .line 238
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$q;

    .line 239
    .line 240
    invoke-direct {v0, v3}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$q;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v6, v0}, Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;->j(Lkotlin/jvm/functions/Function2;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->S()LR2/c;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, LR2/c;->m()Lg5/l;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    invoke-static {v10, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    new-instance v11, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;

    .line 262
    .line 263
    move-object v0, v11

    .line 264
    move-object/from16 v1, p0

    .line 265
    .line 266
    move-object/from16 v4, p1

    .line 267
    .line 268
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$r;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;)V

    .line 269
    .line 270
    .line 271
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$w;

    .line 272
    .line 273
    invoke-direct {v0, v11}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$w;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v9, v10, v0}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 277
    .line 278
    .line 279
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-static {v1, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-static {v1}, Lcom/adguard/mobile/multikit/common/ui/extension/j;->a(Landroidx/lifecycle/LifecycleOwner;)LB3/b;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$s;

    .line 295
    .line 296
    invoke-direct {v2, v7}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$s;-><init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1, v2}, LM5/b;->i(LB3/b;Lkotlin/jvm/functions/Function1;)V

    .line 300
    .line 301
    .line 302
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v0}, LN2/b;->L()LO2/j;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {v0}, LO2/j;->a()LO2/c;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-nez v0, :cond_4

    .line 315
    .line 316
    invoke-direct/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->Q()LN2/b;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {v0}, LM5/b;->j()V

    .line 321
    .line 322
    .line 323
    :cond_4
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->U()LI2/P;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-virtual {v0}, LI2/P;->L()V

    .line 328
    .line 329
    .line 330
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->U()LI2/P;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-static {v7, v0, v15, v14, v15}, Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant$DefaultImpls;->c(Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;LM5/a;LJ3/k;ILjava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    return-void
.end method

.method public onViewStateRestored(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onViewStateRestored(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->x:I

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-ltz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-gt v0, v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    :goto_0
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->w:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    :goto_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getEditTextView()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public v()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->v:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;->u:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    :cond_1
    if-nez v0, :cond_3

    .line 33
    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    invoke-super {p0}, LZ4/k;->v()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    :goto_1
    const/4 v0, 0x1

    .line 43
    :goto_2
    return v0
.end method
