public class BinarySearchTree
{
    private TreeNode root;

    private class TreeNode
    {
        private long data;
        private TreeNode right;
        private TreeNode left;

        public TreeNode(long data)
        {
            this.data = data;
        }
    }

    public TreeNode insert(TreeNode root,int value)
    {
        if(root == null)
        {
            root = new TreeNode(value);
            return root;
        }
        if (value < root.data)
        {
            root.left = insert(root.left,value);
        }else {
            root.right = insert(root.right,value);
        }
        return root;

    }

    public void inOrder(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public TreeNode search(int key)
    {
        return search(root,key);
    }

    public TreeNode search(TreeNode root, int key)
    {
        if(root==null || root.data == key)
        {
            return root;
        }
        if(key < root.data)
        {
            return search(root.left, key);
        }
        else
        {
            return search(root.right, key);
        }
    }

    public boolean minMax(TreeNode root, Long min, Long Max)
    {
        if(root == null)
        {
            return true;
        }
        if(root.data >= Max || root.data <= min)
        {
            return false;
        }

        boolean left = minMax(root.left, min, root.data);
        if(left)
        {
            boolean right = minMax(root.right, root.data, Max);
            return right;
        }

        return false;
    }

    public static void main(String args[])
    {

        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(bst.root,5);
        bst.insert(bst.root,4);
        bst.insert(bst.root,6);
        bst.insert(bst.root,7);

        if(null != bst.search(5))
        {
            System.out.println("Key Found");
        }

    }
}
