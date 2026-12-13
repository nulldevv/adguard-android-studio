.class public final LV7/d$a;
.super Lkotlin/jvm/internal/r;
.source "LazyJavaAnnotations.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/d;-><init>(LV7/g;LZ7/d;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LZ7/a;",
        "LK7/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LV7/d;


# direct methods
.method public constructor <init>(LV7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/d$a;->e:LV7/d;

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
.method public final a(LZ7/a;)LK7/c;
    .locals 3

    .line 1
    const-string v0, "annotation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LT7/c;->a:LT7/c;

    .line 7
    .line 8
    iget-object v1, p0, LV7/d$a;->e:LV7/d;

    .line 9
    .line 10
    invoke-static {v1}, LV7/d;->b(LV7/d;)LV7/g;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, LV7/d$a;->e:LV7/d;

    .line 15
    .line 16
    invoke-static {v2}, LV7/d;->a(LV7/d;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-virtual {v0, p1, v1, v2}, LT7/c;->e(LZ7/a;LV7/g;Z)LK7/c;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LZ7/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV7/d$a;->a(LZ7/a;)LK7/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
