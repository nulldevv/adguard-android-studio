.class public final Ll9/h$b;
.super Lj9/a;
.source "Element.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll9/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj9/a<",
        "Ll9/m;",
        ">;"
    }
.end annotation


# instance fields
.field public final e:Ll9/h;


# direct methods
.method public constructor <init>(Ll9/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Lj9/a;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll9/h$b;->e:Ll9/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Ll9/h$b;->e:Ll9/h;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll9/h;->v()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
