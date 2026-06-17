class BTreeNode {

    int t;                  // Minimum Degree
    int n;                  // Current number of keys
    int keys[];
    BTreeNode children[];
    boolean leaf;

    BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;

        keys = new int[2 * t - 1];
        children = new BTreeNode[2 * t];

        n = 0;
    }

    void traverse() {
        int i;

        for (i = 0; i < n; i++) {

            if (!leaf)
                children[i].traverse();

            System.out.print(keys[i] + " ");
        }

        if (!leaf)
            children[i].traverse();
    }

    BTreeNode search(int key) {

        int i = 0;

        while (i < n && key > keys[i])
            i++;

        if (i < n && keys[i] == key)
            return this;

        if (leaf)
            return null;

        return children[i].search(key);
    }

    void insertNonFull(int key) {

        int i = n - 1;

        if (leaf) {

            while (i >= 0 && keys[i] > key) {
                keys[i + 1] = keys[i];
                i--;
            }

            keys[i + 1] = key;
            n++;
        } else {

            while (i >= 0 && keys[i] > key)
                i--;

            i++;

            if (children[i].n == 2 * t - 1) {

                splitChild(i, children[i]);

                if (keys[i] < key)
                    i++;
            }

            children[i].insertNonFull(key);
        }
    }

    void splitChild(int i, BTreeNode y) {

        BTreeNode z = new BTreeNode(y.t, y.leaf);

        z.n = t - 1;

        for (int j = 0; j < t - 1; j++)
            z.keys[j] = y.keys[j + t];

        if (!y.leaf) {
            for (int j = 0; j < t; j++)
                z.children[j] = y.children[j + t];
        }

        y.n = t - 1;

        for (int j = n; j >= i + 1; j--)
            children[j + 1] = children[j];

        children[i + 1] = z;

        for (int j = n - 1; j >= i; j--)
            keys[j + 1] = keys[j];

        keys[i] = y.keys[t - 1];

        n++;

        System.out.println(
            "Page Split Occurred -> Promoted Key: "
            + keys[i]
        );
    }
}

public class PostgreSQLBTreeIndex {

    BTreeNode root;
    int t;

    PostgreSQLBTreeIndex(int t) {
        this.root = null;
        this.t = t;
    }

    void traverse() {

        if (root != null)
            root.traverse();

        System.out.println();
    }

    BTreeNode search(int key) {

        if (root == null)
            return null;

        return root.search(key);
    }

    void insert(int key) {

        if (root == null) {

            root = new BTreeNode(t, true);
            root.keys[0] = key;
            root.n = 1;

        } else {

            if (root.n == 2 * t - 1) {

                BTreeNode newRoot =
                        new BTreeNode(t, false);

                newRoot.children[0] = root;

                newRoot.splitChild(0, root);

                int i = 0;

                if (newRoot.keys[0] < key)
                    i++;

                newRoot.children[i]
                       .insertNonFull(key);

                root = newRoot;

            } else {

                root.insertNonFull(key);
            }
        }
    }

    public static void main(String[] args) {

        // Demo Degree = 3
        // PostgreSQL uses much larger pages
        PostgreSQLBTreeIndex tree =
                new PostgreSQLBTreeIndex(3);

        int keys[] = {
            10, 20, 5, 6, 12,
            30, 7, 17, 25, 40,
            50, 60
        };

        for (int key : keys)
            tree.insert(key);

        System.out.println("\nB-Tree Traversal:");
        tree.traverse();

        int searchKey = 25;

        if (tree.search(searchKey) != null)
            System.out.println(
                "\nKey " + searchKey + " Found"
            );
        else
            System.out.println(
                "\nKey Not Found"
            );
    }
}
