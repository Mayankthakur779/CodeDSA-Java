 public static void levelOrderLineWise(Node root){
        Queue<Pair> q= new LinkedList<>();
        q.add(new Pair(root,0));
        int currlevel=0;

        while (q.size()>0){
            Pair front= q.remove();
            Node node = front.node;
            int level= front.level;
            if(front.level!= currlevel){
                currlevel++;
                System.out.println();

            }
            System.out.print(front.node.val+" ");
            if(front.node.left!=null) q.add(new Pair(node.left,level+1));
            if(front.node.right!=null)q.add(new Pair(node.right,level+1));

        }
        System.out.println();
    }
