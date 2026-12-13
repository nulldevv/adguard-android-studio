.class public final LA4/C$a$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "SingleChoiceDialogInflater.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA4/C$a$b$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "T",
        "",
        "it",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LA4/z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LA4/z<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic j:LN4/P$b;

.field public final synthetic k:Ly4/b;


# direct methods
.method public constructor <init>(LA4/z;Ljava/lang/Object;LN4/P$b;Ly4/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA4/z<",
            "TT;>;TT;",
            "LN4/P$b;",
            "Ly4/b;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LA4/C$a$b$a$a;->e:LA4/z;

    .line 2
    .line 3
    iput-object p2, p0, LA4/C$a$b$a$a;->i:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LA4/C$a$b$a$a;->j:LN4/P$b;

    .line 6
    .line 7
    iput-object p4, p0, LA4/C$a$b$a$a;->k:Ly4/b;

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
.method public final a(Z)V
    .locals 2

    .line 1
    iget-object p1, p0, LA4/C$a$b$a$a;->e:LA4/z;

    .line 2
    .line 3
    invoke-virtual {p1}, LA4/z;->d()LD4/p;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LA4/C$a$b$a$a;->i:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, LD4/p;->f(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LA4/C$a$b$a$a;->j:LN4/P$b;

    .line 13
    .line 14
    invoke-virtual {p1}, LN4/P$b;->q()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LA4/C$a$b$a$a;->e:LA4/z;

    .line 18
    .line 19
    invoke-virtual {p1}, LA4/z;->d()LD4/p;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, LD4/p;->e()Lkotlin/jvm/functions/Function2;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, LA4/C$a$b$a$a;->i:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v1, p0, LA4/C$a$b$a$a;->k:Ly4/b;

    .line 30
    .line 31
    invoke-interface {p1, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, LA4/C$a$b$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
