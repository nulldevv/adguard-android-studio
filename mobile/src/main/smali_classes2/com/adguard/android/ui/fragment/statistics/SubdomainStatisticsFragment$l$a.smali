.class public final Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;
.super Lkotlin/jvm/internal/r;
.source "SubdomainStatisticsFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Landroid/view/View;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Landroid/view/View;",
        "<anonymous parameter 0>",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->c(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->h(Landroidx/fragment/app/Fragment;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V
    .locals 3

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "<anonymous parameter 0>"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget p2, Le/f;->z9:I

    .line 17
    .line 18
    invoke-virtual {p1, p2}, LN4/e0$a;->b(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/TextView;

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->e:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    sget p3, Le/f;->g9:I

    .line 35
    .line 36
    invoke-virtual {p1, p3}, LN4/e0$a;->b(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    invoke-direct {p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 44
    .line 45
    invoke-static {p3}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;->x(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    if-eqz p3, :cond_1

    .line 50
    .line 51
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 52
    .line 53
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->e:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;->D(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)LV2/n;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a$a;

    .line 60
    .line 61
    invoke-direct {v2, p2}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a$a;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p3, v1, v2}, LV2/n;->i(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    sget p2, Le/f;->n1:I

    .line 68
    .line 69
    invoke-virtual {p1, p2}, LN4/e0$a;->b(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    iget-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->i:Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;

    .line 76
    .line 77
    new-instance p3, Ll2/L0;

    .line 78
    .line 79
    invoke-direct {p3, p2}, Ll2/L0;-><init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$l$a;->b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
