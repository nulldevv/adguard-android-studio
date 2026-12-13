.class public final Lb2/x$g$t;
.super Lkotlin/jvm/internal/r;
.source "RelatedToImportExportSettingsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x$g;->d(LC4/h;)V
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
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LO2/k$i;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Landroid/net/Uri;

.field public final synthetic j:Landroid/net/Uri;

.field public final synthetic k:LN2/b;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Landroid/net/Uri;Landroid/net/Uri;LN2/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "LO2/k$i;",
            ">;",
            "Landroid/net/Uri;",
            "Landroid/net/Uri;",
            "LN2/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/x$g$t;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$g$t;->i:Landroid/net/Uri;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/x$g$t;->j:Landroid/net/Uri;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/x$g$t;->k:LN2/b;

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
    sget v0, Le/g;->t:I

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LF4/c;->k(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget v1, Le/l;->am:I

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget v1, Le/l;->Zl:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 27
    .line 28
    .line 29
    sget v0, Le/g;->x:I

    .line 30
    .line 31
    new-instance v1, Lb2/x$g$t$a;

    .line 32
    .line 33
    iget-object v2, p0, Lb2/x$g$t;->e:Lkotlin/jvm/internal/G;

    .line 34
    .line 35
    invoke-direct {v1, v2}, Lb2/x$g$t$a;-><init>(Lkotlin/jvm/internal/G;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lb2/x$g$t$b;

    .line 42
    .line 43
    iget-object v1, p0, Lb2/x$g$t;->i:Landroid/net/Uri;

    .line 44
    .line 45
    iget-object v2, p0, Lb2/x$g$t;->j:Landroid/net/Uri;

    .line 46
    .line 47
    iget-object v3, p0, Lb2/x$g$t;->k:LN2/b;

    .line 48
    .line 49
    invoke-direct {v0, v1, v2, v3}, Lb2/x$g$t$b;-><init>(Landroid/net/Uri;Landroid/net/Uri;LN2/b;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/x$g$t;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
