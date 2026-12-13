.class public Lg5/h$b;
.super Ljava/lang/Object;
.source "ChunkedMacWrapper.java"

# interfaces
.implements Lg5/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:LX4/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX4/v<",
            "Lg5/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX4/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX4/v<",
            "Lg5/g;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lg5/h$b;->a:LX4/v;

    return-void
.end method

.method public synthetic constructor <init>(LX4/v;Lg5/h$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg5/h$b;-><init>(LX4/v;)V

    return-void
.end method
