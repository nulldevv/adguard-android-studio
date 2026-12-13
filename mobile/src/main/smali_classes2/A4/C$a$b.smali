.class public final LA4/C$a$b;
.super LN4/E;
.source "SingleChoiceDialogInflater.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA4/C$a;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00000\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "A4/C$a$b",
        "LN4/E;",
        "value",
        "<init>",
        "(LA4/z;Ly4/b;Ljava/lang/Object;)V",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(LA4/z;Ly4/b;Ljava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA4/z<",
            "TT;>;",
            "Ly4/b;",
            "TT;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this_inflate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$dialogInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LA4/z;->d()LD4/p;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, LD4/p;->b()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    new-instance v3, LA4/C$a$b$a;

    .line 20
    .line 21
    invoke-direct {v3, p1, p3, p2}, LA4/C$a$b$a;-><init>(LA4/z;Ljava/lang/Object;Ly4/b;)V

    .line 22
    .line 23
    .line 24
    const/16 v8, 0x3c

    .line 25
    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    move-object v1, p0

    .line 32
    invoke-direct/range {v1 .. v9}, LN4/E;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
