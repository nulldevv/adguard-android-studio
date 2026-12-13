.class public final LL6/p;
.super LL6/v;
.source "KProperty0Impl.kt"

# interfaces
.implements LI6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL6/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LL6/v<",
        "TV;>;",
        "LI6/h<",
        "TV;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0008\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001cB\u0019\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB+\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0008\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R \u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001d"
    }
    d2 = {
        "LL6/p;",
        "V",
        "LL6/v;",
        "LI6/h;",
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
        "value",
        "Lm6/E;",
        "set",
        "(Ljava/lang/Object;)V",
        "Lm6/g;",
        "LL6/p$a;",
        "x",
        "Lm6/g;",
        "_setter",
        "R",
        "()LL6/p$a;",
        "setter",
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
.field public final x:Lm6/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lm6/g<",
            "LL6/p$a<",
            "TV;>;>;"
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
    invoke-direct {p0, p1, p2}, LL6/v;-><init>(LL6/n;LR6/V;)V

    .line 2
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    new-instance p2, LL6/p$b;

    invoke-direct {p2, p0}, LL6/p$b;-><init>(LL6/p;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, LL6/p;->x:Lm6/g;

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

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, LL6/v;-><init>(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    sget-object p1, Lm6/k;->PUBLICATION:Lm6/k;

    new-instance p2, LL6/p$b;

    invoke-direct {p2, p0}, LL6/p$b;-><init>(LL6/p;)V

    invoke-static {p1, p2}, Lm6/h;->b(Lm6/k;LB6/a;)Lm6/g;

    move-result-object p1

    iput-object p1, p0, LL6/p;->x:Lm6/g;

    return-void
.end method


# virtual methods
.method public R()LL6/p$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LL6/p$a<",
            "TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL6/p;->x:Lm6/g;

    .line 2
    .line 3
    invoke-interface {v0}, Lm6/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LL6/p$a;

    .line 8
    .line 9
    return-object v0
.end method

.method public bridge synthetic getSetter()LI6/g$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL6/p;->R()LL6/p$a;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getSetter()LI6/h$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, LL6/p;->R()LL6/p$a;

    move-result-object v0

    return-object v0
.end method

.method public set(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LL6/p;->R()LL6/p$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, LL6/j;->call([Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    return-void
.end method
