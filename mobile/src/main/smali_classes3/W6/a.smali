.class public abstract LW6/a;
.super LP6/d;
.source "AbstractObservableWithUpstream.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "LP6/d<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final e:LP6/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LP6/e<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LP6/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP6/e<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LP6/d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW6/a;->e:LP6/e;

    .line 5
    .line 6
    return-void
.end method
