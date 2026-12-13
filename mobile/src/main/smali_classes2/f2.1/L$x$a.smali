.class public final Lf2/L$x$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$x;->b(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/d;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/d;",
        "Le7/E;",
        "a",
        "(LF4/d;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lf2/L;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lf2/L;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/L$x$a;->e:Lf2/L;

    .line 2
    .line 3
    iput p2, p0, Lf2/L$x$a;->i:I

    .line 4
    .line 5
    iput p3, p0, Lf2/L$x$a;->j:I

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LF4/d;)V
    .locals 4

    .line 1
    const-string v0, "$this$onStart"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LF4/d;->c(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lf2/L$x$a$a;

    .line 11
    .line 12
    iget-object v1, p0, Lf2/L$x$a;->e:Lf2/L;

    .line 13
    .line 14
    iget v2, p0, Lf2/L$x$a;->i:I

    .line 15
    .line 16
    iget v3, p0, Lf2/L$x$a;->j:I

    .line 17
    .line 18
    invoke-direct {v0, v1, v2, v3}, Lf2/L$x$a$a;-><init>(Lf2/L;II)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, LF4/d;->b(Lkotlin/jvm/functions/Function1;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lf2/L$x$a;->a(LF4/d;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
