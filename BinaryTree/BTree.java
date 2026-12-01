import java.util.ArrayList;

public class BTree <E extends Comparable<E>>
{
    private Node<E> root, cur;

    private int levels;

    public BTree()
    {
        root = null;
        cur = null;
        levels = 0;
    }

    public void add(E newKey)
    {
        if(root == null)
        {
            root = new Node<E>(null, null, newKey);
            cur = root;
            levels = 1;
            return;
        }

        int tempLv = root.add(newKey, 1);
        if(tempLv > levels)
        {
            levels = tempLv;
        }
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
        return levels;
    }

    public void printTree()
    {
        ArrayList<Node<E>> curLine = new ArrayList<Node<E>>();
        ArrayList<Node<E>> nextLine;
        ArrayList<ArrayList<Node<E>>> lines = new ArrayList<ArrayList<Node<E>>>();
        curLine.add(root);

        for(int i = 0; i < levels; i++)
        {
            nextLine = new ArrayList<Node<E>>();
            for(Node<E> node : curLine)
            {
                if(node != null)
                {
                    nextLine.add(node.advance(true));
                    nextLine.add(node.advance(false));
                }
            }
            lines.add(curLine);
            curLine = nextLine;
        }
        
        int gap = (int)Math.pow(2, levels) + 1;
        for(int i = 0; i < gap; i++)
        {
            System.out.print(" ");
        }
        System.out.println(lines.get(0).get(0));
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