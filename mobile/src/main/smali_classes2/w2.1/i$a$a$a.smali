.class public final Lw2/i$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a$a;->a(LF4/c;)V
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
        "d",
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
.field public final synthetic e:LM5/a;

.field public final synthetic i:Lz/e;

.field public final synthetic j:Lz/e;

.field public final synthetic k:I

.field public final synthetic l:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:Landroid/app/Activity;

.field public final synthetic n:Ljava/lang/String;


# direct methods
.method public constructor <init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM5/a;",
            "Lz/e;",
            "Lz/e;",
            "I",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a$a$a;->e:LM5/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$a$a;->i:Lz/e;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a$a$a;->j:Lz/e;

    .line 6
    .line 7
    iput p4, p0, Lw2/i$a$a$a;->k:I

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a$a$a;->l:Lt7/a;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a$a$a;->m:Landroid/app/Activity;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a$a$a;->n:Ljava/lang/String;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic a(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lw2/i$a$a$a;->e(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lw2/i$a$a$a;->f(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lw2/i$a$a$a;->g(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final e(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Ly4/p;)V
    .locals 16

    .line 1
    move-object/from16 v7, p7

    .line 2
    .line 3
    const-string v0, "$telemetry"

    .line 4
    .line 5
    move-object/from16 v8, p0

    .line 6
    .line 7
    invoke-static {v8, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v0, "$alreadyPurchasedDialogPage"

    .line 11
    .line 12
    move-object/from16 v9, p1

    .line 13
    .line 14
    invoke-static {v9, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v0, "$enterActivationCodeDialogPage"

    .line 18
    .line 19
    move-object/from16 v4, p2

    .line 20
    .line 21
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "$onOpenBrowser"

    .line 25
    .line 26
    move-object/from16 v10, p4

    .line 27
    .line 28
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "$activity"

    .line 32
    .line 33
    move-object/from16 v11, p5

    .line 34
    .line 35
    invoke-static {v11, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "$activateLicenseUrl"

    .line 39
    .line 40
    move-object/from16 v12, p6

    .line 41
    .line 42
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const-string v0, "view"

    .line 46
    .line 47
    invoke-static {v7, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "dialog"

    .line 51
    .line 52
    move-object/from16 v13, p8

    .line 53
    .line 54
    invoke-static {v13, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget v0, Le/f;->w3:I

    .line 58
    .line 59
    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 64
    .line 65
    new-instance v14, Lw2/g;

    .line 66
    .line 67
    move-object v1, v14

    .line 68
    move-object/from16 v2, p0

    .line 69
    .line 70
    move-object/from16 v3, p1

    .line 71
    .line 72
    move-object/from16 v5, p8

    .line 73
    .line 74
    move/from16 v6, p3

    .line 75
    .line 76
    invoke-direct/range {v1 .. v6}, Lw2/g;-><init>(LM5/a;Lz/e;Lz/e;Ly4/p;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v14}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    sget v0, Le/f;->v6:I

    .line 83
    .line 84
    invoke-virtual {v7, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    move-object v14, v0

    .line 89
    check-cast v14, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;

    .line 90
    .line 91
    new-instance v15, Lw2/h;

    .line 92
    .line 93
    move-object v0, v15

    .line 94
    move-object/from16 v1, p0

    .line 95
    .line 96
    move-object/from16 v2, p1

    .line 97
    .line 98
    move-object/from16 v3, p8

    .line 99
    .line 100
    move-object/from16 v4, p4

    .line 101
    .line 102
    move-object/from16 v5, p5

    .line 103
    .line 104
    move-object/from16 v6, p6

    .line 105
    .line 106
    invoke-direct/range {v0 .. v7}, Lw2/h;-><init>(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14, v15}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public static final f(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V
    .locals 0

    .line 1
    const-string p5, "$telemetry"

    .line 2
    .line 3
    invoke-static {p0, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p5, "$alreadyPurchasedDialogPage"

    .line 7
    .line 8
    invoke-static {p1, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p5, "$enterActivationCodeDialogPage"

    .line 12
    .line 13
    invoke-static {p2, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p5, "$dialog"

    .line 17
    .line 18
    invoke-static {p3, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object p5, Lz/d;->EnterActivationCodeClick:Lz/d;

    .line 22
    .line 23
    invoke-virtual {p0, p5, p1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2, p1}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p3, p4}, Ly4/p;->e(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static final g(LM5/a;Lz/e;Ly4/p;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Landroid/view/View;Landroid/view/View;)V
    .locals 7

    .line 1
    const-string p7, "$telemetry"

    .line 2
    .line 3
    invoke-static {p0, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p7, "$alreadyPurchasedDialogPage"

    .line 7
    .line 8
    invoke-static {p1, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p7, "$dialog"

    .line 12
    .line 13
    invoke-static {p2, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p7, "$onOpenBrowser"

    .line 17
    .line 18
    invoke-static {p3, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p7, "$activity"

    .line 22
    .line 23
    invoke-static {p4, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p7, "$activateLicenseUrl"

    .line 27
    .line 28
    invoke-static {p5, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p7, "$view"

    .line 32
    .line 33
    invoke-static {p6, p7}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object p7, Lz/d;->LoginClick:Lz/d;

    .line 37
    .line 38
    invoke-virtual {p0, p7, p1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 42
    .line 43
    .line 44
    invoke-interface {p3}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 48
    .line 49
    const/16 v5, 0x8

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    move-object v1, p4

    .line 54
    move-object v2, p5

    .line 55
    move-object v3, p6

    .line 56
    invoke-static/range {v0 .. v6}, Lg5/k;->F(Lg5/k;Landroid/content/Context;Ljava/lang/String;Landroid/view/View;ZILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final d(LE4/e;)V
    .locals 9

    .line 1
    const-string v0, "$this$customView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, Lw2/i$a$a$a;->e:LM5/a;

    .line 7
    .line 8
    iget-object v3, p0, Lw2/i$a$a$a;->i:Lz/e;

    .line 9
    .line 10
    iget-object v4, p0, Lw2/i$a$a$a;->j:Lz/e;

    .line 11
    .line 12
    iget v5, p0, Lw2/i$a$a$a;->k:I

    .line 13
    .line 14
    iget-object v6, p0, Lw2/i$a$a$a;->l:Lt7/a;

    .line 15
    .line 16
    iget-object v7, p0, Lw2/i$a$a$a;->m:Landroid/app/Activity;

    .line 17
    .line 18
    iget-object v8, p0, Lw2/i$a$a$a;->n:Ljava/lang/String;

    .line 19
    .line 20
    new-instance v0, Lw2/f;

    .line 21
    .line 22
    move-object v1, v0

    .line 23
    invoke-direct/range {v1 .. v8}, Lw2/f;-><init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LE4/e;->a(LE4/f;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$a$a$a;->d(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
