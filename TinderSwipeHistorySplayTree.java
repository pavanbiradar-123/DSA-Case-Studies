class Node {
    int profileId;
    Node left, right;

    Node(int profileId) {
        this.profileId = profileId;
        left = right = null;
    }
}

public class TinderSwipeHistorySplayTree {

    Node root;

    Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    Node splay(Node root, int key) {

        if (root == null || root.profileId == key)
            return root;

        if (key < root.profileId) {

            if (root.left == null)
                return root;

            if (key < root.left.profileId) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            }

            else if (key > root.left.profileId) {
                root.left.right = splay(root.left.right, key);

                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }

            return (root.left == null) ? root : rightRotate(root);
        }

        else {

            if (root.right == null)
                return root;

            if (key > root.right.profileId) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }

            else if (key < root.right.profileId) {
                root.right.left = splay(root.right.left, key);

                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            }

            return (root.right == null) ? root : leftRotate(root);
        }
    }

    void insert(int profileId) {

        if (root == null) {
            root = new Node(profileId);
            return;
        }

        root = splay(root, profileId);

        if (root.profileId == profileId)
            return;

        Node newNode = new Node(profileId);

        if (profileId < root.profileId) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }

        root = newNode;
    }

    boolean search(int profileId) {

        root = splay(root, profileId);

        return root != null && root.profileId == profileId;
    }

    void inorder(Node node) {

        if (node != null) {
            inorder(node.left);
            System.out.print(node.profileId + " ");
            inorder(node.right);
        }
    }

    void display() {
        System.out.print("Profiles in Tree: ");
        inorder(root);
        System.out.println();
    }

    public static void main(String[] args) {

        TinderSwipeHistorySplayTree history =
                new TinderSwipeHistorySplayTree();

        history.insert(101);
        history.insert(205);
        history.insert(150);
        history.insert(320);
        history.insert(275);

        System.out.println("Initial Swipe History:");
        history.display();

        int searchProfile = 150;

        if (history.search(searchProfile)) {
            System.out.println(
                "\\nProfile " + searchProfile +
                " accessed and moved to root."
            );
        } else {
            System.out.println("\\nProfile not found.");
        }

        System.out.println("Current Root Profile: "
                + history.root.profileId);

        System.out.println("\\nUpdated Swipe History:");
        history.display();
    }
}