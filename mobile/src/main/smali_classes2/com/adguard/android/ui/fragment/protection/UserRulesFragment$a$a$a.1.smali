.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/String;",
        "LX2/c$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "rule",
        "LX2/c$c;",
        "a",
        "(Ljava/lang/String;)LX2/c$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX2/c$d;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;


# direct methods
.method public constructor <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->e:LX2/c$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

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


# virtual methods
.method public final a(Ljava/lang/String;)LX2/c$c;
    .locals 2

    .line 1
    const-string v0, "rule"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->e:LX2/c$d;

    .line 7
    .line 8
    instance-of v1, v0, LX2/c$d$b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, p1}, LX2/c;->t(Ljava/lang/String;)LX2/c$c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    instance-of v0, v0, LX2/c$d$a;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->i:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->N(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)LX2/c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p1}, LX2/c;->s(Ljava/lang/String;)LX2/c$c;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    :goto_0
    return-object p1

    .line 38
    :cond_1
    new-instance p1, Le7/l;

    .line 39
    .line 40
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a$a$a;->a(Ljava/lang/String;)LX2/c$c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
