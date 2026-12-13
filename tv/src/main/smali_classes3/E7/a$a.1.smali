.class public final LE7/a$a;
.super Lkotlin/jvm/internal/r;
.source "AbstractDeserializedPackageFragmentProvider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE7/a;-><init>(LH7/n;LE7/v;LR6/H;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lq7/c;",
        "LR6/L;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LE7/a;


# direct methods
.method public constructor <init>(LE7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE7/a$a;->e:LE7/a;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lq7/c;)LR6/L;
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LE7/a$a;->e:LE7/a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LE7/a;->d(Lq7/c;)LE7/o;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LE7/a$a;->e:LE7/a;

    .line 15
    .line 16
    invoke-virtual {v0}, LE7/a;->e()LE7/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, LE7/o;->I0(LE7/k;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    :goto_0
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lq7/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE7/a$a;->a(Lq7/c;)LR6/L;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
