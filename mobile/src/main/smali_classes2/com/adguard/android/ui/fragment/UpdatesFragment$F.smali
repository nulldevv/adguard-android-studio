.class public final Lcom/adguard/android/ui/fragment/UpdatesFragment$F;
.super Lkotlin/jvm/internal/r;
.source "UpdatesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/UpdatesFragment;->A0(Landroid/view/View;)V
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
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->e:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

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

.method public static synthetic a(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->c(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p4, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "$rootView"

    .line 7
    .line 8
    invoke-static {p1, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p4, "$it"

    .line 12
    .line 13
    invoke-static {p2, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p4, "$summary"

    .line 17
    .line 18
    invoke-static {p3, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V

    .line 22
    .line 23
    .line 24
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->S(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    xor-int/lit8 p1, p1, 0x1

    .line 29
    .line 30
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->d0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->S(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/lang/CharSequence;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V
    .locals 6

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->e:Landroid/view/View;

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
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 21
    .line 22
    invoke-static {v1, v0}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, LI2/d0;->x()Lg5/l;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Landroidx/lifecycle/LiveData;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    instance-of v3, v1, LI2/d0$f$a;

    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    check-cast v1, LI2/d0$f$a;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move-object v1, v2

    .line 47
    :goto_1
    if-eqz v1, :cond_4

    .line 48
    .line 49
    invoke-virtual {v1}, LI2/d0$f$a;->a()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    new-instance v3, Lcom/adguard/android/ui/fragment/UpdatesFragment$F$b;

    .line 57
    .line 58
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 59
    .line 60
    invoke-direct {v3, v4, v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$F$b;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 64
    .line 65
    invoke-static {v1}, Lcom/adguard/android/ui/fragment/UpdatesFragment;->S(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Ljava/lang/CharSequence;

    .line 78
    .line 79
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleSummary(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    sget v1, Le/e;->c1:I

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    const/4 v5, 0x2

    .line 86
    invoke-static {p1, v1, v4, v5, v2}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    sget v1, Le/e;->b3:I

    .line 90
    .line 91
    invoke-static {p1, v1, v4, v5, v2}, Lp5/d$a;->a(Lp5/d;IZILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Lcom/adguard/android/ui/fragment/UpdatesFragment$F$a;

    .line 95
    .line 96
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 97
    .line 98
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/UpdatesFragment$F$a;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setEndIconClickListener(Lt7/a;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->i:Lcom/adguard/android/ui/fragment/UpdatesFragment;

    .line 105
    .line 106
    new-instance v2, LP1/Y0;

    .line 107
    .line 108
    invoke-direct {v2, v1, v0, p1, v3}, LP1/Y0;-><init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 112
    .line 113
    .line 114
    :cond_4
    :goto_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/UpdatesFragment$F;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
