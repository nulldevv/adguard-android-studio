.class public final Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$c;LC5/a;)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "a",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

.field public final synthetic i:LI2/f$c;

.field public final synthetic j:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$c;LC5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;",
            "LI2/f$c;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->i:LI2/f$c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->j:LC5/a;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V
    .locals 4

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 17
    .line 18
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->i:LI2/f$c;

    .line 19
    .line 20
    invoke-virtual {p3}, LI2/f$c;->d()LT2/i;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "getContext(...)"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;->C(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LT2/i;Landroid/content/Context;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setMiddleTitle(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iget-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->i:LI2/f$c;

    .line 41
    .line 42
    invoke-virtual {p3}, LI2/f$c;->c()Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a$a;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->e:Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->i:LI2/f$c;

    .line 51
    .line 52
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->j:LC5/a;

    .line 53
    .line 54
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment;LI2/f$c;LC5/a;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, p3, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->t(ZLkotlin/jvm/functions/Function1;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setCompoundButtonTalkback(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/AddFilterRuleFragment$b$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
