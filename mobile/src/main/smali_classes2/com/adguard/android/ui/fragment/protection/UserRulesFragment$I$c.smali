.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I;->a(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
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

.field public final synthetic i:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;->i:Landroid/app/Activity;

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
.method public final a(LF4/c;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->s5:I

    .line 7
    .line 8
    sget-object v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, LF4/c;->l(ILkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Le/l;->YE:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$b;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 29
    .line 30
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;->i:Landroid/app/Activity;

    .line 31
    .line 32
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$b;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Landroid/app/Activity;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, LC4/f;->j(Lkotlin/jvm/functions/Function1;)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$c;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c$c;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$c;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
