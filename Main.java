package hbs;

public class BinaryTree<E> {

    public TreeNode<E> Root;
    public int size;

    public BinaryTree() {
        Root = null;
        size = 0;
    }

    public boolean hasLeft(TreeNode<E> node) {
        return (node.left != null);
    }

    public boolean hasRight(TreeNode<E> node) {
        return (node.right != null);

    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public TreeNode<E> addRoot(E e) {
        if (!isEmpty()) {
            System.out.println("Invalid action: Tree is not empty");
        } else {
            Root = new TreeNode<E>(e);
            size = 1;
        }
        return Root;
    }

    public TreeNode<E> search(TreeNode<E> root, E e, TreeNode<E> result) {
        if (root == null) {
            return null;
        }
        if (e == root.element) {
            return root;
        } else {
            if (root.left != null) {
                result = search(root.left, e, result);
            }

            if (root.right != null) {
                result = search(root.right, e, result);
            }

            return result;
        }

    }

    public Room searchById(int number) {
        return searchByIdRoom(Root, number);
    }

    private Room searchByIdRoom(TreeNode<E> root, int number) {
        if (root == null) {
            return null;
        }

        if (((Room) root.element).getRoomNumber() == number) {

            return (Room) root.element;

        }
        if (number < ((Room) root.element).getRoomNumber()) {
            return searchByIdRoom(root.left, number);
        } else {
            return searchByIdRoom(root.right, number);
        }
    }

    public void addLeft(E e, E p) {
        TreeNode<E> n = search(Root, p, null);
        if (n != null) {
            if (n.left != null) {
                System.out.println("parent already has a left child");
            } else {
                TreeNode<E> child = new TreeNode(e);
                n.left = child;
                child.parent = n;
                size++;
            }
        } else {
            System.out.println("parent does not exist");
        }
    }

    public void addRight(E e, E p) {
        TreeNode<E> n = search(Root, p, null);
        if (n != null) {
            if (n.right != null) {
                System.out.println("parent already has a left child");
            } else {
                TreeNode<E> child = new TreeNode(e);
                n.right = child;
                child.parent = n;
                size++;
            }
        } else {
            System.out.println("parent does not exist");
        }
    }

    private void Display(TreeNode<E> node) {
        if (node != null) {
            Display(node.left);           // traverse left subtree
            System.out.println(node.element + " ");  // print the node
            System.out.println("");
            Display(node.right);          // traverse right subtree
        }

    }

    //helper method
    public void Display() {
        Display(Root);
    }

    public TreeNode<E> addRoom(Room room) {
        return addRoom(Root, room);

    }

    public TreeNode<E> addRoom(TreeNode<E> root, Room room) {
        if (root == null) {
            root = new TreeNode<E>((E) room);
            return root;
        }

        if (room.getRoomNumber() < ((Room) root.element).getRoomNumber()) {
            root.left = addRoom(root.left, room);
        } else if (room.getRoomNumber() > ((Room) root.element).getRoomNumber()) {
            root.right = addRoom(root.right, room);
        }
        return root;

    }
}
