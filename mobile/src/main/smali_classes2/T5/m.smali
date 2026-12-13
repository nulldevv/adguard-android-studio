.class public LT5/m;
.super Ljava/lang/Object;
.source "RoundedCorners.java"

# interfaces
.implements LT5/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LS5/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/m<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;LS5/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LS5/m<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/m;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LT5/m;->b:LS5/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    new-instance v0, LO5/q;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/q;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/m;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LS5/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LS5/m<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LT5/m;->b:LS5/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/m;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
