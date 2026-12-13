.class public final Lq0/a$k;
.super Ljava/lang/Object;
.source "LogDataManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0014R\u0016\u0010\u0008\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "Lq0/a$k;",
        "",
        "",
        "exportSize",
        "Lm3/e;",
        "bus",
        "<init>",
        "(JLm3/e;)V",
        "transmitted",
        "Le7/E;",
        "e",
        "(J)V",
        "d",
        "()V",
        "a",
        "b",
        "J",
        "getExportSize",
        "()J",
        "c",
        "Lm3/e;",
        "",
        "I",
        "percentage",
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
.field public a:J

.field public final b:Lm3/e;

.field public c:J

.field public d:I


# direct methods
.method public constructor <init>(JLm3/e;)V
    .locals 1

    const-string v0, "bus"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lq0/a$k;->a:J

    iput-object p3, p0, Lq0/a$k;->b:Lm3/e;

    return-void
.end method

.method public synthetic constructor <init>(JLm3/e;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x1

    if-eqz p4, :cond_0

    const-wide/16 p1, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lq0/a$k;-><init>(JLm3/e;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/a$k;->b:Lm3/e;

    .line 2
    .line 3
    new-instance v1, Lq0/a$j;

    .line 4
    .line 5
    const/16 v2, 0x64

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lq0/a$j;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const-class v2, Lq0/a$j;

    .line 11
    .line 12
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/a$k;->b:Lm3/e;

    .line 2
    .line 3
    new-instance v1, Lq0/a$j;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    invoke-direct {v1, v2}, Lq0/a$j;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const-class v2, Lq0/a$j;

    .line 10
    .line 11
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lq0/a$k;->a:J

    .line 2
    .line 3
    return-void
.end method

.method public final d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lq0/a$k;->b:Lm3/e;

    .line 2
    .line 3
    new-instance v1, Lq0/a$j;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v2}, Lq0/a$j;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const-class v2, Lq0/a$j;

    .line 10
    .line 11
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v0, v2, v1}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final e(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lq0/a$k;->c:J

    .line 2
    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Lq0/a$k;->c:J

    .line 5
    .line 6
    const/16 p1, 0x64

    .line 7
    .line 8
    int-to-long p1, p1

    .line 9
    mul-long/2addr v0, p1

    .line 10
    iget-wide p1, p0, Lq0/a$k;->a:J

    .line 11
    .line 12
    div-long/2addr v0, p1

    .line 13
    long-to-int p1, v0

    .line 14
    iget p2, p0, Lq0/a$k;->d:I

    .line 15
    .line 16
    if-eq p1, p2, :cond_0

    .line 17
    .line 18
    iput p1, p0, Lq0/a$k;->d:I

    .line 19
    .line 20
    iget-object p2, p0, Lq0/a$k;->b:Lm3/e;

    .line 21
    .line 22
    new-instance v0, Lq0/a$j;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lq0/a$j;-><init>(I)V

    .line 25
    .line 26
    .line 27
    const-class p1, Lq0/a$j;

    .line 28
    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p2, p1, v0}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
