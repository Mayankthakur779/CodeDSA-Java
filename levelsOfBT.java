public static int levels(Node root){
        if (root== null){
            return 0;
        }
        return 1 + Math.max(levels(root.left),levels(root.right)) ;
    }
