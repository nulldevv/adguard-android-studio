.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$L;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->D0(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "it",
        "Le7/E;",
        "b",
        "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/view/View;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/UpdatesFragment;


# direct methods
.method public constructor <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->c(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 9

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->e:Landroid/view/View;

    .line 7
    .line 8
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Landroid/view/ViewGroup;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v2

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 21
    .line 22
    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V

    .line 23
    .line 24
    .line 25
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 26
    .line 27
    sget v4, Le/l;->IE:I

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    new-array v5, v0, [Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v7, 0x4

    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    invoke-static/range {v3 .. v8}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 40
    .line 41
    invoke-virtual {v3}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    sget v4, Le/b;->H:I

    .line 46
    .line 47
    invoke-static {v1, v3, v4}, Lg/o;->c(Ljava/lang/String;Landroid/content/Context;I)Landroid/text/SpannableString;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    sget v1, Le/e;->c1:I

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-static {p1, v1, v0, v3, v2}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget v1, Le/e;->b3:I

    .line 61
    .line 62
    invoke-static {p1, v1, v0, v3, v2}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L$a;

    .line 66
    .line 67
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 68
    .line 69
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$L$a;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setEndIconClickListener(Lt7/a;)V

    .line 73
    .line 74
    .line 75
    new-instance v0, LP1/c1;

    .line 76
    .line 77
    invoke-direct {v0}, LP1/c1;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$L;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
