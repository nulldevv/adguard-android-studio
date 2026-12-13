.class public final LB2/b$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToUsageAccessExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB2/b;->a(LB2/a;Landroid/app/Activity;Landroid/view/View;IIILt7/a;)Ly4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "b",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:I

.field public final synthetic i:I

.field public final synthetic j:I

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIILt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(III",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, LB2/b$b;->e:I

    .line 2
    .line 3
    iput p2, p0, LB2/b$b;->i:I

    .line 4
    .line 5
    iput p3, p0, LB2/b$b;->j:I

    .line 6
    .line 7
    iput-object p4, p0, LB2/b$b;->k:Lt7/a;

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

.method public static synthetic a(Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LB2/b$b;->c(Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$onDismissAction"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->S:I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-static {p1, v0, v1, v2, v1}, LC4/b;->E(LC4/b;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v1, p0, LB2/b$b;->e:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget v1, p0, LB2/b$b;->i:I

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LC4/f;->g(I)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LB2/b$b$a;

    .line 32
    .line 33
    iget v1, p0, LB2/b$b;->j:I

    .line 34
    .line 35
    invoke-direct {v0, v1}, LB2/b$b$a;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LB2/b$b;->k:Lt7/a;

    .line 42
    .line 43
    new-instance v1, LB2/c;

    .line 44
    .line 45
    invoke-direct {v1, v0}, LB2/c;-><init>(Lt7/a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, LC4/a;->w(Ly4/d$c;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LB2/b$b;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
