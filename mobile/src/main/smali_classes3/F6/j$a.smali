.class public interface abstract LF6/j$a;
.super Ljava/lang/Object;
.source "MarkwonSpansFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF6/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation


# virtual methods
.method public abstract a(Ljava/lang/Class;LF6/s;)LF6/j$a;
    .param p1    # Ljava/lang/Class;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LF6/s;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Le9/r;",
            ">(",
            "Ljava/lang/Class<",
            "TN;>;",
            "LF6/s;",
            ")",
            "LF6/j$a;"
        }
    .end annotation
.end method

.method public abstract build()LF6/j;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end method
