.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/e;",
        "Le7/E;",
        "b",
        "(LE4/e;)V"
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

.field public final synthetic i:LX2/a;

.field public final synthetic j:Landroid/net/Uri;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->i:LX2/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->j:Landroid/net/Uri;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->k:I

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->l:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IILandroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->c(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IILandroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IILandroid/view/View;Ly4/p;)V
    .locals 8

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$userRuleType"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$uri"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 0>"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p5, "dialog"

    .line 22
    .line 23
    invoke-static {p6, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->L(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lm3/N;

    .line 27
    .line 28
    .line 29
    move-result-object p5

    .line 30
    invoke-interface {p5}, Lm3/N;->getBackground()Lm3/P;

    .line 31
    .line 32
    .line 33
    move-result-object p5

    .line 34
    new-instance v7, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a$a;

    .line 35
    .line 36
    move-object v0, v7

    .line 37
    move-object v1, p0

    .line 38
    move-object v2, p1

    .line 39
    move-object v3, p2

    .line 40
    move-object v4, p6

    .line 41
    move v5, p3

    .line 42
    move v6, p4

    .line 43
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Ly4/p;II)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p5, v7}, Lm3/P;->d(Lt7/a;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final b(LE4/e;)V
    .locals 7

    .line 1
    const-string v0, "$this$preview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->i:LX2/a;

    .line 9
    .line 10
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->j:Landroid/net/Uri;

    .line 11
    .line 12
    iget v5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->k:I

    .line 13
    .line 14
    iget v6, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->l:I

    .line 15
    .line 16
    new-instance v0, Ld2/C;

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    invoke-direct/range {v1 .. v6}, Ld2/C;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;II)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0}, LE4/e;->a(LE4/f;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$I$a$a;->b(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
