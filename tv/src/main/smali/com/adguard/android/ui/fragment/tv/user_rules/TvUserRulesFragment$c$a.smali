.class public final Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;
.super Lkotlin/jvm/internal/r;
.source "TvUserRulesFragment.kt"

# interfaces
.implements LB6/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;-><init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;Ljava/lang/String;Z)V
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;",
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
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;",
        "view",
        "LL3/n$b;",
        "LL3/n;",
        "<anonymous parameter 1>",
        "Lm6/E;",
        "a",
        "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;LL3/n$b;)V"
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

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

.field public final synthetic k:Lc2/a;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->j:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->k:Lc2/a;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;LL3/n$b;)V
    .locals 3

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
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->e:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;->setMiddleTitle(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;->setMiddleTitleSingleLine(Z)V

    .line 24
    .line 25
    .line 26
    invoke-static {p2}, LU1/a;->b(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->i:Z

    .line 30
    .line 31
    new-instance p3, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a$a;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->j:Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->e:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->k:Lc2/a;

    .line 38
    .line 39
    invoke-direct {p3, v0, v1, v2}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a$a;-><init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Ljava/lang/String;Lc2/a;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;->m(ZLkotlin/jvm/functions/Function1;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL3/v$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;

    .line 4
    .line 5
    check-cast p3, LL3/n$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c$a;->a(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;LL3/n$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
