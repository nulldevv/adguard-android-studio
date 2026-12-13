.class public final Lf2/l$d;
.super LN4/v;
.source "BrowserSearchClearableFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/v<",
        "Lf2/l$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0008\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lf2/l$d;",
        "LN4/v;",
        "Lf2/l;",
        "",
        "searchQuery",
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
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf2/l$d;->h:Lf2/l;

    .line 2
    .line 3
    new-instance v1, Lf2/l$d$a;

    .line 4
    .line 5
    invoke-direct {v1, p2, p1}, Lf2/l$d$a;-><init>(Ljava/lang/String;Lf2/l;)V

    .line 6
    .line 7
    .line 8
    sget-object v3, Lf2/l$d$b;->e:Lf2/l$d$b;

    .line 9
    .line 10
    new-instance v4, Lf2/l$d$c;

    .line 11
    .line 12
    invoke-direct {v4, p2}, Lf2/l$d$c;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/16 v6, 0x12

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    move-object v0, p0

    .line 21
    invoke-direct/range {v0 .. v7}, LN4/v;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 22
    .line 23
    .line 24
    iput-object p2, p0, Lf2/l$d;->g:Ljava/lang/String;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/l$d;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
