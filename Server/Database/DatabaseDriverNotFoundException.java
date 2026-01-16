/*
 * DatabaseDriverNotFoundException.java
 *
 * Created on February 28, 2004, 2:25 AM
 */

package Server.Database;

/**
 *
 * @author  Randy
 */
public class DatabaseDriverNotFoundException extends java.lang.Exception
{
    
    /**
     * Creates a new instance of <code>DatabaseDriverNotFoundException</code> without detail message.
     */
    public DatabaseDriverNotFoundException()
    {
    }
    
    
    /**
     * Constructs an instance of <code>DatabaseDriverNotFoundException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public DatabaseDriverNotFoundException(String msg)
    {
        super(msg);
    }
}
