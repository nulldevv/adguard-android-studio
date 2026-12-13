.class public final Lf2/l$b;
.super LN4/S;
.source "BrowserSearchClearableFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lf2/l$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lf2/l$b;",
        "LN4/S;",
        "Lf2/l;",
        "",
        "text",
        "<init>",
        "(Lf2/l;Ljava/lang/String;)V",
        "g",
        "Ljava/lang/String;",
        "i",
        "()Ljava/lang/String;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:Ljava/lang/String;

.field public final synthetic h:Lf2/l;


# direct methods
.method public constructor <init>(Lf2/l;Ljava/lang/String;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "text"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lf2/l$b;->h:Lf2/l;

    .line 7
    .line 8
    sget v2, Le/g;->V3:I

    .line 9
    .line 10
    new-instance v3, Lf2/l$b$a;

    .line 11
    .line 12
    invoke-direct {v3, p2, p1}, Lf2/l$b$a;-><init>(Ljava/lang/String;Lf2/l;)V

    .line 13
    .line 14
    .line 15
    sget-object v5, Lf2/l$b$b;->e:Lf2/l$b$b;

    .line 16
    .line 17
    new-instance v6, Lf2/l$b$c;

    .line 18
    .line 19
    invoke-direct {v6, p2}, Lf2/l$b$c;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/16 v8, 0x24

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v7, 0x0

    .line 27
    move-object v1, p0

    .line 28
    invoke-direct/range {v1 .. v9}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lf2/l$b;->g:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/l$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
