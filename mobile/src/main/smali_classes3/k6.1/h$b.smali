.class public Lk6/h$b;
.super Ljava/lang/Object;
.source "ChunkedMacWrapper.java"

# interfaces
.implements Lk6/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk6/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final a:Lb6/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb6/v<",
            "Lk6/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lb6/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb6/v<",
            "Lk6/g;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lk6/h$b;->a:Lb6/v;

    return-void
.end method

.method public synthetic constructor <init>(Lb6/v;Lk6/h$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk6/h$b;-><init>(Lb6/v;)V

    return-void
.end method
