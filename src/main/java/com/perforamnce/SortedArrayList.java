package com.perforamnce;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/**
 * Reference: https://users.cs.fiu.edu/~weiss/cop3530_spr02/SortedArrayList.java
 * Can be better
 */
class SortedArrayList
{
    private ArrayList data = new ArrayList(); // The list, maintained in sorted order
    private Comparator cmp;                    // The comparator object


    /**
     * Construct the SortedArrayList with specified Comparator.
     * @param compare The Comparator object.
     */
    public SortedArrayList( Comparator compare )
    {
        cmp = compare;
    }

    /**
     * Construct the SortedArrayList using natural ordering
     * If objects are not Comparable, an exception will be
     * thrown during an add operation.
     */
    public SortedArrayList( )
    {
        this( new DefaultComparator( ) );
    }

    private static class DefaultComparator implements Comparator
    {
        public int compare( Object obj1, Object obj2 )
        {
            return ((Comparable) obj1).compareTo( obj2 );
        }
    }

    /**
     * Add a new value to this SortedArrayList, maintaining sorted order.
     * @param x The Object to add.
     */
    public void add( Object x )
    {
        data.add( x );   // add at the end for now
        int i = data.size( ) - 1;

        // Slide x over to correct position
        for( ; i > 0 && cmp.compare( data.get( i - 1 ), x ) > 0; i-- )
            data.set( i, data.get( i - 1 ) );
        data.set( i, x );
    }

    /**
     * Return the number of items in this SortedArrayList.
     * @return the number of items in this SortedArrayList.
     */
    public int size( )
    {
        return data.size( );
    }

    /**
     * Return an Iterator that can be used to traverse
     * this SortedArrayList. The remove operation is unimplemented.
     * @return An Iterator that can be used to traverse this SortedArrayList.
     */
    public Iterator iterator( )
    {
        return new SortedIterator( );
    }

    private class SortedIterator implements Iterator
    {
        private int current = 0;

        public boolean hasNext( )
        {
            return current < size( );
        }

        public Object next( )
        {
            return data.get( current++ );
        }

        public void remove( )
        {
            throw new UnsupportedOperationException( );
        }
    }
}
