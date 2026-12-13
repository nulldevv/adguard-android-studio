.class public final Lw2/i$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i;->a(Lw2/d;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM5/a;Lz/e;Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "b",
        "(LC4/h;)V"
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

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "LN0/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic o:Ljava/lang/String;


# direct methods
.method public constructor <init>(LM5/a;Lz/e;Lt7/a;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM5/a;",
            "Lz/e;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "+",
            "LN0/f;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$a;->e:LM5/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a;->i:Lz/e;

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$a;->j:Lt7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$a;->k:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lw2/i$a;->m:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lw2/i$a;->n:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    iput-object p8, p0, Lw2/i$a;->o:Ljava/lang/String;

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static synthetic a(LM5/a;Lz/e;Lz/e;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lw2/i$a;->c(LM5/a;Lz/e;Lz/e;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(LM5/a;Lz/e;Lz/e;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "$telemetry"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$alreadyPurchasedDialogPage"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$refPage"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "it"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1, p2}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b(LC4/h;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "$this$sceneDialog"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v11

    .line 18
    sget-object v5, Lz/e;->AlreadyPurchasedDialog:Lz/e;

    .line 19
    .line 20
    sget-object v15, Lz/e;->EnterActivationCodeDialog:Lz/e;

    .line 21
    .line 22
    iget-object v3, v0, Lw2/i$a;->e:LM5/a;

    .line 23
    .line 24
    iget-object v4, v0, Lw2/i$a;->i:Lz/e;

    .line 25
    .line 26
    new-instance v6, Lw2/e;

    .line 27
    .line 28
    invoke-direct {v6, v3, v5, v4}, Lw2/e;-><init>(LM5/a;Lz/e;Lz/e;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v6}, LC4/h;->i(Ly4/d$f;)V

    .line 32
    .line 33
    .line 34
    new-instance v12, Lw2/i$a$a;

    .line 35
    .line 36
    iget-object v4, v0, Lw2/i$a;->e:LM5/a;

    .line 37
    .line 38
    iget-object v8, v0, Lw2/i$a;->j:Lt7/a;

    .line 39
    .line 40
    iget-object v9, v0, Lw2/i$a;->k:Landroid/app/Activity;

    .line 41
    .line 42
    iget-object v10, v0, Lw2/i$a;->l:Ljava/lang/String;

    .line 43
    .line 44
    move-object v3, v12

    .line 45
    move-object v6, v15

    .line 46
    move v7, v11

    .line 47
    invoke-direct/range {v3 .. v10}, Lw2/i$a$a;-><init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v3, "Already purchased act"

    .line 51
    .line 52
    invoke-virtual {v1, v2, v3, v12}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    new-instance v2, Lw2/i$a$b;

    .line 56
    .line 57
    iget-object v13, v0, Lw2/i$a;->m:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v14, v0, Lw2/i$a;->e:LM5/a;

    .line 60
    .line 61
    iget-object v3, v0, Lw2/i$a;->n:Lkotlin/jvm/functions/Function1;

    .line 62
    .line 63
    iget-object v4, v0, Lw2/i$a;->k:Landroid/app/Activity;

    .line 64
    .line 65
    iget-object v5, v0, Lw2/i$a;->o:Ljava/lang/String;

    .line 66
    .line 67
    iget-object v6, v0, Lw2/i$a;->i:Lz/e;

    .line 68
    .line 69
    move-object v12, v2

    .line 70
    move-object/from16 v16, v3

    .line 71
    .line 72
    move-object/from16 v17, v4

    .line 73
    .line 74
    move-object/from16 v18, v5

    .line 75
    .line 76
    move-object/from16 v19, v6

    .line 77
    .line 78
    invoke-direct/range {v12 .. v19}, Lw2/i$a$b;-><init>(Ljava/lang/String;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;)V

    .line 79
    .line 80
    .line 81
    const-string v3, "Enter activation code act"

    .line 82
    .line 83
    invoke-virtual {v1, v11, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$a;->b(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
