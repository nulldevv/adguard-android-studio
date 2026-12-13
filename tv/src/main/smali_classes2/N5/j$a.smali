.class public interface abstract LN5/j$a;
.super Ljava/lang/Object;
.source "MarkwonSpansFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN5/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation


# virtual methods
.method public abstract a(Ljava/lang/Class;LN5/s;)LN5/j$a;
    .param p1    # Ljava/lang/Class;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # LN5/s;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<N:",
            "Lm8/r;",
            ">(",
            "Ljava/lang/Class<",
            "TN;>;",
            "LN5/s;",
            ")",
            "LN5/j$a;"
        }
    .end annotation
.end method

.method public abstract build()LN5/j;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end method
