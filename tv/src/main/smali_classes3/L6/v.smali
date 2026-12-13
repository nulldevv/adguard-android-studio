.class public LL6/v;
.super LL6/A;
.source "KProperty0Impl.kt"

# interfaces
.implements LI6/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL6/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LL6/A<",
        "TV;>;",
        "LI6/l<",
        "TV;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0010\u0018\u0000*\u0006\u0008\u0000\u0010\u0001 \u00012\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0008\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001eB\u0019\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB+\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0008\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0011R \u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0017R\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001f"
    }
    d2 = {
        "LL6/v;",
        "V",
        "LI6/l;",
        "LL6/A;",
        "LL6/n;",
        "container",
        "LR6/V;",
        "descriptor",
        "<init>",
        "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V",
        "",
        "name",
        "signature",
        "",
        "boundReceiver",
        "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V",
        "get",
        "()Ljava/lang/Object;",
        "getDelegate",
        "invoke",
        "Lm6/g;",
        "LL6/v$a;",
        "v",
        "Lm6/g;",
        "_getter",
        "w",
        "delegateValue",
        "Q",
        "()LL6/v$a;",
        "getter",
        "a",
        "kotlin-reflection"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final v:Lm6/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm6/g<",
            "LL6/v$a<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public final w:Lm6/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm6/g<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL6/n;LR6/V;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, LL6/A;-><init>(LL6/n;LR6/V;)V

    .line 2
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    new-instance p2, LL6/v$b;

    invoke-direct {p2, p0}, LL6/v$b;-><init>(LL6/v;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p2

    iput-object p2, p0, LL6/v;->v:Lm6/g;

    .line 3
    new-instance p2, LL6/v$c;

    invoke-direct {p2, p0}, LL6/v$c;-><init>(LL6/v;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, LL6/v;->w:Lm6/g;

    return-void
.end method

.method public constructor <init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "container"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signature"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, LL6/A;-><init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    new-instance p2, LL6/v$b;

    invoke-direct {p2, p0}, LL6/v$b;-><init>(LL6/v;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p2

    iput-object p2, p0, LL6/v;->v:Lm6/g;

    .line 6
    new-instance p2, LL6/v$c;

    invoke-direct {p2, p0}, LL6/v$c;-><init>(LL6/v;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, LL6/v;->w:Lm6/g;

    return-void
.end method


# virtual methods
.method public bridge synthetic N()LL6/A$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL6/v;->Q()LL6/v$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public Q()LL6/v$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LL6/v$a<",
            "TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/v;->v:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL6/v$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public get()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LL6/v;->Q()LL6/v$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LL6/j;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public getDelegate()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LL6/v;->w:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public bridge synthetic getGetter()LI6/k$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL6/v;->Q()LL6/v$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getGetter()LI6/l$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, LL6/v;->Q()LL6/v$a;

    move-result-object v0

    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LL6/v;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
