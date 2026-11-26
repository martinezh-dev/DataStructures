public class Node <E extends Comparable<E>> implements Comparable<Node<E>>
{
    private Node<E> left, right;
    private E value;

    public Node(Node<E> left, Node<E> right, E val)
    {
        this.left = left;
        this.right = right;
        this.value = val;
    }

    public Node<E> advance(boolean goLeft)
    {
        return (goLeft) ? left : right;
    }

    public E getVal()
    {
        return value;
    }

    public void setVal(E val)
    {
        value = val;
    }

    public void setLeft(Node<E> nLeft)
    {
        left = nLeft;
    }
    public void setRight(Node<E> nRight)
    {
        right = nRight;
    }

    public String toString()
    {
        return value.toString();
    }

    public int add(E newKey, int curLevel)
    {
        curLevel++;
        Node<E> next = advance(newKey.compareTo(value) <= 0);

        if(next == null)
        {
            if(newKey.compareTo(value) <= 0)
            {
                left = new Node<E>(null, null, newKey);
            }
            else
            {
                right = new Node<E>(null, null, newKey);
            }
            return curLevel;
        }
        else
        {
            return next.add(newKey, curLevel);
        }
    }

    //left child, parent, right child
    public void inOrder()
    {
        if(left != null)
        {
            left.inOrder();
        }
        System.out.print(value.toString());
        if(right != null)
        {
            right.inOrder();
        }
    }

    public void preOrder()
    {
        System.out.print(value);
        if(left != null)
        {
            left.preOrder();
        }
        if(right != null)
        {
            right.preOrder();
        }
    }

    public void postOrder()
    {
        if(left != null)
        {
            left.postOrder();
        }
        if(right != null)
        {
            right.postOrder();
        }

        System.out.print(value);
    }

    public int compareTo(Node<E> other)
    {
        return 67;
    }
}