.class public final Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;
.super Lkotlin/jvm/internal/r;
.source "UserRulesFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a;->a(LF4/c;)V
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

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;III)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->i:LX2/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->j:Landroid/net/Uri;

    .line 6
    .line 7
    iput p4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->k:I

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->l:I

    .line 10
    .line 11
    iput p6, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->m:I

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IIILandroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->c(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IIILandroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;IIILandroid/view/View;Ly4/p;)V
    .locals 10

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    move-object v2, p0

    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "$userRuleType"

    .line 8
    .line 9
    move-object v3, p1

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "$uri"

    .line 14
    .line 15
    move-object v4, p2

    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "<anonymous parameter 0>"

    .line 20
    .line 21
    move-object/from16 v1, p6

    .line 22
    .line 23
    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "dialog"

    .line 27
    .line 28
    move-object/from16 v5, p7

    .line 29
    .line 30
    invoke-static {v5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;->L(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)Lm3/N;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v9, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;

    .line 42
    .line 43
    move-object v1, v9

    .line 44
    move v6, p3

    .line 45
    move v7, p4

    .line 46
    move v8, p5

    .line 47
    invoke-direct/range {v1 .. v8}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;Ly4/p;III)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v9}, Lm3/P;->d(Lt7/a;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final b(LE4/e;)V
    .locals 8

    .line 1
    const-string v0, "$this$preview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->e:Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->i:LX2/a;

    .line 9
    .line 10
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->j:Landroid/net/Uri;

    .line 11
    .line 12
    iget v5, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->k:I

    .line 13
    .line 14
    iget v6, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->l:I

    .line 15
    .line 16
    iget v7, p0, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->m:I

    .line 17
    .line 18
    new-instance v0, Ld2/F;

    .line 19
    .line 20
    move-object v1, v0

    .line 21
    invoke-direct/range {v1 .. v7}, Ld2/F;-><init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;III)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, LE4/e;->a(LE4/f;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$a$a;->b(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
