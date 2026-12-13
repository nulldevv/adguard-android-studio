.class public final LP8/C$a;
.super Lkotlin/jvm/internal/r;
.source "CoroutineContext.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP8/C;->a(Lj7/g;Lj7/g;Z)Lj7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lj7/g;",
        "Lj7/g$b;",
        "Lj7/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lj7/g;",
        "result",
        "Lj7/g$b;",
        "element",
        "a",
        "(Lj7/g;Lj7/g$b;)Lj7/g;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# static fields
.field public static final e:LP8/C$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP8/C$a;

    .line 2
    .line 3
    invoke-direct {v0}, LP8/C$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP8/C$a;->e:LP8/C$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lj7/g;Lj7/g$b;)Lj7/g;
    .locals 1

    .line 1
    instance-of v0, p2, LP8/B;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p2, LP8/B;

    .line 6
    .line 7
    invoke-interface {p2}, LP8/B;->f0()LP8/B;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-interface {p1, p2}, Lj7/g;->plus(Lj7/g;)Lj7/g;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-interface {p1, p2}, Lj7/g;->plus(Lj7/g;)Lj7/g;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lj7/g;

    .line 2
    .line 3
    check-cast p2, Lj7/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LP8/C$a;->a(Lj7/g;Lj7/g$b;)Lj7/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
