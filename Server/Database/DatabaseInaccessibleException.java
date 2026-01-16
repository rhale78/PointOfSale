/*
 * DatabaseInaccessibleException.java
 *
 * Created on February 28, 2004, 2:25 AM
 */

package Server.Database;

/**
 *
 * @author  Randy
 */
public class DatabaseInaccessibleException extends java.lang.Exception
{
    
    /**
     * Creates a new instance of <code>DatabaseInaccessibleException</code> without detail message.
     */
    public DatabaseInaccessibleException()
    {
    }
    
    
    /**
     * Constructs an instance of <code>DatabaseInaccessibleException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public DatabaseInaccessibleException(String msg)
    {
        super(msg);
    }
}
