package androidx.recyclerview.widget;

/** TileList.java */
class TileList {
    androidx.recyclerview.widget.TileList$Tile mLastAccessedTile;
    final int mTileSize;
    private final android.util.SparseArray mTiles;

    public TileList(int value) {
        android.util.SparseArray sparseArray = new android.util.SparseArray(10);
        this.mTiles = sparseArray;
        this.mTileSize = value;
    }

    public androidx.recyclerview.widget.TileList$Tile addOrReplace(androidx.recyclerview.widget.TileList$Tile tile) {
        android.util.SparseArray sparseArray = this.mTiles;
        int value = tile.mStartPosition;
        int value2 = sparseArray.indexOfKey(value);
        if (value2 >= 0) {
            android.util.SparseArray sparseArray2 = this.mTiles;
            Object object = sparseArray2.valueAt(value2);
            androidx.recyclerview.widget.TileList$Tile tile2 = (androidx.recyclerview.widget.TileList$Tile) object;
            android.util.SparseArray sparseArray3 = this.mTiles;
            sparseArray3.setValueAt(value2, (Object) tile);
            androidx.recyclerview.widget.TileList$Tile tile3 = this.mLastAccessedTile;
            if (tile3 != tile2) {
                return tile2;
            }
            this.mLastAccessedTile = tile;
            return tile2;
        }
        android.util.SparseArray sparseArray4 = this.mTiles;
        int value3 = tile.mStartPosition;
        sparseArray4.put(value3, (Object) tile);
        return null;
    }

    public void clear() {
        android.util.SparseArray sparseArray = this.mTiles;
        sparseArray.clear();
    }

    public androidx.recyclerview.widget.TileList$Tile getAtIndex(int value) {
        android.util.SparseArray sparseArray = this.mTiles;
        Object object = sparseArray.valueAt(value);
        return (androidx.recyclerview.widget.TileList$Tile) object;
    }

    public Object getItemAt(int value) {
        androidx.recyclerview.widget.TileList$Tile tile = this.mLastAccessedTile;
        if (tile == null) {
            int value2 = this.mTileSize;
            int value3 = (value % value2);
            int value4 = (value - value3);
            android.util.SparseArray sparseArray = this.mTiles;
            int value5 = sparseArray.indexOfKey(value4);
            if (value5 >= 0) {
                android.util.SparseArray sparseArray2 = this.mTiles;
                Object object = sparseArray2.valueAt(value5);
                androidx.recyclerview.widget.TileList$Tile tile2 = (androidx.recyclerview.widget.TileList$Tile) object;
                this.mLastAccessedTile = tile2;
                androidx.recyclerview.widget.TileList$Tile tile3 = this.mLastAccessedTile;
                return tile3.getByPosition(value);
            }
            return null;
        }
        boolean flag = tile.containsPosition(value);
        if (flag) {
            androidx.recyclerview.widget.TileList$Tile tile4 = this.mLastAccessedTile;
            return tile4.getByPosition(value);
        }
        int value6 = this.mTileSize;
        int value7 = (value % value6);
        int value8 = (value - value7);
        android.util.SparseArray sparseArray3 = this.mTiles;
        int value9 = sparseArray3.indexOfKey(value8);
        if (value9 >= 0) {
            android.util.SparseArray sparseArray4 = this.mTiles;
            Object object2 = sparseArray4.valueAt(value9);
            androidx.recyclerview.widget.TileList$Tile tile5 = (androidx.recyclerview.widget.TileList$Tile) object2;
            this.mLastAccessedTile = tile5;
            androidx.recyclerview.widget.TileList$Tile tile6 = this.mLastAccessedTile;
            return tile6.getByPosition(value);
        }
        return null;
    }

    public androidx.recyclerview.widget.TileList$Tile removeAtPos(int value) {
        android.util.SparseArray sparseArray = this.mTiles;
        Object object = sparseArray.get(value);
        androidx.recyclerview.widget.TileList$Tile tile = (androidx.recyclerview.widget.TileList$Tile) object;
        androidx.recyclerview.widget.TileList$Tile tile2 = this.mLastAccessedTile;
        if (tile2 != tile) {
            android.util.SparseArray sparseArray2 = this.mTiles;
            sparseArray2.delete(value);
            return tile;
        }
        this.mLastAccessedTile = null;
        android.util.SparseArray sparseArray3 = this.mTiles;
        sparseArray3.delete(value);
        return tile;
    }

    public int size() {
        android.util.SparseArray sparseArray = this.mTiles;
        return sparseArray.size();
    }
}
