.class public Lf5/l$a;
.super Lf5/l;
.source "PrimitiveConstructor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf5/l;->b(Lf5/l$b;Ljava/lang/Class;Ljava/lang/Class;)Lf5/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/l<",
        "TKeyT;TPrimitiveT;>;"
    }
.end annotation


# instance fields
.field public final synthetic c:Lf5/l$b;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Lf5/l$b;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lf5/l$a;->c:Lf5/l$b;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3}, Lf5/l;-><init>(Ljava/lang/Class;Ljava/lang/Class;Lf5/l$a;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public a(LX4/g;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TKeyT;)TPrimitiveT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf5/l$a;->c:Lf5/l$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lf5/l$b;->a(LX4/g;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
