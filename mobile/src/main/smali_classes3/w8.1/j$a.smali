.class public final Lw8/j$a;
.super Ljava/lang/Object;
.source "ContractDeserializer.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw8/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:Lw8/j$a;

.field public static final b:Lw8/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw8/j$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lw8/j$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw8/j$a;->a:Lw8/j$a;

    .line 7
    .line 8
    new-instance v0, Lw8/j$a$a;

    .line 9
    .line 10
    invoke-direct {v0}, Lw8/j$a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lw8/j$a;->b:Lw8/j;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lw8/j;
    .locals 1

    .line 1
    sget-object v0, Lw8/j$a;->b:Lw8/j;

    .line 2
    .line 3
    return-object v0
.end method
