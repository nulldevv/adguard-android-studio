.class public final Lb2/x$g$n$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$n$a;->a(LE4/b;)V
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

.field public final synthetic k:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Ly4/p;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "LN2/b;",
            "Landroidx/activity/ComponentActivity;",
            "LC5/c<",
            "Ly4/p;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$n$a$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$n$a$a;->i:LN2/b;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$n$a$a;->j:Landroidx/activity/ComponentActivity;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$g$n$a$a;->k:LC5/c;

    .line 8
    .line 9
    iput p5, p0, Lb2/x$g$n$a$a;->l:I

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

.method public static synthetic a(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;ILy4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lb2/x$g$n$a$a;->c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;ILy4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;ILy4/p;LD4/j;)V
    .locals 6

    .line 1
    const-string v0, "$leavingForSettings"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$importViewModel"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$activity"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "$dialogHolder"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialog"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p5, "<anonymous parameter 1>"

    .line 27
    .line 28
    invoke-static {p6, p5}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p5, 0x1

    .line 32
    iput-boolean p5, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 33
    .line 34
    sget-object p5, LO2/i$n;->a:LO2/i$n;

    .line 35
    .line 36
    invoke-virtual {p1, p5}, LN2/b;->k0(LO2/i;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 40
    .line 41
    new-instance v2, Lb2/x$g$n$a$a$a;

    .line 42
    .line 43
    invoke-direct {v2, p0, p3, p4}, Lb2/x$g$n$a$a$a;-><init>(Lkotlin/jvm/internal/D;LC5/c;I)V

    .line 44
    .line 45
    .line 46
    const/4 v4, 0x4

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    move-object v1, p2

    .line 50
    invoke-static/range {v0 .. v5}, Lg5/k;->i(Lg5/k;Landroid/content/Context;Lt7/a;Lt7/a;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 8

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
    sget v1, Le/l;->Ds:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lb2/x$g$n$a$a;->e:Lkotlin/jvm/internal/D;

    .line 16
    .line 17
    iget-object v4, p0, Lb2/x$g$n$a$a;->i:LN2/b;

    .line 18
    .line 19
    iget-object v5, p0, Lb2/x$g$n$a$a;->j:Landroidx/activity/ComponentActivity;

    .line 20
    .line 21
    iget-object v6, p0, Lb2/x$g$n$a$a;->k:LC5/c;

    .line 22
    .line 23
    iget v7, p0, Lb2/x$g$n$a$a;->l:I

    .line 24
    .line 25
    new-instance v0, Lb2/a0;

    .line 26
    .line 27
    move-object v2, v0

    .line 28
    invoke-direct/range {v2 .. v7}, Lb2/a0;-><init>(Lkotlin/jvm/internal/D;LN2/b;Landroidx/activity/ComponentActivity;LC5/c;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, LE4/i;->d(Ly4/d$b;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$n$a$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
