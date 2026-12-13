.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "TvUserRulesFragment.kt"

# interfaces
.implements LB6/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a;-><init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/o<",
        "LL3/v$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "LL3/n$b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LL3/v$a;",
        "LL3/v;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;",
        "view",
        "LL3/n$b;",
        "LL3/n;",
        "<anonymous parameter 1>",
        "Lm6/E;",
        "b",
        "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a$a;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a$a;->c(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Landroid/view/View;)V
    .locals 3

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget p1, Le/e;->m:I

    .line 8
    .line 9
    new-instance v0, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string/jumbo v1, "tv_add_user_filter_mode"

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->w(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)Lc2/a;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 22
    .line 23
    .line 24
    sget-object v1, Lm6/E;->a:Lm6/E;

    .line 25
    .line 26
    invoke-static {p0, p1, v0}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;->z(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;ILandroid/os/Bundle;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V
    .locals 2

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo p1, "view"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "<anonymous parameter 1>"

    .line 13
    .line 14
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sget p1, Le/j;->o4:I

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;->setMiddleTitle(I)V

    .line 20
    .line 21
    .line 22
    sget p1, Le/d;->z:I

    .line 23
    .line 24
    const/4 p3, 0x2

    .line 25
    const/4 v0, 0x0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p2, p1, v1, p3, v0}, Lj4/b$a;->a(Lj4/b;IZILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a$a;->e:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 31
    .line 32
    new-instance p3, LM1/g;

    .line 33
    .line 34
    invoke-direct {p3, p1}, LM1/g;-><init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p2}, LU1/a;->b(Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/v$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 4
    .line 5
    check-cast p3, LL3/n$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a$a;->b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
