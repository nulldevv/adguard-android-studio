.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a;->invoke(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/b0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/b0;",
        "Le7/E;",
        "a",
        "(LN4/b0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

.field public final synthetic i:LX2/c$d;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->i:LX2/c$d;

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
.method public final a(LN4/b0;)V
    .locals 4

    .line 1
    const-string v0, "$this$onSwipe"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LN4/Z;->Left:LN4/Z;

    .line 7
    .line 8
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c$a;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->i:LX2/c$d;

    .line 13
    .line 14
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c$a;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, LN4/b0;->c(LN4/Z;Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, LN4/Z;->Right:LN4/Z;

    .line 21
    .line 22
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c$b;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->i:LX2/c$d;

    .line 27
    .line 28
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c$b;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0, v1}, LN4/b0;->a(LN4/Z;Lkotlin/jvm/functions/Function1;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/b0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$B$a$c;->a(LN4/b0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
