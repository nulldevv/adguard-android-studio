.class public final Lw2/i$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$b$a;->a(LF4/c;)V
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
.field public final synthetic e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "LN0/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:I

.field public final synthetic j:Landroid/app/Activity;

.field public final synthetic k:Lz/e;


# direct methods
.method public constructor <init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "LN0/c;",
            ">;I",
            "Landroid/app/Activity;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$b$a$a;->e:Lt7/a;

    .line 2
    .line 3
    iput p2, p0, Lw2/i$b$a$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lw2/i$b$a$a;->j:Landroid/app/Activity;

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$b$a$a;->k:Lz/e;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lt7/a;ILandroid/app/Activity;Lz/e;Landroid/view/View;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lw2/i$b$a$a;->c(Lt7/a;ILandroid/app/Activity;Lz/e;Landroid/view/View;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lt7/a;ILandroid/app/Activity;Lz/e;Landroid/view/View;Ly4/p;)V
    .locals 7

    .line 1
    const-string v0, "$onCheckLicenseState"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$activity"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$refPage"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 0>"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p4, "dialog"

    .line 22
    .line 23
    invoke-static {p5, p4}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object p4, Lv3/d;->a:Lv3/d;

    .line 27
    .line 28
    const-class v0, Lm3/N;

    .line 29
    .line 30
    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {p4, v0, v1}, Lv3/d;->f(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p4

    .line 39
    check-cast p4, Lm3/N;

    .line 40
    .line 41
    invoke-interface {p4}, Lm3/N;->getBackground()Lm3/P;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    new-instance v6, Lw2/i$b$a$a$a;

    .line 46
    .line 47
    move-object v0, v6

    .line 48
    move-object v1, p0

    .line 49
    move-object v2, p5

    .line 50
    move v3, p1

    .line 51
    move-object v4, p2

    .line 52
    move-object v5, p3

    .line 53
    invoke-direct/range {v0 .. v5}, Lw2/i$b$a$a$a;-><init>(Lt7/a;Ly4/p;ILandroid/app/Activity;Lz/e;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p4, v6}, Lm3/P;->d(Lt7/a;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final b(LE4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$preview"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw2/i$b$a$a;->e:Lt7/a;

    .line 7
    .line 8
    iget v1, p0, Lw2/i$b$a$a;->i:I

    .line 9
    .line 10
    iget-object v2, p0, Lw2/i$b$a$a;->j:Landroid/app/Activity;

    .line 11
    .line 12
    iget-object v3, p0, Lw2/i$b$a$a;->k:Lz/e;

    .line 13
    .line 14
    new-instance v4, Lw2/l;

    .line 15
    .line 16
    invoke-direct {v4, v0, v1, v2, v3}, Lw2/l;-><init>(Lt7/a;ILandroid/app/Activity;Lz/e;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v4}, LE4/e;->a(LE4/f;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lw2/i$b$a$a;->b(LE4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
