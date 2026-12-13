.class public final Lb2/x$g$r$a$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g$r$a;->b(LE4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/J;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/J;",
        "Le7/E;",
        "a",
        "(LN4/J;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LO2/k$e;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:LN2/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;LN2/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LO2/k$e;",
            ">;",
            "LN2/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$r$a$b;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$r$a$b;->i:LN2/b;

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
.method public final a(LN4/J;)V
    .locals 3

    .line 1
    const-string v0, "$this$linearRecycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lb2/x$g$r$a$b$a;->e:Lb2/x$g$r$a$b$a;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LN4/a;->N(Lkotlin/jvm/functions/Function1;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lb2/x$g$r$a$b$b;

    .line 12
    .line 13
    iget-object v1, p0, Lb2/x$g$r$a$b;->e:Lkotlin/jvm/internal/G;

    .line 14
    .line 15
    iget-object v2, p0, Lb2/x$g$r$a$b;->i:LN2/b;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Lb2/x$g$r$a$b$b;-><init>(Lkotlin/jvm/internal/G;LN2/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, LN4/a;->r(Lkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/J;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$r$a$b;->a(LN4/J;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
