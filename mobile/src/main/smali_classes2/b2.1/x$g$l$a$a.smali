.class public final Lb2/x$g$l$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$l$a;->a(LE4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/i;",
        "Le7/E;",
        "b",
        "(LE4/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:LN2/b;

.field public final synthetic j:Landroidx/activity/ComponentActivity;

.field public final synthetic k:Lkotlin/jvm/internal/D;

.field public final synthetic l:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Ly4/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "LN2/b;",
            "Landroidx/activity/ComponentActivity;",
            "Lkotlin/jvm/internal/D;",
            "LC5/c<",
            "Ly4/p;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$l$a$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$l$a$a;->i:LN2/b;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$l$a$a;->j:Landroidx/activity/ComponentActivity;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$g$l$a$a;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    iput-object p5, p0, Lb2/x$g$l$a$a;->l:LC5/c;

    .line 10
    .line 11
    iput p6, p0, Lb2/x$g$l$a$a;->m:I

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

.method public static synthetic a(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lb2/x$g$l$a$a;->c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;ILy4/p;LD4/j;)V
    .locals 12

    .line 1
    move-object v0, p0

    .line 2
    move-object v1, p1

    .line 3
    move-object v2, p3

    .line 4
    move-object/from16 v3, p4

    .line 5
    .line 6
    move/from16 v4, p5

    .line 7
    .line 8
    const-string v5, "$leavingForSettings"

    .line 9
    .line 10
    invoke-static {p0, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v5, "$importViewModel"

    .line 14
    .line 15
    invoke-static {p1, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v5, "$activity"

    .line 19
    .line 20
    move-object v7, p2

    .line 21
    invoke-static {p2, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v5, "$usageAccessUnavailableForSamsungPay"

    .line 25
    .line 26
    invoke-static {p3, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v5, "$dialogHolder"

    .line 30
    .line 31
    invoke-static {v3, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const-string v5, "dialog"

    .line 35
    .line 36
    move-object/from16 v6, p6

    .line 37
    .line 38
    invoke-static {v6, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-string v5, "<anonymous parameter 1>"

    .line 42
    .line 43
    move-object/from16 v6, p7

    .line 44
    .line 45
    invoke-static {v6, v5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 v5, 0x1

    .line 49
    iput-boolean v5, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 50
    .line 51
    sget-object v5, LO2/i$l;->a:LO2/i$l;

    .line 52
    .line 53
    invoke-virtual {p1, v5}, LN2/b;->k0(LO2/i;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Lk3/a;->a:Lk3/a;

    .line 57
    .line 58
    invoke-virtual {v1}, Lk3/a;->e()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    sget-object v6, Lg5/k;->a:Lg5/k;

    .line 65
    .line 66
    new-instance v8, Lb2/x$g$l$a$a$a;

    .line 67
    .line 68
    invoke-direct {v8, p0, p3, v3, v4}, Lb2/x$g$l$a$a$a;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;LC5/c;I)V

    .line 69
    .line 70
    .line 71
    const/4 v10, 0x4

    .line 72
    const/4 v11, 0x0

    .line 73
    const/4 v9, 0x0

    .line 74
    move-object v7, p2

    .line 75
    invoke-static/range {v6 .. v11}, Lg5/k;->t(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    sget-object v6, Lg5/k;->a:Lg5/k;

    .line 80
    .line 81
    new-instance v8, Lb2/x$g$l$a$a$b;

    .line 82
    .line 83
    invoke-direct {v8, p0, p3, v3, v4}, Lb2/x$g$l$a$a$b;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;LC5/c;I)V

    .line 84
    .line 85
    .line 86
    const/4 v10, 0x4

    .line 87
    const/4 v11, 0x0

    .line 88
    const/4 v9, 0x0

    .line 89
    move-object v7, p2

    .line 90
    invoke-static/range {v6 .. v11}, Lg5/k;->n(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    :goto_0
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 9

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LE4/i;->c()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->mv:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lb2/x$g$l$a$a;->e:Lkotlin/jvm/internal/D;

    .line 16
    .line 17
    iget-object v4, p0, Lb2/x$g$l$a$a;->i:LN2/b;

    .line 18
    .line 19
    iget-object v5, p0, Lb2/x$g$l$a$a;->j:Landroidx/activity/ComponentActivity;

    .line 20
    .line 21
    iget-object v6, p0, Lb2/x$g$l$a$a;->k:Lkotlin/jvm/internal/D;

    .line 22
    .line 23
    iget-object v7, p0, Lb2/x$g$l$a$a;->l:LC5/c;

    .line 24
    .line 25
    iget v8, p0, Lb2/x$g$l$a$a;->m:I

    .line 26
    .line 27
    new-instance v0, Lb2/X;

    .line 28
    .line 29
    move-object v2, v0

    .line 30
    invoke-direct/range {v2 .. v8}, Lb2/X;-><init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;Lkotlin/jvm/internal/D;LC5/c;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, LE4/i;->d(Ly4/d$b;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$l$a$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
