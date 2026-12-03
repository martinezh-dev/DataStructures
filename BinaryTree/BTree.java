import java.util.ArrayList;

public class BTree <E extends Comparable<E>>
{
    private Node<E> root, cur;

    public BTree()
    {
        root = null;
        cur = null;
    }

    public void add(E newKey)
    {
        if(root == null)
        {
            root = new Node<E>(null, null, newKey);
            cur = root;
            return;
        }

        root.add(newKey);
    }
    
    public String toString()
    {
        return (cur == null) ? null : cur.getVal().toString();
    }

    public E advance(boolean goLeft)
    {
        cur = cur.advance(goLeft);
        return (cur == null) ? null : cur.getVal();
    }

    public void reset()
    {
        cur = root;
    }

    public void inOrder()
    {
        root.inOrder();
        System.out.println();
    }
    public void preOrder()
    {
        root.preOrder();
        System.out.println();
    }
    public void postOrder()
    {
        root.postOrder();
        System.out.println();
    }

    public int getLevels()
    {
        int levels = 0;

        ArrayList<Node<E>> curLine = new ArrayList<Node<E>>();
        ArrayList<Node<E>> nextLine = new ArrayList<Node<E>>();

        if(root != null)
        {
            curLine.add(root);
        }
        while(curLine.size() > 0)
        {
            for(Node<E> n : curLine)
            {
                if(n.advance(true) != null)
                {
                    nextLine.add(n.advance(true));
                }
                if(n.advance(false) != null)
                {
                    nextLine.add(n.advance(false));
                }
            }
            levels++;
            curLine = nextLine;
            nextLine = new ArrayList<Node<E>>();
        }
        return levels;
    }

    public void printTree()
    {
        ArrayList<Node<E>> curLine = new ArrayList<Node<E>>();
        ArrayList<Node<E>> nextLine;
        ArrayList<ArrayList<Node<E>>> lines = new ArrayList<ArrayList<Node<E>>>();
        curLine.add(root);

        for(int i = 0; i < getLevels(); i++)
        {
            System.out.println("CurLine size: " + curLine.size());
            nextLine = new ArrayList<Node<E>>();
            for(Node<E> node : curLine)
            {
                if(node != null)
                {
                    nextLine.add(node.advance(true));
                    nextLine.add(node.advance(false));
                }
                else
                {
                    nextLine.add(null);
                    nextLine.add(null);
                }
            }
            lines.add(curLine);
            curLine = nextLine;
        }
        
        double igap = 0;
        double ogap = 0;
        for(int i = 0; i < lines.size(); i++)
        {
            igap = ogap;
            ogap = Math.pow(2, lines.size() - 1 - i) - 1;
            for(int j = 0; j < ogap; j++)
            {
                System.out.print(" ");
            }
            //gap = (gap == 0) ? gap + 1 : gap + 2;
            for(Node<E> n : lines.get(i))
            {
                if(n != null)
                    System.out.print(n);
                else   
                    System.out.print("X");
                for(int j = 0; j < igap; j++)
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
/*         System.out.println(lines.get(0).get(0));
        gap -= 2;
        for(int i = 0; i < gap; i++)
        {
            System.out.print(" ");
        }
        System.out.print(lines.get(1).get(0));
        for(int i = 0; i < Math.pow(2, levels -1) - 1; i++)
        {
            System.out.print(" ");
        }
        System.out.println(lines.get(1).get(1));
        /*
        int lineSpacing = lines.get(lines.size()-1).size() - 1;
        lineSpacing = (int)(((lineSpacing * 6) - 1)/2.0 + 0.5);

        for(int i = 0; lineSpacing >= 0; lineSpacing--, i++)
        {
            for(int j = 0; j < lineSpacing; j++)
            {
                System.out.print(" ");
            }

            for(int k = 0; k < lines.get(i).size(); k++)
            {
                if(k % 2 == 0)
                {
                    System.
                }
            }
        }*/
    }
}