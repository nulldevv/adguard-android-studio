.class public final LN0/h$c;
.super Lkotlin/jvm/internal/r;
.source "PlusManagerBackendSupporterImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/h;->Y1(Ljava/lang/String;)LN0/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LQ3/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LQ3/h;",
        "Le7/E;",
        "a",
        "(LQ3/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/h;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LN0/h;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/h$c;->e:LN0/h;

    .line 2
    .line 3
    iput p2, p0, LN0/h$c;->i:I

    .line 4
    .line 5
    iput-object p3, p0, LN0/h$c;->j:Ljava/lang/String;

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
.method public final a(LQ3/h;)V
    .locals 2

    .line 1
    const-string v0, "$this$post"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN0/h$c;->e:LN0/h;

    .line 7
    .line 8
    invoke-static {v0}, LN0/h;->e(LN0/h;)LD1/h;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, LD1/h;->Y()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, LQ3/h;->e(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget v0, p0, LN0/h$c;->i:I

    .line 20
    .line 21
    invoke-virtual {p1, v0}, LQ3/h;->i(I)V

    .line 22
    .line 23
    .line 24
    iget v0, p0, LN0/h$c;->i:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LQ3/h;->c(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LN0/h$c;->e:LN0/h;

    .line 30
    .line 31
    invoke-static {v0}, LN0/h;->g(LN0/h;)La1/a;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {v0}, La1/a;->I4()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const-string v1, "app_id"

    .line 40
    .line 41
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "license_key"

    .line 45
    .line 46
    iget-object v1, p0, LN0/h$c;->j:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p1, v0, v1}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, LN0/h$c;->e:LN0/h;

    .line 52
    .line 53
    invoke-static {v0}, LN0/h;->f(LN0/h;)LF5/f;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, LF5/f;->a()LF5/e;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0}, LF5/e;->c()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "locale"

    .line 66
    .line 67
    invoke-virtual {p1, v1, v0}, LQ3/h;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LQ3/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/h$c;->a(LQ3/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
