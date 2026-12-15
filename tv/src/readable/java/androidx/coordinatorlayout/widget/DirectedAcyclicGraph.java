package androidx.coordinatorlayout.widget;

import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools$Pool;
import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public final class DirectedAcyclicGraph {
    private final SimpleArrayMap mGraph;
    private final Pools$Pool mListPool = new Pools$SimplePool(10);
    private final ArrayList mSortResult;
    private final HashSet mSortTmpMarked;

    public DirectedAcyclicGraph() {
        this.mGraph = new SimpleArrayMap();
        this.mSortResult = new ArrayList();
        this.mSortTmpMarked = new HashSet();
    }

    private void dfs(Object value, ArrayList arrayList, HashSet hashSet) {
        if (!arrayList.contains(value)) {
            if (hashSet.contains(value)) {
                throw new RuntimeException("This graph contains cyclic dependencies");
            } else {
                hashSet.add(value);
                ArrayList arrayList2 = (ArrayList)this.mGraph.get(value);
                if (arrayList2 != null) {
                    int number = arrayList2.size();

                    for (int index = 0; index < number; index++) {
                        this.dfs(arrayList2.get(index), arrayList, hashSet);
                    }
                }

                hashSet.remove(value);
                arrayList.add(value);
            }
        }
    }

    private ArrayList getEmptyList() {
        ArrayList arrayList = (ArrayList)this.mListPool.acquire();
        ArrayList arrayList2 = arrayList;
        if (arrayList == null) {
            arrayList2 = new ArrayList();
        }

        return arrayList2;
    }

    private void poolList(ArrayList arrayList) {
        arrayList.clear();
        this.mListPool.release(arrayList);
    }

    public void addEdge(Object value, Object value2) {
        if (this.mGraph.containsKey(value) && this.mGraph.containsKey(value2)) {
            ArrayList arrayList = (ArrayList)this.mGraph.get(value);
            ArrayList emptyList = arrayList;
            if (arrayList == null) {
                emptyList = this.getEmptyList();
                this.mGraph.put(value, emptyList);
            }

            emptyList.add(value2);
        } else {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
    }

    public void addNode(Object value) {
        if (!this.mGraph.containsKey(value)) {
            this.mGraph.put(value, null);
        }
    }

    public void clear() {
        int number = this.mGraph.size();

        for (int index = 0; index < number; index++) {
            ArrayList arrayList = (ArrayList)this.mGraph.valueAt(index);
            if (arrayList != null) {
                this.poolList(arrayList);
            }
        }

        this.mGraph.clear();
    }

    public boolean contains(Object value) {
        return this.mGraph.containsKey(value);
    }

    public List getIncomingEdges(Object value) {
        return (List)this.mGraph.get(value);
    }

    public List getOutgoingEdges(Object value) {
        int number = this.mGraph.size();
        ArrayList arrayList = null;
        int number2 = 0;

        while (number2 < number) {
            ArrayList arrayList2 = (ArrayList)this.mGraph.valueAt(number2);
            ArrayList arrayList3 = arrayList;
            if (arrayList2 != null) {
                arrayList3 = arrayList;
                if (arrayList2.contains(value)) {
                    arrayList3 = arrayList;
                    if (arrayList == null) {
                        arrayList3 = new ArrayList();
                    }

                    arrayList3.add(this.mGraph.keyAt(number2));
                }
            }

            number2++;
            arrayList = arrayList3;
        }

        return arrayList;
    }

    public ArrayList getSortedList() {
        this.mSortResult.clear();
        this.mSortTmpMarked.clear();
        int number = this.mGraph.size();

        for (int index = 0; index < number; index++) {
            this.dfs(this.mGraph.keyAt(index), this.mSortResult, this.mSortTmpMarked);
        }

        return this.mSortResult;
    }

    public boolean hasOutgoingEdges(Object value) {
        int number = this.mGraph.size();

        for (int index = 0; index < number; index++) {
            ArrayList arrayList = (ArrayList)this.mGraph.valueAt(index);
            if (arrayList != null && arrayList.contains(value)) {
                return true;
            }
        }

        return false;
    }

    public int size() {
        return this.mGraph.size();
    }
}
